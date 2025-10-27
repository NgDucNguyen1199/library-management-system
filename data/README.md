# Database Documentation

## Tổng quan

Dự án hiện tại sử dụng **File-based Storage** (lưu trữ bằng file text) để đơn giản hóa việc triển khai và phù hợp với yêu cầu đồ án.

File `init_data.sql` được chuẩn bị sẵn cho việc **migrate** sang hệ quản trị cơ sở dữ liệu quan hệ (MySQL/PostgreSQL) trong tương lai.

---

## Cấu trúc File hiện tại

### 1. books.txt
**Định dạng:**
<id>;<title>;<year>;<author>;<genre>;<pages>

**Ví dụ:**
B001;Effective Java;2018;Joshua Bloch;Programming;416
B002;Design Patterns;1994;Erich Gamma;Software Engineering;395

**Ý nghĩa các trường:**
- `id`: Mã sách duy nhất
- `title`: Tên sách
- `year`: Năm xuất bản
- `author`: Tác giả
- `genre`: Thể loại
- `pages`: Số trang

---

### 2. readers.txt
**Định dạng:**
<reader_id>;<name>;<address>;<phone>

**Ví dụ:**
R001;Trần Thị Bích Ngọc;123 Lê Lợi, Q1, TP.HCM;0909123456

**Ý nghĩa các trường:**
- `reader_id`: Mã độc giả duy nhất
- `name`: Họ tên
- `address`: Địa chỉ
- `phone`: Số điện thoại

---

### 3. transactions.txt
**Định dạng:**
<transaction_id>;<item_id>;<reader_id>;<borrow_date>;<return_date>;<status>

**Ví dụ:**
T001;B001;R001;2025-10-20;2025-10-27;RETURNED
T002;B003;R002;2025-10-21;;BORROWING

**Ý nghĩa các trường:**
- `transaction_id`: Mã giao dịch
- `item_id`: Mã tài nguyên
- `reader_id`: Mã độc giả
- `borrow_date`: Ngày mượn
- `return_date`: Ngày trả (để trống nếu chưa trả)
- `status`: Trạng thái (BORROWING/RETURNED)

---

## Migrate sang SQL Database

### Bước 1: Cài đặt MySQL/PostgreSQL
- MySQL: https://dev.mysql.com/downloads/mysql/
- PostgreSQL: https://www.postgresql.org/download/

### Bước 2: Chạy script khởi tạo
mysql -u root -p < scripts/init_data.sql

### Bước 3: Cập nhật code Java
Thay thế File I/O bằng JDBC:
// Thay vì đọc từ file
Connection conn = DriverManager.getConnection(
"jdbc:mysql://localhost:3306/library_management",
"username",
"password"
);

---

## Lợi ích khi migrate sang SQL

✅ **Performance tốt hơn** với dữ liệu lớn  
✅ **Query phức tạp** (JOIN, GROUP BY, aggregate functions)  
✅ **Transaction support** (ACID properties)  
✅ **Concurrent access** (nhiều user cùng lúc)  
✅ **Data integrity** (foreign keys, constraints)  
✅ **Backup/Restore** dễ dàng hơn  

---

## Kế hoạch tương lai

### Phase 1 (Hiện tại)
- File-based storage
- Đơn giản, dễ triển khai

### Phase 2 (Tương lai gần)
- MySQL database
- JDBC connection
- Basic CRUD operations

### Phase 3 (Tương lai xa)
- ORM (Hibernate/JPA)
- Connection pooling
- Advanced queries and views

---

## Lưu ý

- File data nằm trong thư mục `data/`
- **Không chỉnh sửa trực tiếp** các file khi chương trình đang chạy
- **Backup thường xuyên** để tránh mất dữ liệu
- Encoding: UTF-8 để hỗ trợ tiếng Việt

---

## Tài liệu tham khảo

- MySQL Documentation: https://dev.mysql.com/doc/
- JDBC Tutorial: https://docs.oracle.com/javase/tutorial/jdbc/
- File I/O in Java: https://docs.oracle.com/javase/tutorial/essential/io/

