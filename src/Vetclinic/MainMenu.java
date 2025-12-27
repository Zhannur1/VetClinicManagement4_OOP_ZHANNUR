package Vetclinic;

import java.util.ArrayList;
import java.util.Scanner;

public class MainMenu {
    // Storage for all our objects
    private static ArrayList<Pet> pets = new ArrayList<>();
    private static ArrayList<Owner> owners = new ArrayList<>();
    private static ArrayList<Veterinarian> vets = new ArrayList<>();

    // Scanner for reading keyboard input
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("=== Veterinary Clinic System ===");

        // Add some test data
        pets.add(new Pet(101, "Max", "Dog", 3, "Alice", true));
        pets.add(new Pet(102, "Whiskers", "Cat", 2, "Bob", false));

        owners.add(new Owner(201, "Alice", "+77011234567", "alice@email.com", "Astana", 1));
        owners.add(new Owner(202, "Bob", "+77012345678", "bob@email.com", "Almaty", 1));

        // Show menu and get user choice
        showMenu();
    }

    private static void showMenu() {
        boolean running = true;

        while (running) {
            System.out.println("\n=== MAIN MENU ===");
            System.out.println("1. Add Pet");
            System.out.println("2. View All Pets");
            System.out.println("3. Add Owner");
            System.out.println("4. View All Owners");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // Important!

            // Handle choice...
            switch (choice) {
                case 1:
                    addPet();
                    break;
                case 2:
                    viewAllPets();
                    break;
                case 3:
                    addOwner();
                    break;
                case 4:
                    viewAllOwners();
                    break;
                case 5:
                    System.out.println("Thank you for using Veterinary Clinic System!");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice! Please enter 1-5.");
            }

            // Pause after each action (except exit)
            if (running) {
                System.out.print("\nPress Enter to continue...");
                scanner.nextLine();
            }
        }

        scanner.close();
    }

    private static void addPet() {
        System.out.println("\n--- ADD NEW PET ---");

        System.out.print("Enter pet name: ");
        String name = scanner.nextLine();

        System.out.print("Enter species: ");
        String species = scanner.nextLine();

        System.out.print("Enter age: ");
        int age = scanner.nextInt();
        scanner.nextLine(); // Important!

        System.out.print("Enter owner name: ");
        String owner = scanner.nextLine();

        System.out.print("Is vaccinated? (true/false): ");
        boolean vaccinated = scanner.nextBoolean();
        scanner.nextLine(); // Important!

        // Generate ID (simple way: last ID + 1)
        int newId = pets.isEmpty() ? 101 : pets.get(pets.size() - 1).getPetId() + 1;

        // Create new pet
        Pet newPet = new Pet(newId, name, species, age, owner, vaccinated);

        // Add to list
        pets.add(newPet);
        System.out.println("✅ Pet added successfully! ID: " + newId);
    }

    private static void viewAllPets() {
        System.out.println("\n--- ALL PETS ---");

        if (pets.isEmpty()) {
            System.out.println("No pets registered yet.");
            return;
        }

        System.out.println("Total pets: " + pets.size());
        System.out.println();

        for (int i = 0; i < pets.size(); i++) {
            Pet pet = pets.get(i);
            System.out.println("Pet #" + (i + 1));
            System.out.println("  ID: " + pet.getPetId());
            System.out.println("  Name: " + pet.getName());
            System.out.println("  Species: " + pet.getSpecies());
            System.out.println("  Age: " + pet.getAge() + " years");
            System.out.println("  Owner: " + pet.getOwnerName());
            System.out.println("  Vaccinated: " + (pet.isVaccinated() ? "Yes" : "No"));
            System.out.println("  Life Stage: " + pet.getLifeStage());
            System.out.println();
        }
    }

    // NEW METHODS TO ADD:

    private static void addOwner() {
        System.out.println("\n--- ADD NEW OWNER ---");

        System.out.print("Enter owner name: ");
        String name = scanner.nextLine();

        System.out.print("Enter phone number: ");
        String phone = scanner.nextLine();

        System.out.print("Enter email: ");
        String email = scanner.nextLine();

        System.out.print("Enter address: ");
        String address = scanner.nextLine();

        System.out.print("Enter number of pets: ");
        int numPets = scanner.nextInt();
        scanner.nextLine(); // Clear buffer

        // Generate ID
        int newId = owners.isEmpty() ? 201 : owners.get(owners.size() - 1).getOwnerId() + 1;

        // Create and add owner
        Owner newOwner = new Owner(newId, name, phone, email, address, numPets);
        owners.add(newOwner);

        System.out.println("✅ Owner added successfully! ID: " + newId);
    }

    private static void viewAllOwners() {
        System.out.println("\n--- ALL OWNERS ---");

        if (owners.isEmpty()) {
            System.out.println("No owners registered yet.");
            return;
        }

        System.out.println("Total owners: " + owners.size());
        System.out.println();

        for (int i = 0; i < owners.size(); i++) {
            Owner owner = owners.get(i);
            System.out.println("Owner #" + (i + 1));
            System.out.println("  ID: " + owner.getOwnerId());
            System.out.println("  Name: " + owner.getName());
            System.out.println("  Phone: " + owner.getPhone());
            System.out.println("  Email: " + owner.getEmail());
            System.out.println("  Address: " + owner.getAddress());
            System.out.println("  Pets: " + owner.getNumberOfPets());
            System.out.println("  Frequent Client: " + (owner.isFrequentClient() ? "Yes" : "No"));
            System.out.println();
        }
    }
}