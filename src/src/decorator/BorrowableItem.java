package decorator;

import model.Reader;
import java.time.LocalDate;

public interface BorrowableItem {
    /**
     * Hiển thị thông tin tài nguyên
     */
    void displayInfo();
    
    /**
     * Cho mượn tài nguyên
     * @param reader Độc giả mượn
     * @param borrowDate Ngày mượn
     * @return true nếu mượn thành công
     */
    boolean borrow(Reader reader, LocalDate borrowDate);
    
    /**
     * Trả tài nguyên
     * @param returnDate Ngày trả
     * @return true nếu trả thành công
     */
    boolean returnItem(LocalDate returnDate);
    
    /**
     * Lấy thông tin người mượn
     * @return Thông tin người mượn
     */
    String getBorrowerInfo();
}
