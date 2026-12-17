// 680610795 - Supawat Udomsaree
public class Patient {
    private int id;           // patient's ID
    private String name;      // patient's full name
    private int birthYear;    // patient's year of birth (CE)
    private double height;    // patient's height in centimeters
    private double weight;    // patient's weight in kilograms
    private String bloodGroup;  // patient's blood group
    private String phoneNumber; // patient's phone number

    private int currentYear = 2026;

    // Default constructor using constructor chaining
    public Patient() {
        this(6767, "Unknown", 2000, 160.0, 60.0, "O", "123-456-7890");
    }

    // Main constructor with validation
    public Patient(int id, String name, int birthYear, double height, double weight,
                   String bloodGroup, String phoneNumber) {
        this.id = (id > 0) ? id : 6767;
        this.name = (name != null && !name.trim().isEmpty()) ? name.trim() : "Unknown";

        if (birthYear >= 1900 && birthYear <= currentYear) {
            this.birthYear = birthYear;
        } else {
            this.birthYear = 2000; // default birth year
        }

        if (height >= 30.0 && height <= 300.0) {
            this.height = height; // valid height range in cm
        } else {
            this.height = 160.0; // default height in cm
        }

        if (weight >= 0.5 && weight <= 500.0) {
            this.weight = weight; // valid weight range in kg
        } else {
            this.weight = 60.0; // default weight in kg
        }

        if (bloodGroup != null && !bloodGroup.trim().isEmpty()) {
            this.bloodGroup = bloodGroup.trim().toUpperCase();
        } else {
            this.bloodGroup = "O";
        }

        if (phoneNumber != null && !phoneNumber.trim().isEmpty()) {
            this.phoneNumber = phoneNumber.trim();
        } else {
            this.phoneNumber = "000-000-0000";
        }
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getBirthYear() {
        return birthYear;
    }

    public double getHeight() {
        return height;
    }

    public double getWeight() {
        return weight;
    }

    public String getBloodGroup() {
        return bloodGroup;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public int getCurrentYear() {
        return currentYear;
    }

    public int getAge(int currentYear) {
        if (currentYear > 2000 && currentYear >= birthYear) {
            return currentYear - birthYear;
        }
        return -1; // marked as "High attention"
    }

    // Calculate BMI: weight (kg) / (height (m))^2
    public double getBMI() {
        double heightInMeters = height / 100.0;
        return weight / (heightInMeters * heightInMeters);
    }

    public String getDetails(int currentYear) {
        return "Patient ID: " + id + "\n" +
                "Patient Name: " + name + "\n" +
                "Patient Age: " + getAge(currentYear) + "\n" +
                "Patient Height (cm): " + height + "\n" +
                "Patient Weight (kg): " + weight + "\n" +
                "Blood Group: " + bloodGroup + "\n" +
                "Phone Number: " + phoneNumber + "\n" +
                String.format("BMI: %.2f%n", getBMI());
    }
}