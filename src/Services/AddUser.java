
package Services;

import Config.Conf;
import java.util.Scanner;

public class AddUser {
    
    Conf db = new Conf();   // ✅ create db here directly
    Scanner inp;
    
    public AddUser(Scanner scanner) {
        inp = scanner;  
        
    }
    
    public void addUser() {
        System.out.print("Enter Full Name: ");
        String nm = inp.nextLine();

        System.out.print("Enter Type (Owner or Renter): ");
        String tp = inp.nextLine();

        System.out.print("Enter Email: ");
        String em = inp.nextLine();

        System.out.print("Enter Phone Number: ");
        String pn = inp.nextLine();
        
        String sqlUser = "INSERT INTO Users (U_name, U_type, U_email, U_phonenumber) VALUES (?, ?, ?, ?)";
        db.addRecord(sqlUser, nm, tp, em, pn);

        System.out.println("✅ User record inserted successfully!");
    }
}