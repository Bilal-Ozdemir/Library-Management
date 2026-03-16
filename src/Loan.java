import java.time.LocalDate;

public class Loan
{
    private int bookId;
    private int memberId;
    private LocalDate borrowDate;

    public Loan (int bookId, int memberId, LocalDate borrowDate) {
        this.bookId = bookId;
        this.memberId = memberId;
        this.borrowDate = borrowDate;

    }

    public int getBookId() {
        return bookId;
    }
    public int getMemberId() {
        return memberId;
    }
    public LocalDate getBorrowDate() {
        return borrowDate;
    }

    @Override
    public String toString() {
        return "Book Id: (" + bookId + ") " + "Member Id: (" + memberId + ") " + "Borrow Date: " + borrowDate;
    }
}


