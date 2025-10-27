#!/bin/bash

# Thiết lập màu sắc
GREEN='\033[0;32m'
RED='\033[0;31m'
YELLOW='\033[1;33m'
NC='\033[0m' # No Color

clear
echo "========================================================"
echo "       HỆ THỐNG QUẢN LÝ THƯ VIỆN"
echo "       Library Management System v1.0"
echo "========================================================"
echo

echo -e "${GREEN}[INFO]${NC} Đang khởi động hệ thống..."
echo

# Kiểm tra Java
if ! command -v java &> /dev/null; then
    echo -e "${RED}[ERROR]${NC} Không tìm thấy Java!"
    echo
    echo "Vui lòng cài đặt Java JDK 17 hoặc cao hơn:"
    echo "- Ubuntu/Debian: sudo apt install openjdk-17-jdk"
    echo "- macOS: brew install openjdk@17"
    echo "- Hoặc tải từ: https://www.oracle.com/java/technologies/downloads/"
    echo
    exit 1
fi

# Kiểm tra version Java
JAVA_VERSION=$(java -version 2>&1 | awk -F '"' '/version/ {print $2}' | cut -d'.' -f1)
if [ "$JAVA_VERSION" -lt 17 ]; then
    echo -e "${YELLOW}[WARNING]${NC} Java version < 17. Khuyến nghị nâng cấp."
fi

# Kiểm tra thư mục data
if [ ! -d "data" ]; then
    echo -e "${YELLOW}[WARNING]${NC} Thư mục data chưa tồn tại. Đang tạo..."
    mkdir -p data
    echo -e "${GREEN}[INFO]${NC} Đã tạo thư mục data/"
fi

# Kiểm tra file data
if [ ! -f "data/books.txt" ]; then
    touch data/books.txt
    echo -e "${GREEN}[INFO]${NC} Đã tạo file data/books.txt"
fi
if [ ! -f "data/readers.txt" ]; then
    touch data/readers.txt
    echo -e "${GREEN}[INFO]${NC} Đã tạo file data/readers.txt"
fi
if [ ! -f "data/library_log.txt" ]; then
    touch data/library_log.txt
    echo -e "${GREEN}[INFO]${NC} Đã tạo file data/library_log.txt"
fi

echo -e "${GREEN}[INFO]${NC} Kiểm tra dữ liệu hoàn tất."
echo

# Chạy chương trình
if [ -f "LibraryManagementSystem.jar" ]; then
    echo -e "${GREEN}[INFO]${NC} Chạy từ file JAR..."
    java -Dfile.encoding=UTF-8 -jar LibraryManagementSystem.jar
else
    echo -e "${RED}[ERROR]${NC} Không tìm thấy file LibraryManagementSystem.jar"
    echo
    echo "Vui lòng đảm bảo file JAR nằm trong thư mục hiện tại."
    exit 1
fi

echo
echo "========================================================"
echo "       Cảm ơn bạn đã sử dụng!"
echo "========================================================"
