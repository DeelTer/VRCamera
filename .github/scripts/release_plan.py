"""Validate release input without interpolating release text into shell commands."""
import json
import os
from pathlib import Path
import re
import subprocess


RELEASE_BRANCH = "1.21.4"


def properties(path):
    return dict(line.strip().split("=", 1) for line in path.read_text().splitlines()
                if "=" in line and not line.lstrip().startswith(("#", "!")))


def plan(root, event_name, event):
    props = properties(root / "gradle.properties")
    version = props["mod_version"]
    if not re.fullmatch(r"\d+\.\d+\.\d+", version):
        raise ValueError("Only stable x.y.z mod versions are supported")
    if event_name == "release":
        release = event["release"]
        if event.get("action") != "published" or release["draft"] or release["prerelease"]:
            raise ValueError("Only a published stable GitHub Release can upload")
        match = re.fullmatch(r"v(\d+\.\d+\.\d+)\+([0-9]+(?:\.[0-9]+)+)", release["tag_name"])
        if not match or match[1] != version:
            raise ValueError("Tag must be v<mod_version>+<minecraft_version>")
        mc = match[2]
        changelog = release.get("body") or ""
    elif event_name == "workflow_dispatch":
        mc = event.get("inputs", {}).get("minecraft", "")
        if not re.fullmatch(r"[0-9]+(?:\.[0-9]+)+", mc):
            raise ValueError("Invalid Minecraft version")
        changelog = (root / "changelogs" / f"{version}.md").read_text(encoding="utf-8")
    else:
        raise ValueError("Unsupported publication event")
    version_file = root / "versions" / f"{mc}.properties"
    if not version_file.is_file() or properties(version_file).get("minecraft_version") != mc:
        raise ValueError("Minecraft version is not supported by this branch")
    if not changelog.strip():
        raise ValueError("Release notes must not be empty")
    return {"mc": mc, "version": version, "changelog": changelog,
            "artifact": f"build/libs/vrcamera-{version}+{mc}.jar"}


def main():
    root = Path.cwd()
    event_name = os.environ["GITHUB_EVENT_NAME"]
    event = json.loads(Path(os.environ["GITHUB_EVENT_PATH"]).read_text(encoding="utf-8"))
    result = plan(root, event_name, event)
    if event_name == "release":
        tag_ref = "refs/tags/" + event["release"]["tag_name"]
        if os.environ.get("GITHUB_REF") != tag_ref:
            raise ValueError("Release ref does not match the tag")
        # A tag containing only the version must also point into the correct maintained branch.
        subprocess.run(["git", "merge-base", "--is-ancestor", "HEAD",
                        f"origin/{RELEASE_BRANCH}"], check=True)
        tag_sha = subprocess.check_output(["git", "rev-parse", tag_ref + "^{commit}"], text=True).strip()
        head_sha = subprocess.check_output(["git", "rev-parse", "HEAD"], text=True).strip()
        if tag_sha != head_sha:
            raise ValueError("Checkout is not the tagged commit")
    build = root / "build"
    build.mkdir(exist_ok=True)
    (build / "release-changelog.md").write_text(result.pop("changelog"), encoding="utf-8")
    with open(os.environ["GITHUB_OUTPUT"], "a", encoding="utf-8") as output:
        for key, value in result.items():
            output.write(f"{key}={value}\n")
    print(f"Validated VRCamera {result['version']} for Minecraft {result['mc']}")


if __name__ == "__main__":
    main()
