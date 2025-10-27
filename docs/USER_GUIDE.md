# Hướng dẫn Sử dụng

## Mục lục
- [Khởi động ứng dụng](#khởi-động)
- [Menu chính](#menu-chính)
- [Quản lý tài nguyên](#quản-lý-tài-nguyên)
- [Quản lý độc giả](#quản-lý-độc-giả)
- [Mượn và trả sách](#mượn-trả)
- [Sắp xếp và tìm kiếm](#sắp-xếp-tìm-kiếm)
- [Lưu dữ liệu](#lưu-dữ-liệu)

## Khởi động ứng dụng

java -cp bin main.LibraryApp


Ứng dụng sẽ tự động đọc dữ liệu từ các file trong thư mục `data/`.

## Menu chính

Sau khi khởi động, bạn sẽ thấy menu:

========== HỆ THỐNG QUẢN LÝ THƯ VIỆN ==========

Thêm sách

Thêm CD

Thêm độc giả

Hiển thị tất cả tài nguyên

Tìm kiếm tài nguyên

Cho mượn tài nguyên

Trả tài nguyên

Sắp xếp tài nguyên

Lưu dữ liệu

Thoát
Lựa chọn: _

## Quản lý tài nguyên

### Thêm sách mới

1. Chọn `1` từ menu chính
2. Nhập thông tin theo yêu cầu:
Nhập mã sách: B001
Nhập tên sách: Effective Java
Nhập năm xuất bản: 2018
Nhập tác giả: Joshua Bloch
Nhập thể loại: Programming
Nhập số trang: 416

3. Hệ thống xác nhận: `Thêm sách thành công!`

### Thêm CD

1. Chọn `2` từ menu chính
2. Nhập thông tin:
Nhập mã CD: C001
Nhập tên CD: Greatest Hits
Nhập năm xuất bản: 2020
Nhập ca sĩ: Artist Name
Nhập số bài hát: 15

### Hiển thị tất cả tài nguyên

1. Chọn `4` từ menu chính
2. Hệ thống hiển thị danh sách:
=== DANH SÁCH TÀI NGUYÊN ===

=== SÁCH ===
ID: B001, Tên: Effective Java, Năm: 2018
Tác giả: Joshua Bloch
Thể loại: Programming
Số trang: 416
Trạng thái: Còn sẵn
=== ĐĨA CD ===
ID: C001, Tên: Greatest Hits, Năm: 2020
Ca sĩ: Artist Name
Số bài hát: 15
Trạng thái: Còn sẵn

## Quản lý độc giả

### Thêm độc giả mới

1. Chọn `3` từ menu chính
2. Nhập thông tin:
Nhập mã độc giả: R001
Nhập tên: Nguyễn Văn A
Nhập địa chỉ: 123 Lê Lợi, Q1, TP.HCM
Nhập số điện thoại: 0909123456
3. Hệ thống xác nhận: `Thêm độc giả thành công!`

## Mượn và trả sách

### Cho mượn tài nguyên

1. Chọn `6` từ menu chính
2. Nhập thông tin:
Nhập mã tài nguyên: B001
Nhập mã độc giả: R001
3. Hệ thống xử lý và thông báo:
Cho mượn thành công: Effective Java
LOG: [2025-10-24 11:00:00] Cho mượn: Effective Java - Độc giả: Nguyễn Văn A

**Lưu ý:**
- Tài nguyên phải có sẵn (chưa được mượn)
- Độc giả phải tồn tại trong hệ thống
- Một tài nguyên chỉ có thể được một độc giả mượn tại một thời điểm

### Trả tài nguyên

1. Chọn `7` từ menu chính
2. Nhập mã tài nguyên:
Nhập mã tài nguyên: B001
3. Hệ thống xác nhận:
Trả sách thành công: Effective Java
LOG: [2025-10-24 12:00:00] Trả tài nguyên: Effective Java

## Sắp xếp và tìm kiếm

### Sắp xếp tài nguyên

1. Chọn `8` từ menu chính
2. Chọn tiêu chí sắp xếp:
=== CHỌN CHIẾN LƯỢC SẮP XẾP ===

Sắp xếp theo tên

Sắp xếp theo năm xuất bản

Sắp xếp theo trạng thái
Lựa chọn: 1
3. Hệ thống sắp xếp và hiển thị kết quả

**Giải thích các tiêu chí:**
- **Theo tên:** Sắp xếp A-Z
- **Theo năm:** Sắp xếp từ cũ đến mới
- **Theo trạng thái:** Tài nguyên còn sẵn hiển thị trước

### Tìm kiếm tài nguyên

1. Chọn `5` từ menu chính
2. Chọn loại tìm kiếm:
=== TÌM KIẾM TÀI NGUYÊN ===

Tìm theo mã

Tìm theo tên
Lựa chọn: _

**Tìm theo mã:**
Nhập mã cần tìm: B001

Kết quả:
ID: B001 - Effective Java (2018)

**Tìm theo tên:**
Nhập tên cần tìm: Java

Tìm thấy 2 kết quả:

ID: B001 - Effective Java (2018)

ID: B005 - Head First Java (2016)

## Lưu dữ liệu

### Lưu thủ công

1. Chọn `9` từ menu chính
2. Hệ thống lưu dữ liệu và xác nhận:
LOG: [2025-10-24 13:00:00] Lưu dữ liệu vào file thành công

### Lưu tự động khi thoát

- Chọn `0` để thoát
- Hệ thống tự động lưu dữ liệu trước khi đóng

## File log

Tất cả hoạt động được ghi vào file `data/library_log.txt`:

[2025-10-24 10:00:00] Khởi tạo hệ thống thư viện
[2025-10-24 10:01:00] Thêm tài nguyên: Effective Java
[2025-10-24 11:00:00] Cho mượn: Effective Java - Độc giả: Nguyễn Văn A
[2025-10-24 12:00:00] Trả tài nguyên: Effective Java

## Mẹo sử dụng

### Phím tắt
- Không có phím tắt, chỉ nhập số tương ứng với menu

### Best practices
1. **Luôn lưu dữ liệu** sau khi thay đổi quan trọng (chọn menu 9)
2. **Kiểm tra log** để theo dõi hoạt động hệ thống
3. **Backup file data/** thường xuyên

### Xử lý lỗi thường gặp

**"Không tìm thấy tài nguyên"**
- Kiểm tra mã tài nguyên đã nhập đúng chưa
- Xem danh sách (menu 4) để xác nhận mã

**"Tài nguyên đã được mượn"**
- Kiểm tra trạng thái tài nguyên
- Chỉ có thể mượn khi trạng thái là "Còn sẵn"

**"Không tìm thấy độc giả"**
- Đảm bảo đã thêm độc giả trước khi cho mượn
- Kiểm tra mã độc giả

## Liên hệ hỗ trợ

Nếu gặp vấn đề, vui lòng:
1. Kiểm tra [FAQ](FAQ.md)
2. Mở issue trên GitHub
3. Email: 2212429@dlu.edu.vn
