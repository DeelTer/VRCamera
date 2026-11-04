# Publishing VRCamera to CurseForge

The destination is [VRCamera](https://www.curseforge.com/minecraft/mc-mods/vrcamera/),
Project ID **1784141** (provided by the project owner). This setup publishes only
the client Fabric mod. It does not upload the Paper plugin or sources, publish a
GitHub Release, or upload anything to Modrinth.

## One-time repository setup

1. Merge the release automation into both maintained branches: `master` for 26.2
   and 26.3, and `1.21.4` for 1.21.4, 1.21.8 and 1.21.11.
2. In GitHub **Settings → Environments**, create `curseforge`. Add a required
   reviewer if your GitHub plan supports it, and restrict deployment tags to
   `v*+*`. The environment name in a workflow alone does not enforce approval.
3. Generate an **upload API token** in your CurseForge account settings. Add it
   as the environment secret **CURSEFORGE_TOKEN** inside `curseforge`.
   This is an author upload token, not a third-party CurseForge REST API key.
   Never paste the token into a source file, command argument, release notes,
   chat, or Gradle properties committed to Git.
4. The Project ID is already configured in `gradle/curseforge.gradle`. An
   optional `CURSEFORGE_PROJECT_ID` environment variable can override it locally.

The workflow has read-only repository permissions. The token is passed only to
the final upload step, after a separate build and dry-run job succeeds. Forks,
pull requests, branch pushes, and manual runs do not get upload credentials.
All third-party actions and the publishing plugin have fixed versions.

## Preview without publishing

Use **Actions → CurseForge release → Run workflow**. Select the appropriate
branch and enter a supported Minecraft version. This always performs a dry-run;
there is no manual "publish" switch. The run saves the checked mod jar and its
changelog as a downloadable Actions artifact.

Locally, with Java 25 installed (the Paper subproject also uses a Java 25
toolchain):

```sh
./gradlew build publishMods -Pmc=26.2
./gradlew build publishMods -Pmc=26.3
```

On branch `1.21.4`, use `-Pmc=1.21.4`, `-Pmc=1.21.8` or `-Pmc=1.21.11`.
On Windows PowerShell use, for example:

```powershell
.\gradlew.bat build publishMods '-Pmc=1.21.4'
```

The plugin dry-run prints the proposed release and saves local release assets.
It does not contact CurseForge to upload a file, even if a token exists.
Do not confuse this with Gradle's `--dry-run`, which skips execution and cannot
validate the built jar. Dry-run cannot check token permissions, project approval,
or whether CurseForge accepts a new Minecraft/Java version.

## Publish a real release later

1. Update `mod_version` in the appropriate branch's `gradle.properties` and add
   `changelogs/<mod_version>.md` with reviewed changes. Commit and merge them.
   Version numbers must be stable `x.y.z`; snapshot/beta/alpha versions are rejected.
2. Run the preview and inspect its result. Pushes and pull requests also build
   every Minecraft target of their branch with publication in dry-run mode.
3. Create a tag **v<mod_version>+<minecraft_version>** on the reviewed commit
   in the appropriate branch. For example, after bumping to 2.2.2:
   `v2.2.2+26.2`, `v2.2.2+26.3`, or `v2.2.2+1.21.4`.
   A bare tag such as `2.2.2` or `v2.2.2` is deliberately rejected.
4. Create and publish a stable GitHub Release for that tag. Write non-empty
   release notes: that text becomes the CurseForge changelog. A draft does not
   upload; a prerelease is skipped. Merely pushing a tag does not upload.
5. Review the successful preparation job and approve the `curseforge` deployment
   if environment protection is configured. The upload job downloads and checks
   the exact jar from that run, without rebuilding it with the token present.

Each tag and Release publishes **one** Minecraft version. Publish separate
Releases for other targets; tags must point into the maintained branch that
contains that Minecraft version. Existing tag names are unaffected.
The 1.21.x branch uploads `remapJar`, while 26.x uploads `jar` because its Loom
plugin targets the unobfuscated game. The metadata declares Fabric, the exact
Minecraft version, Java 21 or 25, client-only support, required Fabric API, and
optional integrations.

## Failures and retries

Validation rejects a version/tag mismatch, unsupported Minecraft version, empty
notes, wrong branch ancestry, unexpected jar filename, and mismatched Fabric
metadata. Calling the CurseForge destination task directly also validates.

Real upload additionally requires the matching GitHub release ref and the
explicit `curseforgePublish=true` switch used only by the release workflow.
No test uploads are needed to exercise these checks.

CurseForge upload is not transactional or guaranteed idempotent. If an upload
times out, check the project's files (including pending moderation) before
rerunning the publish job: CurseForge may already have accepted the file.
Automatic upload retries are disabled; runs for the same tag are serialized.
Do not move a released tag or reuse its version to replace an uploaded file.

Publishing has not been tested against the live upload API; project ID comes
from the owner because the public page was unavailable during setup. Check
project approval and supported version metadata before the first real release.

References: [Mod Publish Plugin](https://modmuss50.github.io/mod-publish-plugin/),
[CurseForge configuration](https://modmuss50.github.io/mod-publish-plugin/platforms/curseforge/),
[dry-run](https://modmuss50.github.io/mod-publish-plugin/options/).
