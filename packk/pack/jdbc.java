package packk.pack;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class jdbc {
    private static  final String url="jdbc:mysql://localhost:3306/bank";
   private static final String user = "root";
   private static final String pass = "root";
   public static String select="Database succesfully connected";
   public static Connection getConnection() throws SQLException{
    return DriverManager.getConnection(url, user, pass);

   }
    
}
