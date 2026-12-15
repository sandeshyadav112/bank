import java.util.Scanner;

import packk.pack.checkbal;
import packk.pack.credit;
import packk.pack.newAcc;
import packk.pack.transfer;
import packk.pack.withdraw;

public class main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        while(true){
        System.out.println("\n\n\t\t=======- Sarit Privet Bank -=======\n");
        System.out.println("1. Create Account\n2. Check Balance\n3. Withdraw Money\n4. Credit Money\n5. Transfer Money");
        int ch=sc.nextInt();
        switch (ch) {
            case 1:
                newAcc myacc=new newAcc();
                myacc.newAccc();
                break;
            case 2:
                checkbal chh=new checkbal();
                chh.check();
                break;
            case 3:
                withdraw with=new withdraw();
                with.withd();
                break;
            case 4:
                credit c=new credit();
                c.creditt();
                break;
            case 5:
                transfer tf=new transfer();
                tf.transferr();
        
            default:
                break;
        }
    }
    }
    
}
