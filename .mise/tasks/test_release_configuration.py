"""Guard the release reactor configuration without credentials or publishing artifacts."""

import re
import shlex
import unittest
import xml.etree.ElementTree as ET
from pathlib import Path

ROOT = Path(__file__).resolve().parents[2]


def profiles(text):
    """Read the single explicit Maven profile selection in a release command."""
    selections = re.findall(r"\s-P\s+('[^']*'|\"[^\"]*\"|[^\s]+)", text)
    if len(selections) != 1:
        raise AssertionError("Expected exactly one explicit Maven -P selection")
    return set(shlex.split(selections[0])[0].split(","))


class ReleaseConfigurationTest(unittest.TestCase):
    def test_build_and_deploy_use_the_same_release_reactor(self):
        build = (ROOT / ".mise/tasks/build-release.sh").read_text()
        deploy = (ROOT / ".github/workflows/release.yml").read_text()
        expected = {"release", "!default", "!examples-and-integration-tests"}
        self.assertEqual(profiles(build), expected)
        self.assertEqual(profiles(deploy), profiles(build))

    def test_nightly_snapshots_use_the_release_reactor(self):
        nightly = (ROOT / ".github/workflows/nightly-snapshots.yml").read_text()
        expected = {"release", "!default", "!examples-and-integration-tests"}
        self.assertEqual(profiles(nightly), expected)

    def test_snapshots_publish_to_central_portal(self):
        pom = ET.parse(ROOT / "prometheus-metrics-parent/pom.xml")
        namespace = {"m": "http://maven.apache.org/POM/4.0.0"}
        snapshot_repository = pom.find(
            "m:distributionManagement/m:snapshotRepository", namespace
        )
        self.assertIsNotNone(snapshot_repository)
        self.assertEqual(
            snapshot_repository.findtext("m:url", namespaces=namespace),
            "https://central.sonatype.com/repository/maven-snapshots/",
        )

    def test_regression_detects_the_failed_release_configuration(self):
        build = (ROOT / ".mise/tasks/build-release.sh").read_text()
        failed_command = "mvn deploy -P 'release,!default' -Dmaven.test.skip=true"
        self.assertNotEqual(profiles(failed_command), profiles(build))


if __name__ == "__main__":
    unittest.main()
