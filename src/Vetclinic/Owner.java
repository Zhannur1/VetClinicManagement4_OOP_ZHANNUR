package Vetclinic;

public class Owner {
    // 1. PRIVATE FIELDS (at least 4)
    private int ownerId;
    private String name;
    private String phone;
    private String email;
    private String address;
    private int numberOfPets;

    // 2. CONSTRUCTORS
    public Owner(int ownerId, String name, String phone, String email, String address, int numberOfPets) {
        this.ownerId = ownerId;
        setName(name);
        setPhone(phone);
        setEmail(email);
        setAddress(address);
        setNumberOfPets(numberOfPets);
    }

    // Default constructor
    public Owner() {
        this.ownerId = 0;
        this.name = "Unknown";
        this.phone = "Unknown";
        this.email = "Unknown";
        this.address = "Unknown";
        this.numberOfPets = 0;
    }

    // 3. GETTERS
    public int getOwnerId() {
        return ownerId;
    }

    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }

    public String getEmail() {
        return email;
    }

    public String getAddress() {
        return address;
    }

    public int getNumberOfPets() {
        return numberOfPets;
    }

    // 4. SETTERS WITH VALIDATION
    public void setOwnerId(int ownerId) {
        if (ownerId >= 0) {
            this.ownerId = ownerId;
        } else {
            System.out.println("Error: Owner ID cannot be negative!");
            this.ownerId = 0;
        }
    }

    public void setName(String name) {
        if (name != null && !name.trim().isEmpty()) {
            this.name = name;
        } else {
            System.out.println("Error: Owner name cannot be empty!");
            this.name = "Unknown";
        }
    }

    public void setPhone(String phone) {
        if (phone != null && phone.length() >= 10) {
            this.phone = phone;
        } else {
            System.out.println("Error: Phone number must be at least 10 digits!");
            this.phone = "Unknown";
        }
    }

    public void setEmail(String email) {
        if (email != null && email.contains("@") && email.contains(".")) {
            this.email = email;
        } else {
            System.out.println("Error: Invalid email address!");
            this.email = "Unknown";
        }
    }

    public void setAddress(String address) {
        if (address != null && !address.trim().isEmpty()) {
            this.address = address;
        } else {
            System.out.println("Error: Address cannot be empty!");
            this.address = "Unknown";
        }
    }

    public void setNumberOfPets(int numberOfPets) {
        if (numberOfPets >= 0) {
            this.numberOfPets = numberOfPets;
        } else {
            System.out.println("Error: Number of pets cannot be negative!");
            this.numberOfPets = 0;
        }
    }

    // 5. ADDITIONAL METHODS
    public boolean isFrequentClient() {
        return numberOfPets >= 2;
    }

    public void addPet() {
        numberOfPets++;
        System.out.println(name + " now has " + numberOfPets + " pet(s).");
    }

    public String getContactInfo() {
        return name + " | Phone: " + phone + " | Email: " + email;
    }

    public boolean isContactValid() {
        return phone != null && !phone.equals("Unknown") &&
                email != null && !email.equals("Unknown");
    }

    // 6. toString() method
    @Override
    public String toString() {
        return "Owner [ID=" + ownerId +
                ", Name=" + name +
                ", Phone=" + phone +
                ", Email=" + email +
                ", Address=" + address +
                ", Pets=" + numberOfPets + "]";
    }
}