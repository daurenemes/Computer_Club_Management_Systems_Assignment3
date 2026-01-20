import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        do {
            Scanner scanner = new Scanner(System.in);
            System.out.print("Computer Club Panel" +
                    "\n\n1. List of seats \n2. Check account" +
                    "\n\n3. Top up balance \n4. Remove balance" +
                    "\n\n5. Take a seat \n6. Free up a seat \n7. Add an account" +
                    "\n\nSelect: ");
            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    ListFreeSeats.freeSeats();
                    ListFreeSeats.takenSeats();
                    System.out.print("\nEnter anything to exit: ");
                    String leave1 = scanner.next();
                    break;
                case 2:
                    System.out.print("Enter account number: ");
                    int accountNumber = scanner.nextInt();
                    AccountChecker.checkAccount(accountNumber);
                    System.out.print("\nEnter anything to exit: ");
                    String leave2 = scanner.next();
                    break;
                case 3:
                    Balance.topupBalance();
                    System.out.print("\nEnter anything to exit: ");
                    String leave3 = scanner.next();
                    break;
                case 4:
                    Balance.removeBalance();
                    System.out.print("\nEnter anything to exit: ");
                    String leave4 = scanner.next();
                    break;
                case 5:
                    Seats.SetTaken();
                    System.out.print("\nEnter anything to exit: ");
                    String leave5 = scanner.next();
                    break;
                case 6:
                    Seats.SetFree();
                    System.out.print("\nEnter anything to exit: ");
                    String leave6 = scanner.next();
                    break;
                case 7:
                    AccountChecker.addAccount();
                    System.out.print("\nEnter anything to exit: ");
                    String leave7 = scanner.next();
                    break;
            }
        } while (true);
    }
}