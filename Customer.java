public class Customer {
    private String id;       // NIC / Passport
    private String name;
    private String contactNo;
    private String email;

    public Customer(String id, String name, String contactNo, String email) {
        this.id = id;
        this.name = name;
        this.contactNo = contactNo;
        this.email = email;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getContactNo() { return contactNo; }
    public String getEmail() { return email; }

    public void setName(String name) { this.name = name; }
    public void setContactNo(String contactNo) { this.contactNo = contactNo; }
    public void setEmail(String email) { this.email = email; }

    @Override
    public String toString() {
        return id + " - " + name + " (" + contactNo + ", " + email + ")";
    }
}
