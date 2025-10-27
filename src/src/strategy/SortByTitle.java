package strategy;

import model.LibraryItem;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class SortByTitle implements SortStrategy {
    
    @Override
    public void sort(List<LibraryItem> items) {
        Collections.sort(items, new Comparator<LibraryItem>() {
            @Override
            public int compare(LibraryItem o1, LibraryItem o2) {
                return o1.getTitle().compareTo(o2.getTitle());
            }
        });
    }
    
    @Override
    public String getStrategyName() {
        return "Sắp xếp theo tên";
    }
}
