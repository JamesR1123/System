package Main;

import Config.Conf;
import Services.AddUser;
import Services.CondoUnits;
import Services.Booking;
import java.util.Scanner;

public class Main {
    
    public static Scanner inp = new Scanner(System.in); // 👈 only one global scanner
    
    public static void main(String[] args) {
        Conf db = new Conf();
        db.connectDB();

        AddUser user = new AddUser(inp);
       
      

        int choice;
        
            System.out.println("\n===== Condo Rental System =====");
            System.out.println("1. Add User");
            System.out.println("2. Add Condo Unit");
            System.out.println("3. Add Booking");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = inp.nextInt();
            inp.nextLine();

            switch(choice) {
                case 1:
                    user.addUser();
                    break;
                case 2:
                 
                    break;
                case 3:
                   
                    break;
                case 4:
                    System.out.println("👋 Exiting program...");
                    break;
                default:
                    System.out.println("❌ Invalid choice. Try again.");
            }
    }
}