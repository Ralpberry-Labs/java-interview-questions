#!/bin/sh
# Compile and run the tests with plain JDK tools (Java 21 or newer). No build tool needed.
set -e
cd "$(dirname "$0")"
rm -rf out && mkdir -p out
javac --release 21 -d out $(find src -name '*.java')
java -cp out interview.AllTests
