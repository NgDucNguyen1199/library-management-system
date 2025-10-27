package model;

/**
 * Class Magazine đại diện cho tạp chí
 * @author Nguyễn Đức Nguyên - 2212429
 */
public class Magazine extends LibraryItem {
    private int issueNumber;
    private String publisher;
    
    public Magazine() {
        super();
    }
    
    public Magazine(String id, String title, int yearPublished, 
                    int issueNumber, String publisher) {
        super(id, title, yearPublished);
        this.issueNumber = issueNumber;
        this.publisher = publisher;
    }
    
    public int getIssueNumber() { return issueNumber; }
    public void setIssueNumber(int issueNumber) { this.issueNumber = issueNumber; }
    
    public String getPublisher() { return publisher; }
    public void setPublisher(String publisher) { this.publisher = publisher; }
    
    @Override
    public void displayInfo() {
        System.out.println("\n=== TẠP CHÍ ===");
        System.out.println("ID: " + getId() + ", Tên: " + getTitle() + 
                          ", Năm: " + getYearPublished());
        System.out.println("Số phát hành: " + issueNumber);
        System.out.println("Nhà xuất bản: " + publisher);
        System.out.println("Trạng thái: " + (isAvailable() ? "Còn sẵn" : "Đã mượn"));
    }
    
    public String toFileFormat() {
        return String.format("%s;%s;%d;%d;%s",
                           getId(), getTitle(), getYearPublished(),
                           issueNumber, publisher);
    }
    
    public static Magazine fromFileFormat(String line) {
        try {
            String[] parts = line.split(";");
            if (parts.length >= 5) {
                return new Magazine(parts[0].trim(), parts[1].trim(),
                                  Integer.parseInt(parts[2].trim()),
                                  Integer.parseInt(parts[3].trim()),
                                  parts[4].trim());
            }
        } catch (NumberFormatException e) {
            System.err.println("Lỗi parse Magazine: " + e.getMessage());
        }
        return null;
    }
}
