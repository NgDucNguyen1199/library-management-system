package strategy;

import model.LibraryItem;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class SortByYear implements SortStrategy {
    
    @Override
    public void sort(List<LibraryItem> items) {
        Collections.sort(items, new Comparator<LibraryItem>() {
            @Override
            public int compare(LibraryItem o1, LibraryItem o2) {
                return Integer.compare(o1.getYearPublished(), o2.getYearPublished());
            }
        });
    }
    
    @Override
    public String getStrategyName() {
        return "Sắp xếp theo năm xuất bản";
    }
}
