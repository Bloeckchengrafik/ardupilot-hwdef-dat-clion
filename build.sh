#!/usr/bin/env bash
set -euo pipefail

if [[ $# != 1 || ! -d "$1/lib" || ! -f "$1/product-info.json" ]]; then
    echo "Usage: $0 /path/to/clion-2026.2.3.1" >&2
    exit 2
fi

clion_lib="$(cd "$1/lib" && pwd)"
cd "$(dirname "$0")"

javac_bin=javac
jar_bin=jar
if [[ -n "${JAVA_HOME:-}" ]]; then
    javac_bin="$JAVA_HOME/bin/javac"
    jar_bin="$JAVA_HOME/bin/jar"
fi

workdir="$(mktemp -d)"
trap 'rm -rf "$workdir"' EXIT
mkdir -p "$workdir/classes" "$workdir/ardupilot-hwdef/lib" build/distributions

mapfile -d '' -t sources < <(find src/main/java -name '*.java' -print0)
"$javac_bin" --release 25 -cp "$clion_lib/*" -d "$workdir/classes" "${sources[@]}"
"$jar_bin" --create --file "$workdir/ardupilot-hwdef/lib/ardupilot-hwdef.jar" \
    -C "$workdir/classes" . -C src/main/resources .

output="$PWD/build/distributions/ardupilot-hwdef-0.1.1.zip"
"$jar_bin" --create --no-manifest --file "$output" -C "$workdir" ardupilot-hwdef
printf '%s\n' "$output"
