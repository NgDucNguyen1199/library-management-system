package decorator;

import model.LibraryItem;
import model.Reader;
import java.time.LocalDate;

public class BorrowLibraryItem implements BorrowableItem {
    private LibraryItem item;  // Component được bao bọc
    private Reader currentBorrower;
    private LocalDate borrowDate;
    private LocalDate returnDate;
    
    // Constructor nhận đối tượng cần "trang trí"
    public BorrowLibraryItem(LibraryItem item) {
        this.item = item;
        this.currentBorrower = null;
    }
    
    @Override
    public void displayInfo() {
        item.displayInfo();  // Gọi phương thức gốc
        
        // Thêm thông tin mượn trả
        if (currentBorrower != null) {
            System.out.println("--- Thông tin mượn ---");
            System.out.println("Người mượn: " + currentBorrower.getName());
            System.out.println("Ngày mượn: " + borrowDate);
            if (returnDate != null) {
                System.out.println("Ngày trả: " + returnDate);
            }
        }
    }
    
    @Override
    public boolean borrow(Reader reader, LocalDate date) {
        if (!item.isAvailable()) {
            System.out.println("Tài nguyên đã được mượn!");
            return false;
        }
        
        this.currentBorrower = reader;
        this.borrowDate = date;
        item.setAvailable(false);
        System.out.println("Cho mượn thành công: " + item.getTitle());
        return true;
    }
    
    @Override
    public boolean returnItem(LocalDate date) {
        if (currentBorrower == null) {
            System.out.println("Tài nguyên chưa được mượn!");
            return false;
        }
        
        this.returnDate = date;
        item.setAvailable(true);
        System.out.println("Trả sách thành công: " + item.getTitle());
        
        // Reset thông tin
        this.currentBorrower = null;
        this.borrowDate = null;
        this.returnDate = null;
        return true;
    }
    
    @Override
    public String getBorrowerInfo() {
        if (currentBorrower != null) {
            return currentBorrower.toString() + " (Mượn từ: " + borrowDate + ")";
        }
        return "Chưa có người mượn";
    }
    
    public LibraryItem getItem() {
        return item;
    }
}
