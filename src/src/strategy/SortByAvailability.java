package strategy;

import model.LibraryItem;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class SortByAvailability implements SortStrategy {
    
    @Override
    public void sort(List<LibraryItem> items) {
        Collections.sort(items, new Comparator<LibraryItem>() {
            @Override
            public int compare(LibraryItem o1, LibraryItem o2) {
                // Sách còn sẵn xếp trước (true > false)
                return Boolean.compare(o2.isAvailable(), o1.isAvailable());
            }
        });
    }
    
    @Override
    public String getStrategyName() {
        return "Sắp xếp theo trạng thái";
    }
}
