package packk.pack;
import java.util.*;
import java.sql.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
public class transfer {
    public void transferr(){
        try{
        Scanner sc=new Scanner(System.in);
        System.out.println("\n\tEnter Your account no\t");
        String acc=sc.nextLine();
        String query="select name,bal from account where acc=?";
        Connection con=jdbc.getConnection();
        PreparedStatement ps=con.prepareStatement(query);
        ps.setString(1, acc);
        ResultSet rs=ps.executeQuery();
        if(rs.next()){
            System.out.println("\n\tEnter account no for transfer\t");
            String newacc=sc.nextLine();
            System.out.println("\n\tEnter Amount to transfer\t");
            double amount=sc.nextDouble();
            double balance=rs.getDouble("bal");
            if(balance>=amount){
                balance-=amount;
                String query1="update account set bal=? where acc=?";
                PreparedStatement ps1=con.prepareStatement(query1);
                ps1.setDouble(1, balance);
                ps1.setString(2, acc);
                int j=ps1.executeUpdate();
                if(j>0){
                System.out.println("\n\tTranserfer Successfully Commpleted\t");
                         }
            else{
                System.out.println("\n\tTransfer Failed");
                }
        

                        String query3="select bal from account where acc=?";
                        PreparedStatement ps3=con.prepareStatement(query3);
                    
                        ps3.setString(1, newacc);
                        ResultSet rs1=ps3.executeQuery();
                        if(rs1.next()){
                        double newbal=rs1.getDouble("bal");
                        double fbal=newbal+amount;
                        String query2="update account set bal=? where acc=?";
                        PreparedStatement ps2=con.prepareStatement(query2);
                        ps2.setDouble(1, fbal);
                        ps2.setString(2, newacc);
                         ps2.executeUpdate();
                        }  
                         else{
                 System.out.println("Account: "+newacc+" Not Exist");
            }          
            }
             else{
                 System.out.println("Account:  "+acc+" have not sufficient balance");
            }
           
        }
         else{
                 System.out.println("Account:"+acc+" Not Exist");
            }

           
        }
        catch(Exception e){
            System.out.println(e);
        }


    }
}
