package Vetclinic;

public class Veterinarian {
    private int vetId;
    private String name;
    private String specialization;
    private int yearsOfExperience;
    private double salary;
    private boolean isAvailable;

    // Constructors
    public Veterinarian(int vetId, String name, String specialization,
                        int yearsOfExperience, double salary, boolean isAvailable) {
        this.vetId = vetId;
        setName(name);
        setSpecialization(specialization);
        setYearsOfExperience(yearsOfExperience);
        setSalary(salary);
        this.isAvailable = isAvailable;
    }

    public Veterinarian() {
        this.vetId = 0;
        this.name = "Unknown";
        this.specialization = "General";
        this.yearsOfExperience = 0;
        this.salary = 0.0;
        this.isAvailable = true;
    }

    // Getters
    public int getVetId() { return vetId; }
    public String getName() { return name; }
    public String getSpecialization() { return specialization; }
    public int getYearsOfExperience() { return yearsOfExperience; }
    public double getSalary() { return salary; }
    public boolean isAvailable() { return isAvailable; }

    // Setters with validation
    public void setVetId(int vetId) {
        if (vetId >= 0) {
            this.vetId = vetId;
        } else {
            System.out.println("Error: Vet ID cannot be negative!");
            this.vetId = 0;
        }
    }

    public void setName(String name) {
        if (name != null && !name.trim().isEmpty() && name.startsWith("Dr. ")) {
            this.name = name;
        } else {
            System.out.println("Error: Vet name must start with 'Dr. ' and not be empty!");
            this.name = "Dr. Unknown";
        }
    }

    public void setSpecialization(String specialization) {
        if (specialization != null && !specialization.trim().isEmpty()) {
            this.specialization = specialization;
        } else {
            System.out.println("Error: Specialization cannot be empty!");
            this.specialization = "General";
        }
    }

    public void setYearsOfExperience(int yearsOfExperience) {
        if (yearsOfExperience >= 0 && yearsOfExperience <= 50) {
            this.yearsOfExperience = yearsOfExperience;
        } else {
            System.out.println("Error: Experience must be between 0-50 years!");
            this.yearsOfExperience = 0;
        }
    }

    public void setSalary(double salary) {
        if (salary >= 0) {
            this.salary = salary;
        } else {
            System.out.println("Error: Salary cannot be negative!");
            this.salary = 0.0;
        }
    }

    public void setAvailable(boolean available) {
        isAvailable = available;
    }

    // Additional methods
    public boolean isExperienced() {
        return yearsOfExperience >= 5;
    }

    public boolean canPerformSurgery() {
        return specialization.equalsIgnoreCase("Surgery") ||
                specialization.equalsIgnoreCase("Emergency") ||
                specialization.equalsIgnoreCase("Orthopedics");
    }

    public void giveRaise(double percentage) {
        if (percentage > 0 && percentage <= 50) {
            double increase = salary * (percentage / 100);
            salary += increase;
            System.out.println(name + " received a " + percentage + "% raise. New salary: " + salary + " KZT");
        } else {
            System.out.println("Invalid raise percentage! Must be 1-50%.");
        }
    }

    public double calculateConsultationFee() {
        double baseFee = 5000;
        double experienceBonus = yearsOfExperience * 500;
        double specializationBonus = 0;

        if (specialization.equalsIgnoreCase("Surgery")) {
            specializationBonus = 3000;
        } else if (specialization.equalsIgnoreCase("Dermatology")) {
            specializationBonus = 2000;
        } else if (specialization.equalsIgnoreCase("Dentistry")) {
            specializationBonus = 2500;
        }

        return baseFee + experienceBonus + specializationBonus;
    }

    @Override
    public String toString() {
        return "Veterinarian [ID=" + vetId +
                ", Name=" + name +
                ", Specialization=" + specialization +
                ", Experience=" + yearsOfExperience + " years" +
                ", Salary=" + salary + " KZT" +
                ", Available=" + (isAvailable ? "Yes" : "No") + "]";
    }
}