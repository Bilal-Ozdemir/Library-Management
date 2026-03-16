public class Book
{
    private String name;
    private String author;
    private int id;
    private Status currentStatus;

    enum Status {
        BORROWED,
        AVAILABLE
    }

    Book(String name, String author, int id)
    {
        this.name = name;
        this.author = author;
        this.id = id;
        this.currentStatus = Status.AVAILABLE; // the newly added book is available by default

    }

    public int getId() {
        return id;
    }

    public String getName() //our fields are private which is why we need getters
    {
        return name;
    }
    public String getAuthor() {
        return author;
    }
    public Status getStatus() {
        return currentStatus;
    }

    public void setStatus(Status newStatus) { // this method will be used for BORROWED -> AVAILABLE and AVAILABLE -> BORROWED
        currentStatus = newStatus;
    }


    @Override
    public String toString()
    {
        return "(" + id + ")" + name + " by: " + author + " status: " + currentStatus;

    }

}
