#!/usr/bin/env bash
# Usage: run.sh /out/Main.java /work/input.txt /out/actual.txt TIME_LIMIT_SECONDS
set -euo pipefail

SRC="$1"
INP="$2"
OUT="$3"
TL="${4:-2}"

cd /out

# Copy source if mounted read-only
if [ ! -f Main.java ]; then
  cp "$SRC" Main.java || true
fi

# Compile
javac Main.java 2> compile.err || { echo "COMPILATION_ERROR"; cat compile.err; exit 2; }

# Run with timeout per test case
ACTUAL=""
IFS= readarray -t CHUNKS < <(awk 'BEGIN{RS="===CASE===\\n";ORS="\\n===CASE===\\n"} {print $0}' "$INP")
for chunk in "${CHUNKS[@]}"; do
  [ -z "$chunk" ] && continue
  out=$(printf "%s" "$chunk" | timeout ${TL}s java Main 2> run.err) || {
    rc=$?
    if [ $rc -eq 124 ]; then echo "TIME_LIMIT_EXCEEDED"; exit 3; fi
    echo "RUNTIME_ERROR"; cat run.err; exit 4
  }
  ACTUAL+="${out}\n===CASE===\n"
done

printf "%s" "$ACTUAL" > "$OUT"
