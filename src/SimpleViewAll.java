import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;


public class SimpleViewAll {


    public static void main(String[] args){


        String url="jdbc:mysql://localhost:3306/expense_tracker_db?allowPublicKeyRetrieval=true&useSSL=false";
        String user="root";
        String password="mypassword";
        // TODO: Replace "mypassword" with your actual MySQL password to run the app.
        // The password is not included here for security reasons.


        try{

            Connection conn= DriverManager.getConnection(url,user,password);
            System.out.println("Conencted");

            Statement stmt= conn.createStatement();

            String sql="SELECT * FROM expenses";
            ResultSet rs= stmt.executeQuery(sql);


            while(rs.next()){

                int id = rs.getInt("id");
                String desc = rs.getString("description");
                double amount = rs.getDouble("amount");

                // Print it nicely
                System.out.println(id + ". " + desc + " - $" + amount);







            }

            conn.close();


        }
        catch(Exception e){

            System.out.println("Error"+e.getMessage());





        }



    }
}
