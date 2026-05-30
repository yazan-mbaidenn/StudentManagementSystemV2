import java.sql.Connection;
import java.sql.DriverManager;

public class DatabaseConnection {
    public static void main(String[] args){
        String url = "jdbc:mysql://localhost:3306/student_db";
        String user = "root";
        String password = "1234";

        try{
            Connection conn =
                    DriverManager.getConnection(url,user,password);
            System.out.println("Connection to MySQL successfully");
            conn.close();

        }
        catch (Exception e){
            e.printStackTrace();
        }
    }
}
