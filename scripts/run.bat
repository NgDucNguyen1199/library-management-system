@echo off
chcp 65001 > nul
color 0A
title Hệ thống Quản lý Thư viện

echo ========================================================
echo        HE THONG QUAN LY THU VIEN
echo        Library Management System v1.0
echo ========================================================
echo.
echo [INFO] Dang khoi dong he thong...
echo.

REM Kiem tra Java
java -version >nul 2>&1
if %errorlevel% neq 0 (
    echo [ERROR] Khong tim thay Java!
    echo.
    echo Vui long cai dat Java JDK 17 hoac cao hon tu:
    echo https://www.oracle.com/java/technologies/downloads/
    echo.
    pause
    exit /b 1
)

REM Kiem tra thu muc data
if not exist "data" (
    echo [WARNING] Thu muc data chua ton tai. Dang tao...
    mkdir data
    echo [INFO] Da tao thu muc data/
)

REM Kiem tra file data
if not exist "data\books.txt" (
    echo. > data\books.txt
    echo [INFO] Da tao file data\books.txt
)
if not exist "data\readers.txt" (
    echo. > data\readers.txt
    echo [INFO] Da tao file data\readers.txt
)
if not exist "data\library_log.txt" (
    echo. > data\library_log.txt
    echo [INFO] Da tao file data\library_log.txt
)

echo [INFO] Kiem tra du lieu hoan tat.
echo.

REM Chay chuong trinh
if exist "LibraryManagementSystem.jar" (
    echo [INFO] Chay tu file JAR...
    java -Dfile.encoding=UTF-8 -jar LibraryManagementSystem.jar
) else (
    echo [ERROR] Khong tim thay file LibraryManagementSystem.jar
    echo.
    echo Vui long dam bao file JAR nam trong thu muc hien tai.
    pause
    exit /b 1
)

echo.
echo ========================================================
echo        Cam on ban da su dung!
echo ========================================================
pause
