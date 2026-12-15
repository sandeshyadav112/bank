package packk.pack;
//import packk.pack.jdbcc;
import java.sql.Connection;
import java.util.Scanner;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;
public class newAcc {
    Scanner sc=new Scanner(System.in);
    public void newAccc(){
         try{
         
        
        System.out.println("\n\tEnter the account number\t");
        String acc=sc.nextLine();
        System.out.println("\n\tEnter the name\t");
        String name=sc.nextLine();
        System.out.println("\n\tEnter the balance\t");
        double bal=sc.nextDouble();
        System.out.println("\n\tEnter the mobile number\t");
           sc.nextLine();
        String mob=sc.nextLine();
       
            if(acc.isEmpty() || name.isEmpty()|| mob.isEmpty()){
                System.out.println("\n\tPlease fill all the fields\n");
                return;
            }
            Connection con= jdbc.getConnection();
            String query2="Select * from account where acc=?";
            PreparedStatement ps2=con.prepareStatement(query2);
            ps2.setString(1, acc);
            ResultSet rs=ps2.executeQuery();
            if(rs.next()){
                System.out.println("Account no: "+acc+" already exists");
                return;
            }
            
            String query="insert into account values(?,?,?,?)";
            
            PreparedStatement ps=con.prepareStatement(query);
            ps.setString(1, acc);
            ps.setString(2, name);
            ps.setDouble(3, bal);
            ps.setString(4, mob);
           int i= ps.executeUpdate();
           if(i>0){
            System.out.println("\n\tAccount created successfully\n");
           }
           else{
            System.out.println("\n\tAccount creation failed\n");
           }
           con.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
}
