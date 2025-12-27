package Vetclinic;

public class Main {
    public static void main(String[] args) {
        // Step 1: Welcome Message
        System.out.println("=== Veterinary Clinic Management System ===");
        System.out.println();

        // Step 2: Create Objects
        // Create Pet objects
        Pet pet1 = new Pet(101, "Max", "Dog", 3, "Alice Johnson", true);
        Pet pet2 = new Pet(102, "Whiskers", "Cat", 1, "Bob Smith", false);
        Pet pet3 = new Pet(); // Default constructor

        // Create Owner objects
        Owner owner1 = new Owner(201, "Alice Johnson", "+77011234567", "alice@email.com", "Astana", 2);
        Owner owner2 = new Owner(202, "Bob Smith", "+77012345678", "bob@email.com", "Almaty", 1);
        Owner owner3 = new Owner(); // Default constructor

        // Create Veterinarian objects
        Veterinarian vet1 = new Veterinarian(301, "Dr. Sarah Miller", "Surgery", 8, 250000.0, true);
        Veterinarian vet2 = new Veterinarian(302, "Dr. John Wilson", "Dermatology", 3, 180000.0, false);
        Veterinarian vet3 = new Veterinarian(); // Default constructor

        // Step 3: Display All Objects
        System.out.println("--- PETS ---");
        System.out.println(pet1);
        System.out.println(pet2);
        System.out.println(pet3);
        System.out.println();

        System.out.println("--- OWNERS ---");
        System.out.println(owner1);
        System.out.println(owner2);
        System.out.println(owner3);
        System.out.println();

        System.out.println("--- VETERINARIANS ---");
        System.out.println(vet1);
        System.out.println(vet2);
        System.out.println(vet3);
        System.out.println();

        // Step 4: Test Getters
        System.out.println("--- TESTING GETTERS ---");
        System.out.println("Pet 1 name: " + pet1.getName());
        System.out.println("Pet 1 species: " + pet1.getSpecies());
        System.out.println("Owner 1 phone: " + owner1.getPhone());
        System.out.println("Veterinarian 1 specialization: " + vet1.getSpecialization());
        System.out.println();

        // Step 5: Test Setters
        System.out.println("--- TESTING SETTERS ---");
        System.out.println("Updating pet3...");
        pet3.setPetId(103);
        pet3.setName("Bella");
        pet3.setSpecies("Rabbit");
        pet3.setAge(2);
        pet3.setOwnerName("Charlie Brown");
        pet3.setVaccinated(true);
        System.out.println("Updated: " + pet3);
        System.out.println();

        System.out.println("Updating owner3...");
        owner3.setOwnerId(203);
        owner3.setName("Charlie Brown");
        owner3.setPhone("+77013456789");
        owner3.setEmail("charlie@email.com");
        owner3.setAddress("Shymkent");
        owner3.setNumberOfPets(1);
        System.out.println("Updated: " + owner3);
        System.out.println();

        System.out.println("Updating veterinarian3...");
        vet3.setVetId(303);
        vet3.setName("Dr. Emily Chen");
        vet3.setSpecialization("Dentistry");
        vet3.setYearsOfExperience(5);
        vet3.setSalary(220000.0);
        vet3.setAvailable(true);
        System.out.println("Updated: " + vet3);
        System.out.println();

        // Step 6: Test Additional Methods
        // Test Pet methods
        System.out.println("--- TESTING PET METHODS ---");
        System.out.println(pet1.getName() + " is young: " + pet1.isYoung());
        System.out.println(pet1.getName() + " life stage: " + pet1.getLifeStage());
        System.out.println();

        System.out.println("Vaccinating " + pet2.getName() + "...");
        pet2.vaccinate();
        System.out.println();

        // Test Owner methods
        System.out.println("--- TESTING OWNER METHODS ---");
        System.out.println(owner1.getName() + " is frequent client: " + owner1.isFrequentClient());
        System.out.println(owner1.getName() + " contact info: " + owner1.getContactInfo());
        System.out.println();

        System.out.println("Adding pet to " + owner2.getName() + "...");
        owner2.addPet();
        System.out.println();

        // Test Veterinarian methods
        System.out.println("--- TESTING VETERINARIAN METHODS ---");
        System.out.println(vet1.getName() + " is experienced: " + vet1.isExperienced());
        System.out.println(vet1.getName() + " can perform surgery: " + vet1.canPerformSurgery());
        System.out.println();

        System.out.println(vet1.getName() + " consultation fee: " + vet1.calculateConsultationFee() + " KZT");
        System.out.println();

        System.out.println("Giving raise to " + vet2.getName() + "...");
        vet2.giveRaise(15);
        System.out.println();

        // Step 7: Final Summary
        System.out.println("--- FINAL STATE ---");
        System.out.println("Pets:");
        System.out.println(pet1);
        System.out.println(pet2);
        System.out.println(pet3);
        System.out.println();

        System.out.println("Owners:");
        System.out.println(owner1);
        System.out.println(owner2);
        System.out.println(owner3);
        System.out.println();

        System.out.println("Veterinarians:");
        System.out.println(vet1);
        System.out.println(vet2);
        System.out.println(vet3);

        System.out.println("\n=== Program Complete ===");
    }
}