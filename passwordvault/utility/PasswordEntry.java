package passwordvault.utility;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;


public class PasswordEntry implements Serializable {
	private static final long serialVersionUID = 1L;

    private String service;
    private String username;
    private String encryptedPassword;
    private LocalDateTime created;
    private LocalDateTime modified;

    public PasswordEntry(String service, String username, String encryptedPassword) {
        this.service = service;
        this.username = username;
        this.encryptedPassword = encryptedPassword;
        this.created = LocalDateTime.now();
        this.modified = LocalDateTime.now();
    }

    public String getService() {
        return service;
    }

    public String getUsername() {
        return username;
    }

    public String getEncryptedPassword() {
        return encryptedPassword;
    }

    public LocalDateTime getCreated() {
        return created;
    }

    public LocalDateTime getModified() {
        return modified;
    }

    public void setEncryptedPassword(String encryptedPassword) {
        this.encryptedPassword = encryptedPassword;
        this.modified = LocalDateTime.now();
    }

    @Override
    public String toString() {
        DateTimeFormatter f = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        return String.format(
                "Service: %s | User: %s | Created: %s",
                service, username, created.format(f)
        );
    }

}
