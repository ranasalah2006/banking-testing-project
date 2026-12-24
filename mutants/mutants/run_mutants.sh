
#!/usr/bin/env bash

# Mutation testing script for M1 to M6

# Project paths
SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
PROJECT_ROOT="$(cd "$SCRIPT_DIR/../.." && pwd)"
cd "$PROJECT_ROOT" || exit 1

# Java and Maven configuration
export JAVA_HOME="/c/Program Files/Java/jdk-23"
MAVEN_HOME="/c/Program Files/JetBrains/IntelliJ IDEA Community Edition 2024.3.5/plugins/maven/lib/maven3"

export PATH="$JAVA_HOME/bin:$MAVEN_HOME/bin:$PATH"

# Check Java and Maven
if ! command -v java >/dev/null 2>&1; then
    echo "ERROR: Java not found."
    exit 1
fi

if ! command -v mvn >/dev/null 2>&1; then
    echo "ERROR: Maven not found."
    exit 1
fi

echo "Java version:"
java -version

echo "Maven version:"
mvn -version

# Original source and mutants
ORIG="src/main/java/banking/Account.java"
MUTANTS="$SCRIPT_DIR"

if [ ! -f "$ORIG" ]; then
    echo "ERROR: Original Account.java not found."
    exit 1
fi

# Backup original Account.java
BACKUP="$(mktemp)" || exit 1

if ! cp "$ORIG" "$BACKUP"; then
    echo "ERROR: Could not backup Account.java."
    rm -f "$BACKUP"
    exit 1
fi

restore_original() {
    cp "$BACKUP" "$ORIG"
    rm -f "$BACKUP"
    echo "Original Account.java restored."
}

trap restore_original EXIT

# Member 1 assigned tests
TESTS="AccountBlackboxTest,AccountBranchCoverageTest,AccountMutationSuiteTest"

echo "Testing original Account.java..."

if ! mvn -B -Dtest="$TESTS" test; then
    echo "Original tests FAILED. Stopping mutation testing."
    exit 1
fi

echo "Original tests PASSED."

# Run mutants
for m in M1 M2 M3 M4 M5 M6; do

    echo "------------------------"
    echo "Running $m..."

    if [ ! -f "$MUTANTS/$m/Account.java" ]; then
        echo "ERROR: $m/Account.java not found."
        exit 1
    fi

    cp "$MUTANTS/$m/Account.java" "$ORIG"

    if mvn -B -Dtest="$TESTS" test; then
        echo "$m: SURVIVED"
    else
        echo "$m: KILLED"
    fi

done

echo "Mutation testing finished."
