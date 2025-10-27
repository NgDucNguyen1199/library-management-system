# Hệ thống Quản lý Thư viện (Library Management System)

![Java](https://img.shields.io/badge/Java-17+-orange.svg)
![Design Patterns](https://img.shields.io/badge/Design%20Patterns-3-blue.svg)
![License](https://img.shields.io/badge/license-MIT-green.svg)

## 📖 Giới thiệu

Hệ thống Quản lý Thư viện là một ứng dụng Java áp dụng các Design Patterns 
(Decorator, Singleton, Strategy) để quản lý tài nguyên thư viện, độc giả, 
và các hoạt động mượn/trả.

## ✨ Tính năng chính

- ✅ Quản lý tài nguyên: Sách, CD, Tạp chí
- ✅ Quản lý độc giả
- ✅ Mượn/trả tài nguyên với Decorator Pattern
- ✅ Ghi log hệ thống với Singleton Pattern
- ✅ Sắp xếp linh hoạt với Strategy Pattern
- ✅ Tìm kiếm tài nguyên theo ID và tên
- ✅ Lưu/đọc dữ liệu từ file

## 🏗️ Kiến trúc

- **Model:** Domain objects (LibraryItem, Book, CD, Magazine, Reader)
- **Decorator:** BorrowableItem, BorrowLibraryItem
- **Singleton:** Logger
- **Strategy:** SortStrategy, SortByTitle, SortByYear, SortByAvailability
- **Manager:** LibraryManager (Business Logic)
- **Main:** LibraryApp (Console UI)

## 🛠️ Công nghệ sử dụng

- Java SE 17+
- Collections Framework
- File I/O (BufferedReader, PrintWriter)
- PlantUML (cho sơ đồ UML)

## 📦 Cài đặt

Xem chi tiết tại [INSTALLATION.md](INSTALLATION.md)


## 📚 Tài liệu

- [Hướng dẫn sử dụng](USER_GUIDE.md)
- [Tài liệu API](API_DOCUMENTATION.md)
- [Design Patterns](DESIGN_PATTERNS.md)
- [Kiến trúc hệ thống](ARCHITECTURE.md)
- [FAQ](FAQ.md)

## 🤝 Đóng góp

Xem [CONTRIBUTING.md](CONTRIBUTING.md) để biết cách đóng góp cho dự án.

## 📝 License

Dự án này được phân phối dưới giấy phép MIT. Xem file `LICENSE` để biết thêm chi tiết.

## 👥 Tác giả

- **[Tên sinh viên]** - *Initial work* - [GitHub](https://github.com/username)

## 📞 Liên hệ

- Email: your.email@example.com
- GitHub: [@username](https://github.com/username)

## 🙏 Lời cảm ơn

- Giảng viên hướng dẫn: [ Đoàn Minh Khuê]
- Tài liệu tham khảo: Gang of Four Design Patterns
- Cộng đồng Java Việt Nam
