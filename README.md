# 📚 Library Management System - Quản lý Thư viện

![Java](https://img.shields.io/badge/Java-17+-orange.svg)
![Design Patterns](https://img.shields.io/badge/Design%20Patterns-Decorator--Singleton--Strategy-blue.svg)
![License](https://img.shields.io/badge/license-MIT-green.svg)

---

> **MSSV:** 2212429  
> **Họ tên:** Nguyễn Đức Nguyên  
> **Lớp:** CTK46A  
> **Email:** 2212429@dlu.edu.vn

---

## 🎯 Giới thiệu

Ứng dụng quản lý thư viện trên nền tảng Java, hỗ trợ đầy đủ các chức năng thực tế:  
- Quản lý tài nguyên: Sách, CD, Tạp chí  
- Quản lý độc giả  
- Cho mượn/trả tài nguyên  
- Ghi log hoạt động  
- Sắp xếp và tìm kiếm linh hoạt  

Dự án áp dụng 3 mẫu thiết kế tiêu biểu:
- **Decorator Pattern:** Quản lý mượn/trả
- **Singleton Pattern:** Quản lý logging hệ thống
- **Strategy Pattern:** Sắp xếp dữ liệu

---

## 📦 Cấu trúc thư mục
library-management-system/
├── src/
│ ├── model/
│ ├── decorator/
│ ├── singleton/
│ ├── strategy/
│ ├── manager/
│ └── main/
├── data/
├── docs/
│ ├── diagrams/
│ └── screenshots/
├── scripts/
├── README.md
├── .gitignore
└── LICENSE

---

## 🛠️ Cài đặt và chạy

### Yêu cầu:
- Java JDK 17 trở lên
- Máy tính Windows/Linux/macOS

### Hướng dẫn nhanh:

Clone repository
git clone https://github.com/NgDucNguyen1199/library-management-system.git
cd library-management-system

Compile source code
javac -d bin -sourcepath src src/**/*.java

Chạy chương trình
java -cp bin main.LibraryApp

Hoặc chạy với file JAR (nếu có sẵn)
java -jar LibraryManagementSystem.jar

### Script tiện ích:
- Windows: chạy `run.bat`
- Linux/Mac: chạy `./run.sh`

---

## ✨ Tính năng

- Thêm/xóa/sửa/xem sách, CD, tạp chí
- Quản lý độc giả
- Mượn/trả tài nguyên (Decorator Pattern)
- Sắp xếp theo tên, năm xuất bản, trạng thái (Strategy Pattern)
- Ghi log mọi thao tác (Singleton Pattern)
- Tìm kiếm tài nguyên theo ID hoặc tên
- Lưu/đọc dữ liệu từ file text

---

## 🧑‍💻 Công nghệ và mẫu thiết kế

- Java SE 17+, Collections Framework
- Decorator, Singleton, Strategy (GOF)
- Console UI (menu-driven)
- File I/O, UTF-8 encoding
- Clean Code, SOLID principles

---

## 🖼️ Screenshots

Xem trong [docs/screenshots](docs/screenshots):  
- `menu.png`  – Menu chính  
- `add_book.png` – Thêm sách mới  
- `borrow.png` – Mượn sách  
- `sort.png` – Sắp xếp tài nguyên  

---

## 📚 Tài liệu bổ sung

- [Hướng dẫn sử dụng & cài đặt](docs/USER_GUIDE.md)
- [Giải thích Design Patterns](docs/DESIGN_PATTERNS.md)
- [API Documentation](docs/API_DOCUMENTATION.md)
- [UML diagrams](docs/diagrams/)

---

## 📃 License

Distributed under the MIT License. See `LICENSE` for more information.

---

## 👨‍🎓 Tác giả

- **Nguyễn Đức Nguyên**  
- MSSV: 2212429  
- Email: 2212429@dlu.edu.vn  
- Lớp: CTK46A  
- [GitHub cá nhân](https://github.com/NgDucNguyen1199)

---

## 🤝 Đóng góp & Liên hệ

Mọi ý kiến đóng góp, issue hoặc trao đổi vui lòng gửi qua [Issues](https://github.com/NgDucNguyen1199/library-management-system/issues) hoặc email phía trên.

**Chúc quý thầy/cô và bạn đọc sử dụng hiệu quả!**
