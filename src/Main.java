import java.util.Scanner;

public class Main {
    public static void main(String[] args)
    {
        String bookFile = "data/bookData.csv";
        String memberFile = "data/memberData.csv";
        String loanFile = "data/loanData.csv";
        Library library = new Library();
        Scanner scanner = new Scanner(System.in);
        boolean running = true;
        library.loadBooksFromCSV(bookFile);
        library.loadMembersFromCSV(memberFile);
        library.loadLoansFromCSV(loanFile);

       while (running) {

           showMenu();
           int userChoice = scanner.nextInt();
           scanner.nextLine();

           switch (userChoice)
           {
               case 1:
                   System.out.println("Enter book name: ");
                   String bookName = scanner.nextLine();
                   System.out.println("Enter author name: ");
                   String authorName = scanner.nextLine();
                   library.addBook(bookName, authorName);
                   System.out.println("\nPress Enter to continue...");
                   scanner.nextLine();
                   break;

               case 2:
                   library.listAllBooks();
                   System.out.println("\nPress Enter to continue...");
                   scanner.nextLine();
                   break;

               case 3:
                   System.out.println("Enter member's first name: ");
                   String memberFirstName = scanner.nextLine();

                   System.out.println("Enter member's last name: ");
                   String memberLastName = scanner.nextLine();

                   System.out.println("Enter member's email: ");
                   String memberEmail = scanner.nextLine();

                   System.out.println("Enter member's phone number in the following format (XXX-XXX-XXXX): ");
                   String memberPhoneNumber = scanner.nextLine();

                   library.addMember(memberFirstName,memberLastName,memberEmail,memberPhoneNumber);
                   System.out.println("\nPress Enter to continue...");
                   scanner.nextLine();
                   break;
               case 4:
                   library.listAllMembers();
                   System.out.println("\nPress Enter to continue...");
                   scanner.nextLine();
                   break;
               case 5:
                   System.out.println("Enter the Id of the book you would like to borrow: ");
                   int bookId = scanner.nextInt();
                   System.out.println("\nPress Enter to continue...");
                   scanner.nextLine();

                   System.out.println("Enter your member Id: ");
                   int memberId = scanner.nextInt();
                   library.borrowBook(bookId, memberId);
                   System.out.println("\nPress Enter to continue...");
                   scanner.nextLine();
                   break;
               case 6:
                   System.out.println("Enter the Id of the book you would like to return: ");
                   int returnedBookId = scanner.nextInt();
                   library.returnBook(returnedBookId);
                   System.out.println("\nPress Enter to continue...");
                   scanner.nextLine();
                   break;
               case 7:
                   library.listActiveLoans();
                   System.out.println("\nPress Enter to continue...");
                   scanner.nextLine();
                   break;
               case 8:
                   library.saveBooksToCSV("data/bookData.csv");
                   library.saveMembersToCSV("data/memberData.csv");
                   library.saveLoansToCSV("data/loanData.csv");
                   running = false;
                   System.out.println("Exiting...");


           }
       }
       scanner.close();


    }
    public static void showMenu()
    {
        System.out.println("========================================");
        System.out.println("   LIBRARY MANAGEMENT SYSTEM");
        System.out.println("========================================");
        System.out.println("1. Add Book");
        System.out.println("2. List All Books");
        System.out.println("3. Add Member");
        System.out.println("4. List All Members");
        System.out.println("5. Borrow Book");
        System.out.println("6. Return Book");
        System.out.println("7. List Active Loans");
        System.out.println("8. Exit");
        System.out.println("========================================");
        System.out.print("Choose an option: ");
    }

}