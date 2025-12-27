package Vetclinic;

public class Pet {
    private int petId;
    private String name;
    private String species;
    private int age;
    private String ownerName;
    private boolean isVaccinated; // Added field


    public Pet(int petId, String name, String species, int age, String ownerName, boolean isVaccinated) {
        this.petId = petId;
        setName(name);          // Use setter with validation
        setSpecies(species);    // Use setter with validation
        setAge(age);           // Use setter with validation
        setOwnerName(ownerName); // Use setter with validation
        this.isVaccinated = isVaccinated;
    }

    public Pet() {
        this.petId = 0;
        this.name = "Unknown";
        this.species = "Unknown";
        this.age = 0;
        this.ownerName = "Unknown";
        this.isVaccinated = false; // Default to not vaccinated
    }


    public int getPetId() {
        return petId;
    }

    public String getName() {
        return name;
    }

    public String getSpecies() {
        return species;
    }

    public int getAge() {
        return age;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public boolean isVaccinated() {  // Note: boolean getter uses "is" not "get"
        return isVaccinated;
    }

    public void setPetId(int petId) {
        this.petId = petId;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setSpecies(String species) {
        this.species = species;
    }

    public void setAge(int age) {
        if (age >= 0 && age <= 30) { // Only ages 0-30 allowed
            this.age = age;
        } else {
            System.out.println("Error: Pet age must be between 0 and 30!");
            this.age = 0; // Set to default
        }
    }

    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }

    public void setVaccinated(boolean vaccinated) {
        isVaccinated = vaccinated;
    }

    public boolean isYoung() {
        return age < 2;
    }

    public String getLifeStage() {
        if (age < 2) {
            return "Baby Pet";
        } else if (age < 7) {
            return "Adult";
        } else {
            return "Senior";
        }
    }

    public void vaccinate() {
        if (!isVaccinated) {
            isVaccinated = true;
            System.out.println(name + " has been vaccinated.");
        } else {
            System.out.println(name + " is already vaccinated.");
        }
    }


    @Override
    public String toString() {
        return "Pet [ID=" + petId +
                ", Name=" + name +
                ", Species=" + species +
                ", Age=" + age +
                ", Owner=" + ownerName +
                ", Vaccinated=" + (isVaccinated ? "Yes" : "No") + "]";
    }
}