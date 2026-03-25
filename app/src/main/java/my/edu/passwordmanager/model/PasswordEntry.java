package my.edu.passwordmanager.model;

public class PasswordEntry {
    private int id;
    private String siteName;
    private String username;
    private String password;
    private String notes;

    public PasswordEntry(int id, String siteName, String username, String password, String notes) {
        this.id = id;
        this.siteName = siteName;
        this.username = username;
        this.password = password;
        this.notes = notes;
    }

    public int getId() { return id; }
    public String getSiteName() { return siteName; }
    public String getUsername() { return username; }
    public String getPassword() { return password; }
    public String getNotes() { return notes; }

    public void setId(int id) { this.id = id; }
    public void setSiteName(String siteName) { this.siteName = siteName; }
    public void setUsername(String username) { this.username = username; }
    public void setPassword(String password) { this.password = password; }
    public void setNotes(String notes) { this.notes = notes; }
}