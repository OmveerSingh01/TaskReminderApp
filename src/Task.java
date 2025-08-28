import java.sql.Date;

public class Task {
    private int id;
    private String title;
    private String description;
    private Date deadline;
    private String status;
    
    // Constructor for new tasks
    public Task(String title, String description, Date deadline) {
        this.title = title;
        this.description = description;
        this.deadline = deadline;
        this.status = "PENDING";
    }
    
    // Constructor for existing tasks from database
    public Task(int id, String title, String description, Date deadline, String status) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.deadline = deadline;
        this.status = status;
    }
    
    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    
    public Date getDeadline() { return deadline; }
    public void setDeadline(Date deadline) { this.deadline = deadline; }
    
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    
    @Override
    public String toString() {
        return "ID: " + id + " | Title: " + title + " | Deadline: " + deadline + " | Status: " + status;
    }
}