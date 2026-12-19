package Domain;

public class Custumer {
    private int customerID;
    private String customernName;
    private String email;
    private String phoneNumber;
    private String address;
    private String status;

    public Custumer(int customerID, String customernName, String email, String phoneNumber, String address,
            String status) {
        this.customerID = customerID;
        this.customernName = customernName;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.address = address;
        this.status = status;
    }

    public int getCustomerID() {
        return customerID;
    }

    public void setCustomerID(int customerID) {
        this.customerID = customerID;
    }

    public String getCustomernName() {
        return customernName;
    }

    public void setCustomernName(String customernName) {
        this.customernName = customernName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

}
