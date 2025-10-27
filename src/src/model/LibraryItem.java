package model;

/**
 * Abstract class đại diện cho tài nguyên thư viện
 * @author Nguyễn Đức Nguyên - 2212429
 */
public abstract class LibraryItem {
    private String id;
    private String title;
    private int yearPublished;
    private boolean available;
    
    public LibraryItem() {
        this.available = true;
    }
    
    public LibraryItem(String id, String title, int yearPublished) {
        this.id = id;
        this.title = title;
        this.yearPublished = yearPublished;
        this.available = true;
    }
    
    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    
    public int getYearPublished() { return yearPublished; }
    public void setYearPublished(int yearPublished) { this.yearPublished = yearPublished; }
    
    public boolean isAvailable() { return available; }
    public void setAvailable(boolean available) { this.available = available; }
    
    // Abstract method
    public abstract void displayInfo();
}
