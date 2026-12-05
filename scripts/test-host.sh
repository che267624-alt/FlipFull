#!/usr/bin/env bash
set -euo pipefail
cd "$(dirname "$0")/.."
classes="$(mktemp -d)"
trap 'rm -rf "$classes"' EXIT
src=app/src/main/java/dev/flipfull/app
jdk="${JAVA_HOME:+$JAVA_HOME/bin/}"
"${jdk}javac" --release 17 -encoding UTF-8 -d "$classes" "$src"/{CoverState,VerifiedBuild,WindowReply,CoverEventPolicy}.java tests/PolicyTest.java
"${jdk}java" -cp "$classes" dev.flipfull.app.PolicyTest
