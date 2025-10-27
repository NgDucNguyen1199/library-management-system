package strategy;

import model.LibraryItem;
import java.util.List;

public interface SortStrategy {
    /**
     * Sắp xếp danh sách tài nguyên thư viện
     * @param items Danh sách cần sắp xếp
     */
    void sort(List<LibraryItem> items);
    
    /**
     * Lấy tên của chiến lược sắp xếp
     * @return Tên chiến lược
     */
    String getStrategyName();
}
