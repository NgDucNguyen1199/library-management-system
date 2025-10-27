package model;

/**
 * Class Book đại diện cho sách
 * @author Nguyễn Đức Nguyên - 2212429
 */
public class Book extends LibraryItem {
    private String author;
    private String genre;
    private int pages;
    
    public Book() {
        super();
    }
    
    public Book(String id, String title, int yearPublished, 
                String author, String genre, int pages) {
        super(id, title, yearPublished);
        this.author = author;
        this.genre = genre;
        this.pages = pages;
    }
    
    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }
    
    public String getGenre() { return genre; }
    public void setGenre(String genre) { this.genre = genre; }
    
    public int getPages() { return pages; }
    public void setPages(int pages) { this.pages = pages; }
    
    @Override
    public void displayInfo() {
        System.out.println("\n=== SÁCH ===");
        System.out.println("ID: " + getId() + ", Tên: " + getTitle() + 
                          ", Năm: " + getYearPublished());
        System.out.println("Tác giả: " + author);
        System.out.println("Thể loại: " + genre);
        System.out.println("Số trang: " + pages);
        System.out.println("Trạng thái: " + (isAvailable() ? "Còn sẵn" : "Đã mượn"));
    }
}
