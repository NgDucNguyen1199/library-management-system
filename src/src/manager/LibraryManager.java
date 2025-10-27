package manager;

import model.*;
import decorator.*;
import singleton.Logger;
import strategy.SortStrategy;
import java.util.*;
import java.io.*;
import java.time.LocalDate;

/**
 * Quản lý toàn bộ nghiệp vụ thư viện
 * @author Nguyễn Đức Nguyên - 2212429
 */
public class LibraryManager {
    private List<Reader> readers;
    private List<LibraryItem> items;
    private Map<String, BorrowLibraryItem> borrowedItems;
    private SortStrategy sortStrategy;
    private Logger logger;

    public LibraryManager() {
        this.items = new ArrayList<>();
        this.readers = new ArrayList<>();
        this.borrowedItems = new HashMap<>();
        this.logger = Logger.getInstance();
        logger.log("Khởi tạo hệ thống thư viện");
    }

    // ===== Quản lý tài nguyên =====
    
    public void addItem(LibraryItem item) {
        items.add(item);
        logger.log("Thêm tài nguyên: " + item.getTitle());
        System.out.println("Thêm thành công!");
    }

    public void addMagazine(Magazine magazine) {
        items.add(magazine);
        logger.log("Thêm tạp chí: " + magazine.getTitle());
        System.out.println("Thêm tạp chí thành công!");
    }

    public void addCD(CD cd) {
        items.add(cd);
        logger.log("Thêm CD: " + cd.getTitle());
        System.out.println("Thêm CD thành công!");
    }

    public void removeItem(String id) {
        LibraryItem item = findItemById(id);
        if (item != null) {
            items.remove(item);
            logger.log("Xóa tài nguyên: " + item.getTitle());
            System.out.println("Xóa thành công!");
        } else {
            System.out.println("Không tìm thấy tài nguyên với ID: " + id);
        }
    }

    public LibraryItem findItemById(String id) {
        for (LibraryItem item : items) {
            if (item.getId().equalsIgnoreCase(id)) return item;
        }
        return null;
    }
    
    public List<LibraryItem> findItemsByTitle(String title) {
        List<LibraryItem> results = new ArrayList<>();
        for (LibraryItem item : items) {
            if (item.getTitle().toLowerCase().contains(title.toLowerCase())) {
                results.add(item);
            }
        }
        return results;
    }

    public void displayAllItems() {
        if (items.isEmpty()) {
            System.out.println("\nKhông có tài nguyên nào trong thư viện!");
            return;
        }
        System.out.println("\n=== DANH SÁCH TÀI NGUYÊN ===");
        for (LibraryItem item : items) {
            item.displayInfo();
            System.out.println("---");
        }
    }

    // ===== Quản lý độc giả =====
    
    public void addReader(Reader reader) {
        readers.add(reader);
        logger.log("Thêm độc giả: " + reader.getName());
        System.out.println("Thêm độc giả thành công!");
    }

    public Reader findReaderById(String id) {
        for (Reader reader : readers) {
            if (reader.getReaderId().equalsIgnoreCase(id)) return reader;
        }
        return null;
    }
    
    public void displayAllReaders() {
        if (readers.isEmpty()) {
            System.out.println("\nKhông có độc giả nào!");
            return;
        }
        System.out.println("\n=== DANH SÁCH ĐỘC GIẢ ===");
        for (Reader reader : readers) {
            reader.displayInfo();
            System.out.println("---");
        }
    }

    // ===== Strategy Pattern - Sắp xếp =====
    
    public void setSortStrategy(SortStrategy strategy) {
        this.sortStrategy = strategy;
        logger.log("Đổi chiến lược sắp xếp: " + strategy.getStrategyName());
    }

    public void sortItems() {
        if (sortStrategy != null) {
            sortStrategy.sort(items);
            System.out.println("Đã sắp xếp theo: " + sortStrategy.getStrategyName());
        } else {
            System.out.println("Chưa chọn chiến lược sắp xếp!");
        }
    }

    // ===== Decorator Pattern - Mượn/Trả =====
    
    public void borrowItem(String itemId, String readerId, LocalDate date) {
        LibraryItem item = findItemById(itemId);
        Reader reader = findReaderById(readerId);
        
        if (item == null) {
            System.out.println("Không tìm thấy tài nguyên với ID: " + itemId);
            return;
        }
        if (reader == null) {
            System.out.println("Không tìm thấy độc giả với ID: " + readerId);
            return;
        }
        if (!item.isAvailable()) {
            System.out.println("Tài nguyên này đang được mượn!");
            return;
        }
        
        BorrowLibraryItem borrowItem = new BorrowLibraryItem(item);
        if (borrowItem.borrow(reader, date)) {
            borrowedItems.put(itemId, borrowItem);
            logger.log("Cho mượn: " + item.getTitle() + " - Độc giả: " + reader.getName());
        }
    }

    public void returnItem(String itemId, LocalDate date) {
        BorrowLibraryItem borrowItem = borrowedItems.get(itemId);
        if (borrowItem != null) {
            if (borrowItem.returnItem(date)) {
                borrowedItems.remove(itemId);
                logger.log("Trả tài nguyên: " + borrowItem.getItem().getTitle());
            }
        } else {
            System.out.println("Tài nguyên này chưa được mượn!");
        }
    }

    // ===== File I/O - Load/Save =====
    
    public void saveToFile() {
        // Save Books
        try (PrintWriter writer = new PrintWriter(new FileWriter("data/books.txt", false))) {
            for (LibraryItem item : items) {
                if (item instanceof Book) {
                    Book book = (Book) item;
                    writer.println(book.getId() + ";" + book.getTitle() + ";" +
                            book.getYearPublished() + ";" + book.getAuthor() + ";" +
                            book.getGenre() + ";" + book.getPages());
                }
            }
        } catch (IOException e) {
            logger.log("Lỗi lưu books.txt: " + e.getMessage());
        }

        // Save CDs
        try (PrintWriter writer = new PrintWriter(new FileWriter("data/cds.txt", false))) {
            for (LibraryItem item : items) {
                if (item instanceof CD) {
                    CD cd = (CD) item;
                    writer.println(cd.toFileFormat());
                }
            }
        } catch (IOException e) {
            logger.log("Lỗi lưu cds.txt: " + e.getMessage());
        }

        // Save Magazines
        try (PrintWriter writer = new PrintWriter(new FileWriter("data/magazines.txt", false))) {
            for (LibraryItem item : items) {
                if (item instanceof Magazine) {
                    Magazine mag = (Magazine) item;
                    writer.println(mag.toFileFormat());
                }
            }
        } catch (IOException e) {
            logger.log("Lỗi lưu magazines.txt: " + e.getMessage());
        }

        // Save Readers
        try (PrintWriter writer = new PrintWriter(new FileWriter("data/readers.txt", false))) {
            for (Reader reader : readers) {
                writer.println(reader.getReaderId() + ";" + reader.getName() + ";" +
                             reader.getAddress() + ";" + reader.getPhone());
            }
        } catch (IOException e) {
            logger.log("Lỗi lưu readers.txt: " + e.getMessage());
        }

        logger.log("Lưu dữ liệu vào file thành công");
        System.out.println("Đã lưu dữ liệu!");
    }

    public void loadFromFile() {
        // Load Books
        try (BufferedReader reader = new BufferedReader(new FileReader("data/books.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                String[] parts = line.split(";");
                if (parts.length == 6) {
                    Book book = new Book(parts[0], parts[1],
                            Integer.parseInt(parts[2]), parts[3], parts[4],
                            Integer.parseInt(parts[5]));
                    items.add(book);
                }
            }
        } catch (FileNotFoundException e) {
            // Chưa có file
        } catch (IOException e) {
            logger.log("Lỗi đọc books.txt: " + e.getMessage());
        }

        // Load CDs
        try (BufferedReader reader = new BufferedReader(new FileReader("data/cds.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                CD cd = CD.fromFileFormat(line);
                if (cd != null) items.add(cd);
            }
        } catch (FileNotFoundException e) {
            // Chưa có file
        } catch (IOException e) {
            logger.log("Lỗi đọc cds.txt: " + e.getMessage());
        }

        // Load Magazines
        try (BufferedReader reader = new BufferedReader(new FileReader("data/magazines.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                Magazine mag = Magazine.fromFileFormat(line);
                if (mag != null) items.add(mag);
            }
        } catch (FileNotFoundException e) {
            // Chưa có file
        } catch (IOException e) {
            logger.log("Lỗi đọc magazines.txt: " + e.getMessage());
        }

        // Load Readers
        try (BufferedReader reader = new BufferedReader(new FileReader("data/readers.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                String[] parts = line.split(";");
                if (parts.length == 4) {
                    Reader r = new Reader(parts[0], parts[1], parts[2], parts[3]);
                    readers.add(r);
                }
            }
        } catch (FileNotFoundException e) {
            // Chưa có file
        } catch (IOException e) {
            logger.log("Lỗi đọc readers.txt: " + e.getMessage());
        }

        logger.log("Đọc dữ liệu từ file thành công");
    }

    // ===== Getters =====
    
    public List<LibraryItem> getItems() { return items; }
    public List<Reader> getReaders() { return readers; }
    public Map<String, BorrowLibraryItem> getBorrowedItems() { return borrowedItems; }
}
