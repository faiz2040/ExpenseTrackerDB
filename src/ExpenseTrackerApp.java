import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class ExpenseTrackerApp {

    // Database Credentials
    private static final String URL = "jdbc:mysql://localhost:3306/expense_tracker_db?allowPublicKeyRetrieval=true&useSSL=false";
    private static final String USER = "root";
    private static final String PASSWORD = "mypassword";
    // TODO: Replace "mypassword" with your actual MySQL password to run the app.
    // The password is not included here for security reasons.

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Connection conn = null;

        try {
            // 1. Connecting once at the start
            conn = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println(" Connected to Expense Tracker Database");

            // 2. The Main Menu Loop
            while (true) {
                System.out.println("\n=== EXPENSE TRACKER MENU ===");
                System.out.println("1. Add Expense");
                System.out.println("2. View Total Expense");
                System.out.println("3. View Highest Expense");
                System.out.println("4. View All Expenses");
                System.out.println("5. Exit");
                System.out.print("Enter your choice: ");

                int choice = scanner.nextInt();
                scanner.nextLine();

                switch (choice) {
                    case 1:
                        addExpense(conn, scanner);
                        break;
                    case 2:
                        showTotal(conn);
                        break;
                    case 3:
                        showHighest(conn);
                        break;
                    case 4:
                        viewAll(conn);
                        break;
                    case 5:
                        System.out.println("Goodbye, Saving data...");
                        return;
                    default:
                        System.out.println("Invalid choice. Please try again.");
                }
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        } finally {

            try {
                if (conn != null) conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }

    //  1. ADD EXPENSE
    private static void addExpense(Connection conn, Scanner scanner) {
        System.out.print("Enter description: ");
        String desc = scanner.nextLine();
        System.out.print("Enter amount: ");
        double amount = scanner.nextDouble();

        try {
            String sql = "INSERT INTO expenses (description, amount) VALUES (?, ?)";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, desc);
            pstmt.setDouble(2, amount);
            pstmt.executeUpdate();
            System.out.println(" Expense Added!");
        } catch (SQLException e) {
            System.out.println(" Failed to add: " + e.getMessage());
        }
    }

    //  2. TOTAL EXPENSE
    private static void showTotal(Connection conn) {
        try {
            String sql = "SELECT SUM(amount) FROM expenses";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                System.out.println(" Total Expense: $" + rs.getDouble(1));
            }
        } catch (SQLException e) {
            System.out.println(" Error: " + e.getMessage());
        }
    }

    //  3. HIGHEST EXPENSE
    private static void showHighest(Connection conn) {
        try {
            String sql = "SELECT MAX(amount) FROM expenses";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                System.out.println(" Highest Expense: $" + rs.getDouble(1));
            }
        } catch (SQLException e) {
            System.out.println(" Error: " + e.getMessage());
        }
    }

    //  4. VIEW ALL
    private static void viewAll(Connection conn) {
        try {
            String sql = "SELECT * FROM expenses ORDER BY id DESC";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            ResultSet rs = pstmt.executeQuery();

            System.out.println("\n--- History (Newest First) ---");
            boolean hasData = false;
            while (rs.next()) {
                hasData = true;
                System.out.printf("ID: %d | %s | $%.2f%n",
                        rs.getInt("id"),
                        rs.getString("description"),
                        rs.getDouble("amount"));
            }
            if (!hasData) System.out.println("No expenses found yet.");
        } catch (SQLException e) {
            System.out.println(" Error: " + e.getMessage());
        }
    }
}