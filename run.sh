#!/bin/bash
# Compile semua .java di sebuah folder sample ke class/<package>, lalu jalankan Main.
# Pemakaian: ./run.sh sample_1   atau   ./run.sh sample_principal_oop/Main.java
# Nama package = path folder dengan "/" diganti "." (mis. sample_principal_oop).
set -e
cd "$(dirname "$0")"

target="${1%/}"
[ -f "$target" ] && target="$(dirname "$target")"
if [ -z "$target" ] || [ ! -d "$target" ]; then
    echo "Pemakaian: ./run.sh <folder-sample>"
    exit 1
fi

# javac -d class menaruh .class sesuai package, mis. class/sample_1/Main.class
rm -rf "class/$target"
# compile juga subfolder (mis. sample_principal_oop/encapsulation) agar import antar-package bisa dipakai
find "$target" -name "*.java" -print0 | xargs -0 javac -d class
java -cp class "${target//\//.}.Main"
