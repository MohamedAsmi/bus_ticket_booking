public class K2534814Customer {
    private String identityNumber;
    private String name;
    private String contactNumber;

    public K2534814Customer(String identityNumber, String name, String contactNumber) {
        setIdentityNumber(identityNumber);
        setName(name);
        setContactNumber(contactNumber);
    }

    public String getIdentityNumber() {
        return identityNumber;
    }

    public void setIdentityNumber(String identityNumber) {
        if (identityNumber == null || identityNumber.trim().isEmpty()) {
            throw new IllegalArgumentException("NIC/Passport cannot be empty.");
        }
        this.identityNumber = identityNumber.trim().toUpperCase();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Customer name cannot be empty.");
        }
        this.name = name.trim();
    }

    public String getContactNumber() {
        return contactNumber;
    }

    public void setContactNumber(String contactNumber) {
        if (contactNumber == null || !contactNumber.trim().matches("[0-9+ -]{7,15}")) {
            throw new IllegalArgumentException("Contact number must contain 7 to 15 valid phone characters.");
        }
        this.contactNumber = contactNumber.trim();
    }
}
