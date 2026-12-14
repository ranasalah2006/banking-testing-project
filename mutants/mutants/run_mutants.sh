
#!/usr/bin/env bash

# Mutation testing script for M1 to M6

ORIG=src/main/java/banking/Account.java
MUTANTS=mutants/mutants
BACKUP=$(mktemp)

cp "$ORIG" "$BACKUP"

restore_original() {
    cp "$BACKUP" "$ORIG"
    rm -f "$BACKUP"
    echo "Original Account.java restored."
}

trap restore_original EXIT

# Run only Member 1 assigned tests
TESTS="AccountBlackboxTest,AccountBranchCoverageTest,AccountMutationSuiteTest"

echo "Testing original Account.java..."

if ! mvn -q -B -Dtest="$TESTS" test; then
    echo "Original tests FAILED. Stopping mutation testing."
    exit 1
fi

echo "Original tests PASSED."

for m in M1 M2 M3 M4 M5 M6; do

    echo "------------------------"
    echo "Running $m..."

    cp "$MUTANTS/$m/Account.java" "$ORIG"

    if mvn -q -B -Dtest="$TESTS" test; then
        echo "$m: SURVIVED"
    else
        echo "$m: KILLED"
    fi

done

echo "Mutation testing finished."
