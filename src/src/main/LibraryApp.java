package main;

import manager.LibraryManager;
import model.*;
import singleton.Logger;
import strategy.*;
import java.util.Scanner;
import java.time.LocalDate;
import java.util.List;

/**
 * Main class - Entry point của ứng dụng
 * @author Nguyễn Đức Nguyên - 2212429
 */
public class LibraryApp {
    private static LibraryManager manager = new LibraryManager();
    private static Scanner scanner = new Scanner(System.in);
    
    public static void main(String[] args) {
        Logger.getInstance().log("Khởi động ứng dụng Quản lý Thư viện");
        
        // Load dữ liệu từ file
        manager.loadFromFile();
        
        boolean running = true;
        while (running) {
            displayMenu();
            try {
                int choice = Integer.parseInt(scanner.nextLine().trim());
                
                switch (choice) {
                    case 1: addBook(); break;
                    case 2: addCD(); break;
                    case 3: addMagazine(); break;
                    case 4: addReader(); break;
                    case 5: manager.displayAllItems(); break;
                    case 6: searchItem(); break;
                    case 7: borrowItem(); break;
                    case 8: returnItem(); break;
                    case 9: sortItems(); break;
                    case 10: manager.saveToFile(); break;
                    case 0:
                        System.out.println("\nĐang lưu dữ liệu...");
                        manager.saveToFile();
                        System.out.println("Tạm biệt!");
                        Logger.getInstance().log("Đóng ứng dụng");
                        running = false;
                        break;
                    default:
                        System.out.println("Lựa chọn không hợp lệ!");
                }
            } catch (NumberFormatException e) {
                System.out.println("Vui lòng nhập số!");
            }
        }
        scanner.close();
    }
    
    private static void displayMenu() {
        System.out.println("\n========== HỆ THỐNG QUẢN LÝ THƯ VIỆN ==========");
        System.out.println("1. Thêm sách");
        System.out.println("2. Thêm CD");
        System.out.println("3. Thêm tạp chí");
        System.out.println("4. Thêm độc giả");
        System.out.println("5. Hiển thị tất cả tài nguyên");
        System.out.println("6. Tìm kiếm tài nguyên");
        System.out.println("7. Cho mượn tài nguyên");
        System.out.println("8. Trả tài nguyên");
        System.out.println("9. Sắp xếp tài nguyên");
        System.out.println("10. Lưu dữ liệu");
        System.out.println("0. Thoát");
        System.out.println("===============================================");
        System.out.print("Lựa chọn: ");
    }
    
    private static void addBook() {
        System.out.println("\n=== THÊM SÁCH MỚI ===");
        try {
            System.out.print("Nhập mã sách: ");
            String id = scanner.nextLine().trim();
            
            if (manager.findItemById(id) != null) {
                System.out.println("Lỗi: Mã sách đã tồn tại!");
                return;
            }
            
            System.out.print("Nhập tên sách: ");
            String title = scanner.nextLine().trim();
            
            System.out.print("Nhập năm xuất bản: ");
            int year = Integer.parseInt(scanner.nextLine().trim());
            
            System.out.print("Nhập tác giả: ");
            String author = scanner.nextLine().trim();
            
            System.out.print("Nhập thể loại: ");
            String genre = scanner.nextLine().trim();
            
            System.out.print("Nhập số trang: ");
            int pages = Integer.parseInt(scanner.nextLine().trim());
            
            Book book = new Book(id, title, year, author, genre, pages);
            manager.addItem(book);
            
        } catch (NumberFormatException e) {
            System.out.println("Lỗi: Dữ liệu số không hợp lệ!");
        }
    }
    
    private static void addCD() {
        System.out.println("\n=== THÊM CD MỚI ===");
        try {
            System.out.print("Nhập mã CD: ");
            String id = scanner.nextLine().trim();
            
            if (manager.findItemById(id) != null) {
                System.out.println("Lỗi: Mã CD đã tồn tại!");
                return;
            }
            
            System.out.print("Nhập tên CD: ");
            String title = scanner.nextLine().trim();
            
            System.out.print("Nhập năm xuất bản: ");
            int year = Integer.parseInt(scanner.nextLine().trim());
            
            System.out.print("Nhập tên ca sĩ: ");
            String artist = scanner.nextLine().trim();
            
            System.out.print("Nhập số bài hát: ");
            int tracks = Integer.parseInt(scanner.nextLine().trim());
            
            CD cd = new CD(id, title, year, artist, tracks);
            manager.addCD(cd);
            
        } catch (NumberFormatException e) {
            System.out.println("Lỗi: Dữ liệu số không hợp lệ!");
        }
    }
    
    private static void addMagazine() {
        System.out.println("\n=== THÊM TẠP CHÍ MỚI ===");
        try {
            System.out.print("Nhập mã tạp chí: ");
            String id = scanner.nextLine().trim();
            
            if (manager.findItemById(id) != null) {
                System.out.println("Lỗi: Mã tạp chí đã tồn tại!");
                return;
            }
            
            System.out.print("Nhập tên tạp chí: ");
            String title = scanner.nextLine().trim();
            
            System.out.print("Nhập năm xuất bản: ");
            int year = Integer.parseInt(scanner.nextLine().trim());
            
            System.out.print("Nhập số phát hành: ");
            int issue = Integer.parseInt(scanner.nextLine().trim());
            
            System.out.print("Nhập nhà xuất bản: ");
            String publisher = scanner.nextLine().trim();
            
            Magazine magazine = new Magazine(id, title, year, issue, publisher);
            manager.addMagazine(magazine);
            
        } catch (NumberFormatException e) {
            System.out.println("Lỗi: Dữ liệu số không hợp lệ!");
        }
    }
    
    private static void addReader() {
        System.out.println("\n=== THÊM ĐỘC GIẢ MỚI ===");
        System.out.print("Nhập mã độc giả: ");
        String id = scanner.nextLine().trim();
        
        if (manager.findReaderById(id) != null) {
            System.out.println("Lỗi: Mã độc giả đã tồn tại!");
            return;
        }
        
        System.out.print("Nhập tên: ");
        String name = scanner.nextLine().trim();
        
        System.out.print("Nhập địa chỉ: ");
        String address = scanner.nextLine().trim();
        
        System.out.print("Nhập số điện thoại: ");
        String phone = scanner.nextLine().trim();
        
        Reader reader = new Reader(id, name, address, phone);
        manager.addReader(reader);
    }
    
    private static void searchItem() {
        System.out.println("\n=== TÌM KIẾM TÀI NGUYÊN ===");
        System.out.println("1. Tìm theo mã");
        System.out.println("2. Tìm theo tên");
        System.out.print("Lựa chọn: ");
        
        try {
            int choice = Integer.parseInt(scanner.nextLine().trim());
            
            if (choice == 1) {
                System.out.print("Nhập mã cần tìm: ");
                String id = scanner.nextLine().trim();
                LibraryItem item = manager.findItemById(id);
                if (item != null) {
                    System.out.println("\nKết quả:");
                    item.displayInfo();
                } else {
                    System.out.println("Không tìm thấy!");
                }
            } else if (choice == 2) {
                System.out.print("Nhập tên cần tìm: ");
                String title = scanner.nextLine().trim();
                List<LibraryItem> results = manager.findItemsByTitle(title);
                if (!results.isEmpty()) {
                    System.out.println("\nTìm thấy " + results.size() + " kết quả:");
                    for (LibraryItem item : results) {
                        item.displayInfo();
                        System.out.println("---");
                    }
                } else {
                    System.out.println("Không tìm thấy!");
                }
            }
        } catch (NumberFormatException e) {
            System.out.println("Lỗi: Nhập số không hợp lệ!");
        }
    }
    
    private static void borrowItem() {
        System.out.println("\n=== CHO MƯỢN TÀI NGUYÊN ===");
        System.out.print("Nhập mã tài nguyên: ");
        String itemId = scanner.nextLine().trim();
        
        System.out.print("Nhập mã độc giả: ");
        String readerId = scanner.nextLine().trim();
        
        manager.borrowItem(itemId, readerId, LocalDate.now());
    }
    
    private static void returnItem() {
        System.out.println("\n=== TRẢ TÀI NGUYÊN ===");
        System.out.print("Nhập mã tài nguyên: ");
        String itemId = scanner.nextLine().trim();
        
        manager.returnItem(itemId, LocalDate.now());
    }
    
    private static void sortItems() {
        System.out.println("\n=== CHỌN CHIẾN LƯỢC SẮP XẾP ===");
        System.out.println("1. Sắp xếp theo tên");
        System.out.println("2. Sắp xếp theo năm xuất bản");
        System.out.println("3. Sắp xếp theo trạng thái");
        System.out.print("Lựa chọn: ");
        
        try {
            int choice = Integer.parseInt(scanner.nextLine().trim());
            
            switch (choice) {
                case 1:
                    manager.setSortStrategy(new SortByTitle());
                    manager.sortItems();
                    manager.displayAllItems();
                    break;
                case 2:
                    manager.setSortStrategy(new SortByYear());
                    manager.sortItems();
                    manager.displayAllItems();
                    break;
                case 3:
                    manager.setSortStrategy(new SortByAvailability());
                    manager.sortItems();
                    manager.displayAllItems();
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        } catch (NumberFormatException e) {
            System.out.println("Lỗi: Nhập số không hợp lệ!");
        }
    }
}
