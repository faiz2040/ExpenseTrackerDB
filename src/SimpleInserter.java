import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;


public class SimpleInserter{

    public static void main(String[] args){

        Scanner scan= new Scanner(System.in);

        // taking the user input now

        System.out.println("Enter the description: ");
        String desc= scan.nextLine();

        System.out.println("Enter the amount: ");
        double amt= scan.nextDouble();

        // database credentials

        String url="jdbc:mysql://localhost:3306/expense_tracker_db?allowPublicKeyRetrieval=true&useSSL=false";
        String user="root";
        String password="mypassword";
        // TODO: Replace "mypassword" with your actual MySQL password to run the app.
        // The password is not included here for security reasons.


        try {
            //  Connecting to the database
            Connection conn = DriverManager.getConnection(url, user, password);
            System.out.println(" Connected to Database");

            //  Preparing the SQL
            String sql = "INSERT INTO expenses (description, amount) VALUES (?,? )";
            PreparedStatement pstmt = conn.prepareStatement(sql);

            //  Filling in the question marks
            pstmt.setString(1, desc);
            pstmt.setDouble(2, amt);

            // 6. Executing
            int rows = pstmt.executeUpdate();

            if (rows > 0) {
                System.out.println("Success! Expense saved.");
            }

            conn.close();

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}


















