import java.util.Scanner;
public class Main {
    public static void main(String [] args) {
        Scanner scanner = new Scanner(System.in);
        
        while (true) {
            System.out.println("Welcome, eneter a number between 1-6 to get a fact or 0 to exit!");
        int choice = scanner.nextInt();
        switch (choice) {
            case 1:
                Facts.factOne();
                break;
            case 2:
                Facts.factTwo();
                break;
            case 3:
                Facts.factThree();
                break;
            case 4:
                Facts.factFour();
                break;
            case 5:
                Facts.factFive();
                break;
            case 6:
                Facts.factSix();
                break;
            case 0:
                System.out.println("Goodbye!");
                scanner.close();
                return;
            default:
                System.out.println("Invalid choice. Please enter a number between 1 and 6.");
        }  
      }
    }
}
