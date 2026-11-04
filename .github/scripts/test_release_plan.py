import importlib.util
from pathlib import Path
import tempfile
import unittest

spec = importlib.util.spec_from_file_location("release_plan", Path(__file__).with_name("release_plan.py"))
release_plan = importlib.util.module_from_spec(spec)
spec.loader.exec_module(release_plan)


class ReleaseSafetyTests(unittest.TestCase):
    def setUp(self):
        self.temp = tempfile.TemporaryDirectory()
        self.addCleanup(self.temp.cleanup)
        self.root = Path(self.temp.name)
        (self.root / "versions").mkdir()
        (self.root / "changelogs").mkdir()
        (self.root / "gradle.properties").write_text("mod_version=2.2.1\n")
        (self.root / "versions/26.2.properties").write_text("minecraft_version=26.2\n")
        (self.root / "changelogs/2.2.1.md").write_text("Reviewed changes\n")
        self.event = {"action": "published", "release": {"tag_name": "v2.2.1+26.2",
                       "draft": False, "prerelease": False, "body": "Reviewed changes"}}

    def test_stable_release_selects_exact_jar(self):
        result = release_plan.plan(self.root, "release", self.event)
        self.assertEqual(result["artifact"], "build/libs/vrcamera-2.2.1+26.2.jar")

    def test_rejects_draft_and_prerelease(self):
        for key in ("draft", "prerelease"):
            with self.subTest(key=key):
                self.event["release"][key] = True
                with self.assertRaises(ValueError):
                    release_plan.plan(self.root, "release", self.event)
                self.event["release"][key] = False

    def test_rejects_wrong_version_test_tag_and_injection(self):
        for tag in ("v2.2.0+26.2", "v2.2.1-beta+26.2", "v2.2.1+26.3", "v2.2.1+26.2;echo hello"):
            with self.subTest(tag=tag):
                self.event["release"]["tag_name"] = tag
                with self.assertRaises(ValueError):
                    release_plan.plan(self.root, "release", self.event)

    def test_rejects_empty_notes_and_other_events(self):
        self.event["release"]["body"] = "  "
        with self.assertRaises(ValueError):
            release_plan.plan(self.root, "release", self.event)
        with self.assertRaises(ValueError):
            release_plan.plan(self.root, "push", {})

    def test_manual_preview_and_path_traversal(self):
        result = release_plan.plan(self.root, "workflow_dispatch", {"inputs": {"minecraft": "26.2"}})
        self.assertEqual(result["mc"], "26.2")
        with self.assertRaises(ValueError):
            release_plan.plan(self.root, "workflow_dispatch", {"inputs": {"minecraft": "../26.2"}})

    def test_release_notes_are_data(self):
        self.event["release"]["body"] = "$(echo secret)\nEOF\n::warning::text"
        result = release_plan.plan(self.root, "release", self.event)
        self.assertEqual(result["changelog"], self.event["release"]["body"])


if __name__ == "__main__":
    unittest.main()
