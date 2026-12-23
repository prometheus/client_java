#!/usr/bin/env bash
# mise >= 2026.11.9 installs checkstyle as a launcher script next to checkstyle.jar, but flint
# runs `java -jar` on whatever `checkstyle` resolves to. Put the real jar first on PATH.
# Remove once flint handles the launcher.
set -euo pipefail

checkstyle=$(command -v checkstyle || true)
if [[ -f "${checkstyle}.jar" ]]; then
	shim_dir=$(mktemp -d)
	trap 'rm -rf "$shim_dir"' EXIT
	ln -s "${checkstyle}.jar" "$shim_dir/checkstyle"
	export PATH="$shim_dir:$PATH"
fi

flint "$@"
