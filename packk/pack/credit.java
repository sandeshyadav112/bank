package packk.pack;
import java.sql.Connection;
import java.util.Scanner;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
public class credit {
    public void creditt(){
         try{
            Connection con= jdbc.getConnection();
            Scanner sc=new Scanner(System.in);
            System.out.println("\n\tEnter the account number\t");
            String acc=sc.nextLine();
            System.out.println("\n\tEnter the amount to Credit\t");
            double amount=sc.nextDouble();
            String query="select bal from account where acc=?";
            PreparedStatement ps=con.prepareStatement(query);
            ps.setString(1, acc);
            ResultSet rs=ps.executeQuery();
            double balance;
            if(rs.next()){
                balance=rs.getDouble("bal");
                    balance+=amount;
                    String query2="update account set bal=? where acc=?";
                    PreparedStatement ps1=con.prepareStatement(query2);
                    ps1.setDouble(1, balance);
                    ps1.setString(2, acc);
                    int i=ps1.executeUpdate();
                    if(i>0){
                        System.out.println("Transaction Succssefull");
                         System.out.println("Your current balance: "+balance);
                         return;
                    }
                }
                
                     System.out.println("Account No: "+acc+" Not exist");
                    con.close();
                     
            }
           

        
        catch(Exception e){
            System.out.println(e);
        }
    }
    
}
