package audit;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class AuditService {
    private static final String FISIER_AUDIT = "audit.csv";
    private static AuditService instance;
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ISO_LOCAL_DATE_TIME;

    private AuditService() {}

    public static synchronized AuditService getInstance() {
        if (instance == null) {
            instance = new AuditService();
        }
        return instance;
    }

    public void logAction(String numeActiune) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(FISIER_AUDIT, true))) {
            String timestamp = LocalDateTime.now().format(FORMATTER);
            pw.println(numeActiune + "," + timestamp);
        } catch (IOException e) {
            System.err.println("Eroare la scrierea in fisierul de audit: " + e.getMessage());
        }
    }
}
