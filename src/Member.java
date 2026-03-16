public class Member
{
    private int memberId;
    private String firstName;
    private String lastName;
    private String email;
    private String phoneNumber;

    Member(int memberId, String firstName, String lastName, String email, String phoneNumber)
    {
            this.memberId = memberId;
            this.firstName = firstName;
            this.lastName = lastName;
            this.email = email;
            this.phoneNumber = phoneNumber;
    }

    public int getMemberId() {
        return memberId;
    }
    public String getFirstName() {
        return firstName;
    }
    public String getLastName() {
        return lastName;
    }
    public String getEmail() {
        return email;
    }
    public String getPhoneNumber() {
        return phoneNumber;
    }

    @Override
    public String toString() {
        return "Member Id: (" + memberId + ") Full Name: " + firstName + " " + lastName + " Email: " + email + " Phone Number: " + phoneNumber;
    }



}
