import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;


public class Library {

    private int nextMemberId = 1;
    private int nextBookId = 1;
    private ArrayList<Book> books;
    private ArrayList<Member> members;
    private ArrayList<Loan> loans;

    public Library() {
        this.books = new ArrayList<>(); // We start with empty, no books yet.
        this.members = new ArrayList<>(); // We start with empty, no members yet.
        this.loans = new ArrayList<>(); // We start with empty, no loans yet.
    }


    // Book related
    public void addBook(String name, String author) {


        Book newBook = new Book(name, author, nextBookId);
        books.add(newBook);
        nextBookId++; // We increment the book Id whenever a new book is added

    }

    public void listAllBooks() {
        if (books.isEmpty()) {
            System.out.println("No books in the system"); // We display this message if there are no books in the system.
        } else {
            for (Book book : books) {
                System.out.println(book); // We print each book


            }

        }

    }

    public void saveBooksToCSV(String filename)
    {

        String line = "";
        File f = new File(filename);
        File parent = f.getParentFile();
        if(parent != null && !parent.exists()) {
            parent.mkdirs(); //creating the csv file if it's missing.
        }



        try(PrintWriter pw = new PrintWriter(f)) {
            //header
            pw.println("id,name,author,status");

            for(Book book : books) {
                pw.println(book.getId() + "," + book.getName()+ "," + book.getAuthor() + ","+book.getStatus());
            }
            System.out.println("Book(s) successfully saved to File!");
        }
        catch (FileNotFoundException e)
        {
            System.out.println("Error: Failed to create the file!");

        }



    }
    public void loadBooksFromCSV(String file) {
        String line;
        File f = new File(file);

        try(BufferedReader br = new BufferedReader(new FileReader(f))) {
            br.readLine();
            while((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                int bookId = Integer.parseInt(parts[0]);
                String name = (parts[1]);
                String author = (parts[2]);
                Book.Status status = Book.Status.valueOf(parts[3]);

                Book b = new Book(name, author, bookId);
                books.add(b);
                nextBookId = bookId +1;

            }

        }
        catch (IOException e)
        {
            System.out.println("Error reading the file " + e.getMessage());

        }
    }

    // Member related

    public void addMember(String firstName, String lastName, String email, String phoneNumber) {
        Member newMember = new Member(nextMemberId, firstName, lastName, email, phoneNumber);
        members.add(newMember);
        nextMemberId++;


    }

    public void listAllMembers() {
        if (members.isEmpty()) {
            System.out.println("No members in the system"); // We display this message if there are no members in the system.
        } else {
            for (Member member : members) {
                System.out.println(member); // We print each member


            }

        }


    }
    public void saveMembersToCSV(String filename)
    {

        String line = "";
        File f = new File(filename);
        File parent = f.getParentFile();
        if(parent != null && !parent.exists()) {
            parent.mkdirs(); //creating the csv file if it's missing.
        }

         try(PrintWriter pw = new PrintWriter(f)) {
             //Header
             pw.println("memberId,firstName,lastName,email,phoneNumber");

             for(Member member : members)
             {
                 pw.println(member.getMemberId() + "," + member.getFirstName()+"," + member.getLastName()+ "," + member.getEmail()+ "," + member.getPhoneNumber());

             }
             System.out.println("Member(s) successfully saved to File!");
         }
         catch (FileNotFoundException e)
         {
             System.out.println("Error: Failed to create the file");

         }


    }
    public void loadMembersFromCSV(String file) {
        String line;
        File f = new File(file);

        try(BufferedReader br = new BufferedReader(new FileReader(f))) {
            br.readLine();
            while((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                int memberId = Integer.parseInt(parts[0]);
                String firstName = (parts[1]);
                String lastName = (parts[2]);
                String email = (parts[3]);
                String phoneNumber = (parts[4]);

                Member m = new Member(memberId, firstName, lastName, email, phoneNumber);
                members.add(m);
                nextMemberId = memberId +1;

            }

        }
        catch (IOException e)
        {
            System.out.println("Error reading the file " + e.getMessage());

        }
    }

    // Loan related
    public void borrowBook(int bookId, int memberId) {
        Book foundBook = null;
        Member foundMember = null;

        for (Book book : books) {
            if (book.getId() == bookId) {
                foundBook = book;
                break;

            }


        }
        for (Member member : members) {
            if (member.getMemberId() == memberId) {
                foundMember = member;
                break;

            }

        }
        if (foundBook == null) {
            System.out.println("This book does not exist");
        } else if (foundBook.getStatus() == Book.Status.BORROWED) {
            System.out.println("This book is currently not available, because it's borrowed by somebody else");

        } else if (foundMember == null) {
            System.out.println("This member does not exist");
        } else {
            LocalDate borrowDate = LocalDate.now();
            Loan loan = new Loan(bookId, memberId, borrowDate);
            foundBook.setStatus(Book.Status.BORROWED); //Making the book borrowed
            loans.add(loan); // Adding the loan to the ArrayList
            System.out.println("Book borrowed successfully!");
        }


    }

    public void returnBook(int bookId)
    {
        Book returnedBook = null;
        for(Book book : books)
        {
            if (book.getId()==bookId)
            {
                returnedBook = book;
                break;

            }


        }
        if(returnedBook == null)
        {
            System.out.println("This book doesn't exist");

        } else if (returnedBook.getStatus()== Book.Status.AVAILABLE)
        {
            System.out.println("This book has not been borrowed in first place!");
        }
        else {
            returnedBook.setStatus(Book.Status.AVAILABLE);
            Loan loanToRemove = null;

            for(Loan loan : loans) {
                if(loan.getBookId()== bookId) {
                    loanToRemove = loan;
                    break;
                }
            }
            if(loanToRemove != null) {
                loans.remove(loanToRemove);
            }

            System.out.println("The book has been returned successfully!");
        }


    }

    public void saveLoansToCSV(String filename)
    {

        String line = "";
        File f = new File(filename);
        File parent = f.getParentFile();
        if(parent != null && !parent.exists()) {
            parent.mkdirs(); //creating the csv file if it's missing.
        }

        try(PrintWriter pw = new PrintWriter(f))
        {
            //Header
            pw.println("bookId,memberId,borrowDate");
            for(Loan loan : loans) {
                pw.println(loan.getBookId()+ "," + loan.getMemberId() + "," + loan.getBorrowDate());
            }
            System.out.println("Loan(s) successfully saved to File!");

        }
        catch (FileNotFoundException e)
        {
            System.out.println("Error: Could not create the file!");

        }
    }
    public void loadLoansFromCSV(String file) {
        String line;
        File f = new File(file);

        try(BufferedReader br = new BufferedReader(new FileReader(f))) {
            br.readLine();
            while((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                int bookId = Integer.parseInt(parts[0]);
                int memberId = Integer.parseInt(parts[1]);
                LocalDate borrowDate = LocalDate.parse(parts[2]);

                Loan l = new Loan(bookId, memberId, borrowDate);
                loans.add(l);

            }

        }
        catch (IOException e)
        {
            System.out.println("Error reading the file " + e.getMessage());

        }
    }

    public void listActiveLoans() {
        if(loans.isEmpty()) {
            System.out.println("There are no loans");
        }
        else {

            for(Loan loan : loans)
            {
                Book book = null;

                for(Book b : books)
                {
                    if(b.getId()== loan.getBookId())
                    {
                        book = b;
                        break;

                    }

                }

                Member member = null;
                for (Member m : members) {
                    if(m.getMemberId()==loan.getMemberId()) {
                        member = m;
                        break;
                    }
                }

                if (book != null && member != null) {
                    System.out.println("Member: [" + member.getMemberId() + "] " + member.getFirstName() + " " + member.getLastName() + " Book: [" + book.getId() + "] " + book.getName() + " by " + book.getAuthor());
                }


            }
        }

    }

}
