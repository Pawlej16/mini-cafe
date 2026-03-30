public class Customer {
    private int customerId;
    private String firstName;
    private String lastName;
    private String email;

    public Customer(int customerId, String firstName, String lastName, String email) {
        this.setCustomerId(customerId);
        this.setFirstName(firstName);
        this.setLastName(lastName);
        this.setEmail(email);
    }

    public String toString() {
        return "RentalCustomer{" +
                "customerId=" + customerId +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", phoneNumber='" + email + '\'' +
                '}';
    }

    public int getCustomerId() {
        return customerId;
    }

    private void setCustomerId(int customerId) {
        if (customerId <= 0) {
            throw new IllegalArgumentException("Customer ID must be greater than zero.");
        }
        this.customerId = customerId;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        if (firstName == null) {
            throw new IllegalArgumentException("First name must not be null.");
        }
        if (firstName.isEmpty()) {
            throw new IllegalArgumentException("First name must not be empty.");
        }
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName){
        if (lastName == null) {
            throw new IllegalArgumentException("Last name must not be null.");
        }
        if (lastName.isEmpty()) {
            throw new IllegalArgumentException("Last name must not be empty.");
        }
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        if(email == null) {
            throw new IllegalArgumentException("Email must not be null.");
        }
        if(email.isEmpty()) {
            throw new IllegalArgumentException("Email must not be empty.");
        }
        this.email = email;
    }

    public String getFullData() {
        return "Name: " + firstName + " " + lastName + "." +
                " Customer ID: " + customerId + "." +
                " Email: " + email + ".";
    }
}