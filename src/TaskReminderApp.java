import java.sql.*;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Scanner;

public class TaskReminderApp {
    private static Scanner scanner = new Scanner(System.in);
    private static SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
    
    public static void main(String[] args) {
        System.out.println("=== WELCOME TO TASK REMINDER APP ===");
        System.out.println("Built with Java + JDBC + MySQL");
        
        while (true) {
            showMenu();
            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline
            
            switch (choice) {
                case 1:
                    addTask();
                    break;
                case 2:
                    viewAllTasks();
                    break;
                case 3:
                    updateTask();
                    break;
                case 4:
                    deleteTask();
                    break;
                case 5:
                    checkReminders();
                    break;
                case 6:
                    System.out.println("Thank you for using Task Reminder App!");
                    return;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        }
    }
    
    private static void showMenu() {
        System.out.println("\n========== MENU ==========");
        System.out.println("1. Add New Task");
        System.out.println("2. View All Tasks");
        System.out.println("3. Update Task Status");
        System.out.println("4. Delete Task");
        System.out.println("5. Check Today's Reminders");
        System.out.println("6. Exit");
        System.out.print("Enter your choice (1-6): ");
    }
    
    // Feature 1: Add Task
    private static void addTask() {
        System.out.println("\n--- ADD NEW TASK ---");
        try {
            System.out.print("Enter task title: ");
            String title = scanner.nextLine();
            
            System.out.print("Enter task description: ");
            String description = scanner.nextLine();
            
            System.out.print("Enter deadline (yyyy-mm-dd): ");
            String deadlineStr = scanner.nextLine();
            java.sql.Date deadline = new java.sql.Date(dateFormat.parse(deadlineStr).getTime());
            
            // JDBC Code - INSERT operation
            Connection conn = DatabaseConnection.getConnection();
            String sql = "INSERT INTO tasks (title, description, deadline) VALUES (?, ?, ?)";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            
            pstmt.setString(1, title);
            pstmt.setString(2, description);
            pstmt.setDate(3, deadline);
            
            int result = pstmt.executeUpdate();
            if (result > 0) {
                System.out.println("✅ Task added successfully!");
            }
            
            pstmt.close();
            conn.close();
            
        } catch (SQLException | ParseException e) {
            System.out.println("❌ Error adding task: " + e.getMessage());
        }
    }
    
    // Feature 2: View All Tasks
    private static void viewAllTasks() {
        System.out.println("\n--- ALL TASKS ---");
        try {
            // JDBC Code - SELECT operation
            Connection conn = DatabaseConnection.getConnection();
            String sql = "SELECT * FROM tasks ORDER BY deadline";
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);
            
            boolean hasTasks = false;
            while (rs.next()) {
                hasTasks = true;
                System.out.println("\nID: " + rs.getInt("id"));
                System.out.println("Title: " + rs.getString("title"));
                System.out.println("Description: " + rs.getString("description"));
                System.out.println("Deadline: " + rs.getDate("deadline"));
                System.out.println("Status: " + rs.getString("status"));
                System.out.println("------------------------");
            }
            
            if (!hasTasks) {
                System.out.println("📝 No tasks found! Add some tasks first.");
            }
            
            rs.close();
            stmt.close();
            conn.close();
            
        } catch (SQLException e) {
            System.out.println("❌ Error viewing tasks: " + e.getMessage());
        }
    }
    
    // Feature 3: Update Task
    private static void updateTask() {
        System.out.println("\n--- UPDATE TASK ---");
        try {
            System.out.print("Enter task ID to update: ");
            int id = scanner.nextInt();
            scanner.nextLine();
            
            System.out.print("Enter new status (PENDING/COMPLETED): ");
            String status = scanner.nextLine().toUpperCase();
            
            // JDBC Code - UPDATE operation
            Connection conn = DatabaseConnection.getConnection();
            String sql = "UPDATE tasks SET status = ? WHERE id = ?";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            
            pstmt.setString(1, status);
            pstmt.setInt(2, id);
            
            int result = pstmt.executeUpdate();
            if (result > 0) {
                System.out.println("✅ Task updated successfully!");
            } else {
                System.out.println("❌ Task not found!");
            }
            
            pstmt.close();
            conn.close();
            
        } catch (SQLException e) {
            System.out.println("❌ Error updating task: " + e.getMessage());
        }
    }
    
    // Feature 4: Delete Task
    private static void deleteTask() {
        System.out.println("\n--- DELETE TASK ---");
        try {
            System.out.print("Enter task ID to delete: ");
            int id = scanner.nextInt();
            
            // JDBC Code - DELETE operation
            Connection conn = DatabaseConnection.getConnection();
            String sql = "DELETE FROM tasks WHERE id = ?";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            
            pstmt.setInt(1, id);
            
            int result = pstmt.executeUpdate();
            if (result > 0) {
                System.out.println("✅ Task deleted successfully!");
            } else {
                System.out.println("❌ Task not found!");
            }
            
            pstmt.close();
            conn.close();
            
        } catch (SQLException e) {
            System.out.println("❌ Error deleting task: " + e.getMessage());
        }
    }
    
    // Feature 5: Check Reminders (Timestamp-based)
    private static void checkReminders() {
        System.out.println("\n--- TODAY'S REMINDERS ---");
        try {
            // JDBC Code - SELECT with date filtering
            Connection conn = DatabaseConnection.getConnection();
            String sql = "SELECT * FROM tasks WHERE deadline = CURDATE() AND status = 'PENDING'";
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);
            
            boolean hasReminders = false;
            while (rs.next()) {
                hasReminders = true;
                System.out.println("🔔 REMINDER: " + rs.getString("title"));
                System.out.println("   Description: " + rs.getString("description"));
                System.out.println("   ⚠️ DUE TODAY!");
                System.out.println("------------------------");
            }
            
            if (!hasReminders) {
                System.out.println("🎉 No tasks due today! You're all caught up!");
            }
            
            rs.close();
            stmt.close();
            conn.close();
            
        } catch (SQLException e) {
            System.out.println("❌ Error checking reminders: " + e.getMessage());
        }
    }
}