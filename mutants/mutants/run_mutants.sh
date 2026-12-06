#!/usr/bin/env bash
# Runs the whole test suite against each mutant (M1..M6).
# Usage (from project root, Git Bash or Linux/Mac):  bash mutants/run_mutants.sh
# KILLED   = at least one test failed (or compile error) with the mutant
# SURVIVED = all tests passed with the mutant (check if it is equivalent!)
ORIG=src/main/java/bank/Account.java
BACKUP=$(mktemp)
cp "$ORIG" "$BACKUP"
trap 'cp "$BACKUP" "$ORIG"; rm -f "$BACKUP"; echo "Original Account.java restored."' EXIT

echo "Original:"
if mvn -q -B test >/dev/null 2>&1; then echo "  original suite passes (expected)"; else echo "  WARNING: original suite FAILS - fix tests first"; fi

for m in M1 M2 M3 M4 M5 M6; do
  cp "mutants/$m/Account.java" "$ORIG"
  if mvn -q -B test >/dev/null 2>&1; then
    echo "$m: SURVIVED"
  else
    echo "$m: KILLED"
  fi
done
