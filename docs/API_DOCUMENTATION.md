# Tài liệu API

## Package: model

### Class: LibraryItem (Abstract)

**Description:** Lớp trừu tượng đại diện cho tài nguyên thư viện.

**Attributes:**
private String id; // Mã tài nguyên
private String title; // Tên tài nguyên
private int yearPublished; // Năm xuất bản
private boolean available; // Trạng thái sẵn có

**Methods:**
// Constructor
public LibraryItem(String id, String title, int yearPublished)

// Getters
public String getId()
public String getTitle()
public int getYearPublished()
public boolean isAvailable()

// Setters
public void setAvailable(boolean available)

// Abstract methods
public abstract void displayInfo()

---

### Class: Book extends LibraryItem

**Description:** Đại diện cho sách.

**Additional Attributes:**
private String author; // Tác giả
private String genre; // Thể loại
private int pages; // Số trang

**Constructor:**
public Book(String id, String title, int year,
String author, String genre, int pages)

**Methods:**
public String getAuthor()
public String getGenre()
public int getPages()

@Override
public void displayInfo() // Hiển thị thông tin sách

---

## Package: decorator

### Interface: BorrowableItem

**Description:** Component interface cho Decorator Pattern.

**Methods:**
void displayInfo();
boolean borrow(Reader reader, LocalDate borrowDate);
boolean returnItem(LocalDate returnDate);
String getBorrowerInfo();

---

### Class: BorrowLibraryItem implements BorrowableItem

**Description:** Concrete Decorator thêm chức năng mượn/trả.

**Attributes:**
private LibraryItem item; // Item được decorate
private Reader currentBorrower; // Người đang mượn
private LocalDate borrowDate; // Ngày mượn
private LocalDate returnDate; // Ngày trả

**Constructor:**
public BorrowLibraryItem(LibraryItem item)

**Methods:**
@Override
public void displayInfo()

@Override
public boolean borrow(Reader reader, LocalDate borrowDate)
// Returns: true nếu mượn thành công, false nếu đã được mượn

@Override
public boolean returnItem(LocalDate returnDate)
// Returns: true nếu trả thành công, false nếu chưa được mượn

@Override
public String getBorrowerInfo()
// Returns: Thông tin người mượn hoặc "Chưa có người mượn"

public LibraryItem getItem()
// Returns: Item gốc được wrap

---

## Package: singleton

### Class: Logger

**Description:** Singleton class quản lý logging.

**Methods:**
// Static method để lấy instance
public static Logger getInstance()
// Returns: Instance duy nhất của Logger

// Ghi log
public void log(String message)
// Parameters:
// message - Nội dung log
// Side effects:
// - In ra console
// - Ghi vào file data/library_log.txt

**Usage Example:**
Logger.getInstance().log("Thêm sách mới");

---

## Package: strategy

### Interface: SortStrategy

**Description:** Strategy interface định nghĩa thuật toán sắp xếp.

**Methods:**
void sort(List<LibraryItem> items);
String getStrategyName();

---

### Class: SortByTitle implements SortStrategy

**Description:** Sắp xếp theo tên (A-Z).

**Methods:**
@Override
public void sort(List<LibraryItem> items)
// Sắp xếp items theo title (lexicographic order)

@Override
public String getStrategyName()
// Returns: "Sắp xếp theo tên"

---

## Package: manager

### Class: LibraryManager

**Description:** Business logic layer quản lý toàn bộ hệ thống.

**Attributes:**
private List<LibraryItem> items;
private List<Reader> readers;
private Map<String, BorrowLibraryItem> borrowedItems;
private SortStrategy sortStrategy;
private Logger logger;

**Methods:**

**Quản lý tài nguyên:**
public void addItem(LibraryItem item)
// Thêm tài nguyên vào hệ thống

public void removeItem(String id)
// Xóa tài nguyên theo ID

public LibraryItem findItemById(String id)
// Returns: LibraryItem hoặc null nếu không tìm thấy

public void displayAllItems()
// Hiển thị tất cả tài nguyên

**Quản lý độc giả:**
public void addReader(Reader reader)
// Thêm độc giả mới

public Reader findReaderById(String id)
// Returns: Reader hoặc null

**Mượn/trả:**
public void borrowItem(String itemId, String readerId, LocalDate date)
// Cho mượn tài nguyên
// Throws: IllegalArgumentException nếu item/reader không tồn tại

public void returnItem(String itemId, LocalDate date)
// Trả tài nguyên

**Sắp xếp:**
public void setSortStrategy(SortStrategy strategy)
// Thiết lập chiến lược sắp xếp

public void sortItems()
// Thực hiện sắp xếp theo strategy hiện tại

**File I/O:**
public void saveToFile()
// Lưu dữ liệu vào file

public void loadFromFile()
// Đọc dữ liệu từ file

---

## Package: main

### Class: LibraryApp

**Description:** Entry point của ứng dụng.

**Methods:**
public static void main(String[] args)
// Main method khởi động ứng dụng

private static void displayMenu()
// Hiển thị menu chính

private static void addBook()
// Xử lý thêm sách từ console

private static void borrowItem()
// Xử lý cho mượn

private static void sortItems()
// Xử lý sắp xếp

---

## Ví dụ sử dụng

### Thêm và mượn sách

// Tạo LibraryManager
LibraryManager manager = new LibraryManager();

// Thêm sách
Book book = new Book("B001", "Effective Java", 2018,
"Joshua Bloch", "Programming", 416);
manager.addItem(book);

// Thêm độc giả
Reader reader = new Reader("R001", "Nguyễn Văn A",
"123 Lê Lợi", "0909123456");
manager.addReader(reader);

// Cho mượn
manager.borrowItem("B001", "R001", LocalDate.now());

### Sắp xếp với Strategy Pattern

// Sắp xếp theo tên
manager.setSortStrategy(new SortByTitle());
manager.sortItems();

// Thay đổi strategy
manager.setSortStrategy(new SortByYear());
manager.sortItems();

### Logging
// Logger tự động được gọi từ LibraryManager
// Hoặc có thể gọi trực tiếp
Logger.getInstance().log("Custom log message");
undefined