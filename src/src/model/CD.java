package model;

/**
 * Class CD đại diện cho đĩa CD
 * @author Nguyễn Đức Nguyên - 2212429
 */
public class CD extends LibraryItem {
    private String artist;
    private int numberOfTracks;
    
    public CD() {
        super();
    }
    
    public CD(String id, String title, int yearPublished, 
              String artist, int numberOfTracks) {
        super(id, title, yearPublished);
        this.artist = artist;
        this.numberOfTracks = numberOfTracks;
    }
    
    public String getArtist() { return artist; }
    public void setArtist(String artist) { this.artist = artist; }
    
    public int getNumberOfTracks() { return numberOfTracks; }
    public void setNumberOfTracks(int numberOfTracks) { 
        this.numberOfTracks = numberOfTracks; 
    }
    
    @Override
    public void displayInfo() {
        System.out.println("\n=== ĐĨA CD ===");
        System.out.println("ID: " + getId() + ", Tên: " + getTitle() + 
                          ", Năm: " + getYearPublished());
        System.out.println("Ca sĩ: " + artist);
        System.out.println("Số bài hát: " + numberOfTracks);
        System.out.println("Trạng thái: " + (isAvailable() ? "Còn sẵn" : "Đã mượn"));
    }
    
    public String toFileFormat() {
        return String.format("%s;%s;%d;%s;%d",
                           getId(), getTitle(), getYearPublished(),
                           artist, numberOfTracks);
    }
    
    public static CD fromFileFormat(String line) {
        try {
            String[] parts = line.split(";");
            if (parts.length >= 5) {
                return new CD(parts[0].trim(), parts[1].trim(),
                            Integer.parseInt(parts[2].trim()),
                            parts[3].trim(), Integer.parseInt(parts[4].trim()));
            }
        } catch (NumberFormatException e) {
            System.err.println("Lỗi parse CD: " + e.getMessage());
        }
        return null;
    }
}
