package packk.pack;
import java.sql.*;
import java.util.*;
import java.sql.ResultSet;
public class checkbal{
    public void check(){
        Scanner sc=new Scanner(System.in);
        try{

            String query="select bal, name from account where acc=?";
            System.out.println("\n\tEnter Your Account No: \t");
            String acc=sc.nextLine();
            Connection con = jdbc.getConnection();
            PreparedStatement ps=con.prepareStatement(query);
            ps.setString(1, acc);
            ResultSet rs=ps.executeQuery();
            if(rs.next()){
                double balance=rs.getDouble("bal");
                String name=rs.getString("name");
                System.out.println("Dear "+name+" your balance is: "+balance);
            }
            else{
                System.out.println("Account No: "+acc+" Not Exist");
            }

con.close();

        }
        catch(Exception e){
            System.out.println(e);
        }
    }
}