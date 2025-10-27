# Design Patterns trong Dự án

## Tổng quan

Dự án áp dụng 3 Design Patterns chính từ Gang of Four:
1. **Decorator Pattern** (Structural)
2. **Singleton Pattern** (Creational)
3. **Strategy Pattern** (Behavioral)

---

## 1. Decorator Pattern

### Mục đích
Thêm chức năng mượn/trả cho tài nguyên thư viện một cách động mà không thay đổi code gốc.

### Vấn đề giải quyết
- Không muốn sửa code của `LibraryItem`, `Book`, `CD`, `Magazine`
- Tránh tạo nhiều lớp con (BookBorrowable, CDBorrowable...)
- Cần thêm/bỏ chức năng động

### Cấu trúc

Component (Interface)
└── BorrowableItem

ConcreteComponent
└── LibraryItem (và các lớp con)

Decorator
└── BorrowLibraryItem
├── wraps: LibraryItem
├── currentBorrower: Reader
├── borrowDate: LocalDate
└── returnDate: LocalDate

### Code mẫu

// Tạo đối tượng gốc
Book book = new Book("B001", "Effective Java", ...);

// Decorate
BorrowLibraryItem borrowableBook = new BorrowLibraryItem(book);

// Thêm chức năng
borrowableBook.borrow(reader, LocalDate.now());

// Hiển thị (bao gồm info mượn/trả)
borrowableBook.displayInfo();

### Lợi ích
✅ Tuân thủ Open/Closed Principle  
✅ Không sửa code gốc  
✅ Thêm/bỏ chức năng linh hoạt  
✅ Có thể stack nhiều decorators  

### Hạn chế
❌ Tăng số lượng objects nhỏ  
❌ Khó debug khi có nhiều layers  

---

## 2. Singleton Pattern

### Mục đích
Đảm bảo chỉ có một instance của Logger trong toàn hệ thống.

### Vấn đề giải quyết
- Tránh tạo nhiều Logger instances
- Đảm bảo consistency khi ghi log
- Tiết kiệm tài nguyên (file I/O)

### Cấu trúc

Logger (Singleton)
├── private static final instance: Logger
├── private Logger() // Constructor
└── public static getInstance() // Global access

### Implementation: Eager Initialization

public class Logger {
// Eager initialization - thread-safe
private static final Logger instance = new Logger();
private Logger() {
    // Private constructor
}

public static Logger getInstance() {
    return instance;
}

public void log(String message) {
    // Logging logic
}
}

### Sử dụng

// Từ bất kỳ đâu trong code
Logger.getInstance().log("Thêm sách mới");

### Lợi ích
✅ Chỉ một instance duy nhất  
✅ Global access point  
✅ Thread-safe (eager init)  
✅ Tiết kiệm tài nguyên  

### Hạn chế
❌ Khó test (hard to mock)  
❌ Vi phạm SRP (nếu làm quá nhiều việc)  
❌ Có thể gây vấn đề trong môi trường concurrent  

---

## 3. Strategy Pattern

### Mục đích
Cho phép thay đổi thuật toán sắp xếp linh hoạt trong runtime.

### Vấn đề giải quyết
- Tránh if-else/switch-case dài
- Dễ dàng thêm tiêu chí sắp xếp mới
- Thay đổi thuật toán động

### Cấu trúc

Strategy (Interface)
└── SortStrategy

ConcreteStrategies
├── SortByTitle
├── SortByYear
└── SortByAvailability

Context
└── LibraryManager
└── sortStrategy: SortStrategy


### Code mẫu

**Strategy Interface:**
public interface SortStrategy {
void sort(List<LibraryItem> items);
String getStrategyName();
}

**Concrete Strategy:**
public class SortByTitle implements SortStrategy {
@Override
public void sort(List<LibraryItem> items) {
Collections.sort(items,
(o1, o2) -> o1.getTitle().compareTo(o2.getTitle()));
}
@Override
public String getStrategyName() {
    return "Sắp xếp theo tên";
}
}

**Context:**
public class LibraryManager {
private SortStrategy sortStrategy;
public void setSortStrategy(SortStrategy strategy) {
    this.sortStrategy = strategy;
}

public void sortItems() {
    sortStrategy.sort(items);
}
}

**Sử dụng:**
// Thay đổi strategy động
manager.setSortStrategy(new SortByTitle());
manager.sortItems();

manager.setSortStrategy(new SortByYear());
manager.sortItems();

### Lợi ích
✅ Tuân thủ Open/Closed Principle  
✅ Tách biệt thuật toán khỏi context  
✅ Thay đổi thuật toán runtime  
✅ Dễ test từng strategy riêng  

### Hạn chế
❌ Tăng số lượng classes  
❌ Client phải biết sự khác biệt giữa strategies  

---

## So sánh các Patterns

| Pattern | Loại | Mục đích | Vị trí trong dự án |
|---------|------|----------|-------------------|
| Decorator | Structural | Thêm chức năng động | Mượn/trả tài nguyên |
| Singleton | Creational | Một instance duy nhất | Logger |
| Strategy | Behavioral | Thay đổi thuật toán | Sắp xếp tài nguyên |

---

## Best Practices khi áp dụng

### Decorator Pattern
- ✅ Giữ decorator đơn giản
- ✅ Implement cùng interface với component
- ❌ Tránh quá nhiều layers

### Singleton Pattern
- ✅ Dùng eager initialization cho thread-safety
- ✅ Hoặc dùng enum singleton (best practice)
- ❌ Tránh làm quá nhiều việc trong singleton

### Strategy Pattern
- ✅ Mỗi strategy chỉ làm một việc
- ✅ Strategy phải stateless
- ❌ Tránh logic phức tạp trong context

---

## Tài liệu tham khảo

- Gamma, E., et al. (1994). *Design Patterns: Elements of Reusable Object-Oriented Software*
- Bloch, J. (2018). *Effective Java* (3rd ed.)
- Freeman, E., & Freeman, E. (2020). *Head First Design Patterns* (2nd ed.)

