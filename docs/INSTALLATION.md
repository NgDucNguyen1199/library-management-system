# Hướng dẫn Cài đặt

## Yêu cầu hệ thống

### Phần cứng tối thiểu
- CPU: Intel Core i3 hoặc tương đương
- RAM: 4GB
- Ổ cứng: 100MB dung lượng trống

### Phần mềm
- **Java Development Kit (JDK):** Version 17 hoặc cao hơn
- **IDE (khuyến nghị):**
  - IntelliJ IDEA Community Edition 2024+
  - Eclipse IDE for Java Developers 2024+
  - Visual Studio Code + Java Extension Pack

## Cài đặt Java JDK

### Windows

1. Tải JDK từ Oracle:
https://www.oracle.com/java/technologies/downloads/

2. Chạy file cài đặt và làm theo hướng dẫn

3. Thiết lập biến môi trường:
- Nhấn `Win + R`, gõ `sysdm.cpl`
- Tab "Advanced" → "Environment Variables"
- Thêm `JAVA_HOME` trỏ đến thư mục cài đặt JDK
- Thêm `%JAVA_HOME%\bin` vào `PATH`

4. Kiểm tra cài đặt:
java -version
javac -version
### Linux (Ubuntu/Debian)
Cài đặt OpenJDK 17
sudo apt update
sudo apt install openjdk-17-jdk
Kiểm tra
java -version
javac -version

### macOS

Sử dụng Homebrew
brew install openjdk@17

Link với hệ thống
sudo ln -sfn /opt/homebrew/opt/openjdk@17/libexec/openjdk.jdk
/Library/Java/JavaVirtualMachines/openjdk-17.jdk

Kiểm tra
java -version

## Cài đặt dự án

### Bước 1: Clone hoặc giải nén

**Từ Git:**
git clone
cd library-management-system

**Từ file zip:**
unzip library-management-system.zip
cd library-management-system

### Bước 2: Kiểm tra cấu trúc

Đảm bảo cấu trúc như sau:
LibraryManagementSystem/
├── src/
├── data/
└── docs/


### Bước 3: Tạo thư mục output

mkdir -p bin


### Bước 4: Biên dịch

**Windows:**

javac -d bin -sourcepath src src\main*.java src\model*.java ^
src\decorator*.java src\singleton*.java src\strategy*.java ^
src\manager*.java


**Linux/macOS:**

javac -d bin -sourcepath src $(find src -name "*.java")

text


### Bước 5: Chạy

java -cp bin main.LibraryApp



## Cài đặt với IDE

### IntelliJ IDEA

1. File → Open → Chọn thư mục `LibraryManagementSystem`
2. Right-click `src` → Mark Directory as → Sources Root
3. Right-click `main.LibraryApp` → Run 'LibraryApp.main()'

### Eclipse

1. File → Import → Existing Projects into Workspace
2. Chọn thư mục `LibraryManagementSystem`
3. Right-click `LibraryApp.java` → Run As → Java Application

### Visual Studio Code

1. Mở thư mục `LibraryManagementSystem`
2. Cài đặt Extension Pack for Java
3. Click Run trong `LibraryApp.java`

## Xử lý sự cố

### Lỗi: "javac is not recognized"
- Kiểm tra PATH có chứa đường dẫn đến JDK bin chưa
- Restart terminal/IDE sau khi thiết lập biến môi trường

### Lỗi: "Cannot find symbol"
- Đảm bảo biên dịch tất cả file .java
- Kiểm tra package declarations phù hợp với cấu trúc thư mục

### Lỗi: "UnsupportedClassVersionError"
- JDK version không khớp (cần Java 17+)
- Cập nhật JDK lên version mới hơn

## Kiểm tra cài đặt thành công

Sau khi chạy, bạn sẽ thấy menu:
========== HỆ THỐNG QUẢN LÝ THƯ VIỆN ==========

Thêm sách

Thêm độc giả
...

Nếu thấy menu này, cài đặt thành công! 🎉
