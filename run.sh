#!/bin/sh
# Build and run the Pharmacy Management System from the command line.
# Requires a JDK (17 or newer). Run from the project folder.
set -e
cd "$(dirname "$0")"
rm -rf out && mkdir out
javac --release 17 -encoding UTF-8 -cp "lib/*" -d out $(find src -name '*.java')
java -cp "out:lib/*" main.PharmacySystemMain
