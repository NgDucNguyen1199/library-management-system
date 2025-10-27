package singleton;

import java.io.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Logger {
    // Instance duy nhất (eager initialization)
    private static final Logger instance = new Logger();
    
    private static final String LOG_FILE = "data/library_log.txt";
    private DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    
    // Constructor private để ngăn tạo instance từ bên ngoài
    private Logger() {
        // Khởi tạo file log nếu chưa tồn tại
        File file = new File(LOG_FILE);
        try {
            file.getParentFile().mkdirs();
            if (!file.exists()) {
                file.createNewFile();
            }
        } catch (IOException e) {
            System.err.println("Lỗi tạo file log: " + e.getMessage());
        }
    }
    
    // Phương thức getInstance() trả về instance duy nhất
    public static Logger getInstance() {
        return instance;
    }
    
    // Ghi log ra console và file
    public void log(String message) {
        String timestamp = LocalDateTime.now().format(formatter);
        String logMessage = "[" + timestamp + "] " + message;
        
        // Ghi ra console
        System.out.println("LOG: " + logMessage);
        
        // Ghi vào file
        try (FileWriter fw = new FileWriter(LOG_FILE, true);
             BufferedWriter bw = new BufferedWriter(fw);
             PrintWriter out = new PrintWriter(bw)) {
            out.println(logMessage);
        } catch (IOException e) {
            System.err.println("Lỗi ghi log: " + e.getMessage());
        }
    }
}
