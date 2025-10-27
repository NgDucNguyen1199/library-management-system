-- ============================================================================
-- Script khởi tạo database cho hệ thống quản lý thư viện
-- Dự án: Library Management System
-- Version: 1.0
-- Date: 2025-10-27
-- ============================================================================

-- Tạo database
CREATE DATABASE IF NOT EXISTS library_management
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

USE library_management;

-- ============================================================================
-- Bảng: library_items (Tài nguyên thư viện)
-- ============================================================================
CREATE TABLE IF NOT EXISTS library_items (
    id VARCHAR(50) PRIMARY KEY,
    title VARCHAR(255) NOT NULL,
    year_published INT NOT NULL,
    item_type ENUM('BOOK', 'CD', 'MAGAZINE') NOT NULL,
    available BOOLEAN DEFAULT TRUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_title (title),
    INDEX idx_year (year_published),
    INDEX idx_available (available)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- ============================================================================
-- Bảng: books (Sách - kế thừa từ library_items)
-- ============================================================================
CREATE TABLE IF NOT EXISTS books (
    id VARCHAR(50) PRIMARY KEY,
    author VARCHAR(255) NOT NULL,
    genre VARCHAR(100),
    pages INT,
    FOREIGN KEY (id) REFERENCES library_items(id) ON DELETE CASCADE,
    INDEX idx_author (author),
    INDEX idx_genre (genre)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- ============================================================================
-- Bảng: cds (CD - kế thừa từ library_items)
-- ============================================================================
CREATE TABLE IF NOT EXISTS cds (
    id VARCHAR(50) PRIMARY KEY,
    artist VARCHAR(255) NOT NULL,
    number_of_tracks INT,
    FOREIGN KEY (id) REFERENCES library_items(id) ON DELETE CASCADE,
    INDEX idx_artist (artist)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- ============================================================================
-- Bảng: magazines (Tạp chí - kế thừa từ library_items)
-- ============================================================================
CREATE TABLE IF NOT EXISTS magazines (
    id VARCHAR(50) PRIMARY KEY,
    issue_number INT NOT NULL,
    publisher VARCHAR(255),
    FOREIGN KEY (id) REFERENCES library_items(id) ON DELETE CASCADE,
    INDEX idx_publisher (publisher)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- ============================================================================
-- Bảng: readers (Độc giả)
-- ============================================================================
CREATE TABLE IF NOT EXISTS readers (
    reader_id VARCHAR(50) PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    address VARCHAR(500),
    phone VARCHAR(20),
    registration_date DATE DEFAULT (CURRENT_DATE),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    INDEX idx_name (name)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- ============================================================================
-- Bảng: borrow_transactions (Giao dịch mượn/trả)
-- ============================================================================
CREATE TABLE IF NOT EXISTS borrow_transactions (
    transaction_id INT AUTO_INCREMENT PRIMARY KEY,
    item_id VARCHAR(50) NOT NULL,
    reader_id VARCHAR(50) NOT NULL,
    borrow_date DATE NOT NULL,
    expected_return_date DATE,
    actual_return_date DATE,
    status ENUM('BORROWING', 'RETURNED', 'OVERDUE') DEFAULT 'BORROWING',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (item_id) REFERENCES library_items(id) ON DELETE CASCADE,
    FOREIGN KEY (reader_id) REFERENCES readers(reader_id) ON DELETE CASCADE,
    INDEX idx_item (item_id),
    INDEX idx_reader (reader_id),
    INDEX idx_borrow_date (borrow_date),
    INDEX idx_status (status)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- ============================================================================
-- Bảng: system_logs (Log hệ thống)
-- ============================================================================
CREATE TABLE IF NOT EXISTS system_logs (
    log_id INT AUTO_INCREMENT PRIMARY KEY,
    log_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    action VARCHAR(100) NOT NULL,
    details TEXT,
    user_id VARCHAR(50),
    INDEX idx_log_time (log_time),
    INDEX idx_action (action)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- ============================================================================
-- Dữ liệu mẫu: library_items và books
-- ============================================================================
INSERT INTO library_items (id, title, year_published, item_type) VALUES
('B001', 'Effective Java', 2018, 'BOOK'),
('B002', 'Design Patterns', 1994, 'BOOK'),
('B003', 'Clean Code', 2008, 'BOOK'),
('B004', 'Head First Java', 2016, 'BOOK'),
('B005', 'Sapiens', 2019, 'BOOK');

INSERT INTO books (id, author, genre, pages) VALUES
('B001', 'Joshua Bloch', 'Programming', 416),
('B002', 'Erich Gamma', 'Software Engineering', 395),
('B003', 'Robert C. Martin', 'Software Engineering', 464),
('B004', 'Kathy Sierra', 'Programming', 720),
('B005', 'Yuval Noah Harari', 'History', 512);

-- ============================================================================
-- Dữ liệu mẫu: readers
-- ============================================================================
INSERT INTO readers (reader_id, name, address, phone) VALUES
('R001', 'Trần Thị Bích Ngọc', '123 Lê Lợi, Q1, TP.HCM', '0909123456'),
('R002', 'Phạm Văn Khoa', '56 Ngô Quyền, Đà Nẵng', '0939123654'),
('R003', 'Lê Minh Trang', '99 Trần Hưng Đạo, Hà Nội', '0987654321'),
('R004', 'Ngô Duy Anh', '01 Trần Quang Khải, Huế', '0918567234');

-- ============================================================================
-- Dữ liệu mẫu: borrow_transactions
-- ============================================================================
INSERT INTO borrow_transactions (item_id, reader_id, borrow_date, expected_return_date, actual_return_date, status) VALUES
('B001', 'R001', '2025-10-20', '2025-10-27', '2025-10-27', 'RETURNED'),
('B003', 'R002', '2025-10-21', '2025-10-28', NULL, 'BORROWING'),
('B005', 'R003', '2025-10-22', '2025-10-29', '2025-10-26', 'RETURNED');

-- ============================================================================
-- Views hữu ích
-- ============================================================================

-- View: Danh sách sách đang được mượn
CREATE OR REPLACE VIEW v_borrowed_books AS
SELECT 
    b.id,
    b.title,
    bk.author,
    r.name AS borrower_name,
    r.phone AS borrower_phone,
    bt.borrow_date,
    bt.expected_return_date,
    DATEDIFF(CURRENT_DATE, bt.expected_return_date) AS days_overdue
FROM library_items b
JOIN books bk ON b.id = bk.id
JOIN borrow_transactions bt ON b.id = bt.item_id
JOIN readers r ON bt.reader_id = r.reader_id
WHERE bt.status = 'BORROWING';

-- View: Thống kê mượn sách theo độc giả
CREATE OR REPLACE VIEW v_reader_statistics AS
SELECT 
    r.reader_id,
    r.name,
    COUNT(bt.transaction_id) AS total_borrowed,
    SUM(CASE WHEN bt.status = 'BORROWING' THEN 1 ELSE 0 END) AS currently_borrowing,
    SUM(CASE WHEN bt.status = 'RETURNED' THEN 1 ELSE 0 END) AS total_returned
FROM readers r
LEFT JOIN borrow_transactions bt ON r.reader_id = bt.reader_id
GROUP BY r.reader_id, r.name;

-- ============================================================================
-- Stored Procedures
-- ============================================================================

-- Procedure: Mượn sách
DELIMITER //
CREATE PROCEDURE sp_borrow_item(
    IN p_item_id VARCHAR(50),
    IN p_reader_id VARCHAR(50),
    IN p_borrow_date DATE,
    IN p_expected_return_date DATE
)
BEGIN
    DECLARE v_available BOOLEAN;
    
    -- Kiểm tra tài nguyên có sẵn không
    SELECT available INTO v_available 
    FROM library_items 
    WHERE id = p_item_id;
    
    IF v_available = TRUE THEN
        -- Cập nhật trạng thái
        UPDATE library_items 
        SET available = FALSE 
        WHERE id = p_item_id;
        
        -- Thêm giao dịch
        INSERT INTO borrow_transactions (item_id, reader_id, borrow_date, expected_return_date)
        VALUES (p_item_id, p_reader_id, p_borrow_date, p_expected_return_date);
        
        -- Log
        INSERT INTO system_logs (action, details)
        VALUES ('BORROW', CONCAT('Item: ', p_item_id, ' - Reader: ', p_reader_id));
        
        SELECT 'SUCCESS' AS result;
    ELSE
        SELECT 'ITEM_NOT_AVAILABLE' AS result;
    END IF;
END //
DELIMITER ;

-- Procedure: Trả sách
DELIMITER //
CREATE PROCEDURE sp_return_item(
    IN p_item_id VARCHAR(50),
    IN p_actual_return_date DATE
)
BEGIN
    -- Cập nhật giao dịch
    UPDATE borrow_transactions 
    SET actual_return_date = p_actual_return_date,
        status = 'RETURNED'
    WHERE item_id = p_item_id AND status = 'BORROWING';
    
    -- Cập nhật trạng thái tài nguyên
    UPDATE library_items 
    SET available = TRUE 
    WHERE id = p_item_id;
    
    -- Log
    INSERT INTO system_logs (action, details)
    VALUES ('RETURN', CONCAT('Item: ', p_item_id));
    
    SELECT 'SUCCESS' AS result;
END //
DELIMITER ;

-- ============================================================================
-- Hoàn thành khởi tạo database
-- ============================================================================
SELECT 'Database library_management initialized successfully!' AS message;
