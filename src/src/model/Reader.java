package model;

/**
 * Class Reader đại diện cho độc giả
 * @author Nguyễn Đức Nguyên - 2212429
 */
public class Reader {
    private String readerId;
    private String name;
    private String address;
    private String phone;
    
    public Reader() {}
    
    public Reader(String readerId, String name, String address, String phone) {
        this.readerId = readerId;
        this.name = name;
        this.address = address;
        this.phone = phone;
    }
    
    // Getters and Setters
    public String getReaderId() { return readerId; }
    public void setReaderId(String readerId) { this.readerId = readerId; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    
    public void displayInfo() {
        System.out.println("\n=== ĐỘC GIẢ ===");
        System.out.println("Mã độc giả: " + readerId);
        System.out.println("Họ tên: " + name);
        System.out.println("Địa chỉ: " + address);
        System.out.println("Số điện thoại: " + phone);
    }
}
