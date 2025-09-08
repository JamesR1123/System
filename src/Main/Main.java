package Main;

import Config.Conf;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        
        Conf db = new Conf();
        db.connectDB();
        Scanner sc = new Scanner(System.in);

        System.out.println("\n===== Condo Rental System =====");
        System.out.println("1. Add User");
        System.out.println("2. Add Condo Unit");
        System.out.println("3. Add Booking");
        System.out.println("4. Exit");
        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();
        sc.nextLine();
        
        switch(choice) {
            case 1: 
                String nm, tp, em, pn;

                System.out.print("Enter Full Name: ");
                nm = sc.nextLine();

                System.out.print("Enter Type (Owner or Renter): ");
                tp = sc.nextLine();

                System.out.print("Enter Email: ");
                em = sc.nextLine();

                System.out.print("Enter Phone Number: ");
                pn = sc.nextLine();

                String sqlUser = "INSERT INTO Users (U_name, U_type, U_email, U_phonenumber) VALUES (?, ?, ?, ?)";
                db.addRecord(sqlUser, nm, tp, em, pn);

                System.out.println("✅ User record inserted successfully!");
                break;

            default:
                System.out.println("❌ Invalid choice. Try again.");
        }
        
    }
}