#!/bin/bash
# Script tạo file JAR thực thi

# Biên dịch
echo "Đang biên dịch source code..."
javac -d bin -sourcepath src $(find src -name "*.java")

# Tạo manifest
echo "Main-Class: main.LibraryApp" > manifest.txt

# Tạo JAR
echo "Đang tạo file JAR..."
jar cfm LibraryManagementSystem.jar manifest.txt -C bin .

# Copy data folder vào JAR
jar uf LibraryManagementSystem.jar -C . data/

echo "Hoàn thành! File JAR: LibraryManagementSystem.jar"
echo "Chạy bằng lệnh: java -jar LibraryManagementSystem.jar"

# Dọn dẹp
rm manifest.txt
