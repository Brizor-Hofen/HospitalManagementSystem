import java.util.Scanner;
public class Main{
    public static void main(String[] args){
        Patient[] patients = new Patient[3];
        patients[0] = new Patient("Alice", 28, "Flu", 100.0);
        patients[1] = new Patient("Bob", 42, "Back pain", 250.0);
        patients[2] = new Patient();
        patients[2].setName("Charlie");
        patients[2].setAge(19);
        patients[2].setDiagnosis("Cold");
        patients[2].setOutstandingBalance(50.0);

        Doctor[] doctors = new Doctor[3];
        doctors[0] = new Doctor("House", 46, "Diagnostics", 9000.0);
        doctors[1] = new Doctor("Cuddy", 41, "Endocrinology", 8500.0);
        doctors[2] = new Doctor();
        doctors[2].setName("Wilson");
        doctors[2].setAge(43);
        doctors[2].setSpecialization("Oncology");
        doctors[2].setSalary(8000.0);

        Department[] departments = new Department[2];
        departments[0] = new Department("General", new Doctor[]{ doctors[0], doctors[1] });
        departments[1] = new Department("Oncology", new Doctor[]{ doctors[2] });

        Appointment[] appointments = new Appointment[3];
        appointments[0] = new Appointment(patients[0], doctors[0], "2026-12-29", "10:00", "101");
        appointments[1] = new Appointment(patients[1], doctors[1], "2026-12-29", "11:00", "202");
        appointments[2] = new Appointment(patients[2], doctors[2], "2026-12-30", "14:00", "303");

        Person[] people = new Person[patients.length + doctors.length];
        for (int i = 0; i < patients.length; i++) {
            people[i] = patients[i];
        }
        for (int i = 0; i < doctors.length; i++) {
            people[patients.length + i] = doctors[i];
        }

        System.out.println("All people:");
        for (int i = 0; i < people.length; i++) {
            System.out.println(people[i].displayinfo());
        }

        Scanner scanner = new Scanner(System.in);
        int choice = -1;

        while (choice != 0) {
            System.out.println("\n1 - Display all patients");
            System.out.println("2 - Display all doctors");
            System.out.println("3 - Display departments and their doctors");
            System.out.println("4 - Display appointments and their details");
            System.out.println("5 - Find a person by ID");
            System.out.println("6 - Add a patient charge");
            System.out.println("7 - Pay a patient bill");
            System.out.println("8 - Update a doctor's specialization");
            System.out.println("0 - Exit");
            System.out.print("Enter choice: ");

            if (!scanner.hasNextInt()) {
                System.out.println("Invalid input. Enter a number.");
                scanner.next();
                continue;
            }

            choice = scanner.nextInt();

            if (choice == 1) {
                for (int i = 0; i < patients.length; i++) {
                    System.out.println(patients[i].displayinfo());
                }
            } else if (choice == 2) {
                for (int i = 0; i < doctors.length; i++) {
                    System.out.println(doctors[i].displayinfo());
                }
            } else if (choice == 3) {
                for (int i = 0; i < departments.length; i++) {
                    System.out.println(departments[i].displayinfo());
                }
            } else if (choice == 4) {
                for (int i = 0; i < appointments.length; i++) {
                    System.out.println(appointments[i].displayinfo());
                }
            } else if (choice == 5) {
                System.out.print("Enter person ID: ");
                if (!scanner.hasNextInt()) {
                    System.out.println("Invalid ID.");
                    scanner.next();
                    continue;
                }
                int id = scanner.nextInt();
                Person found = null;
                for (int i = 0; i < people.length; i++) {
                    if (people[i].getId() == id) {
                        found = people[i];
                        break;
                    }
                }
                if (found != null) {
                    System.out.println("Found: " + found.displayinfo());
                } else {
                    System.out.println("Person not found.");
                }
            } else if (choice == 6) {
                System.out.print("Enter patient ID: ");
                if (!scanner.hasNextInt()) {
                    System.out.println("Invalid ID.");
                    scanner.next();
                    continue;
                }
                int id = scanner.nextInt();
                Patient found = null;
                for (int i = 0; i < patients.length; i++) {
                    if (patients[i].getId() == id) {
                        found = patients[i];
                        break;
                    }
                }
                if (found == null) {
                    System.out.println("Patient not found.");
                    continue;
                }
                System.out.print("Enter charge amount: ");
                if (!scanner.hasNextDouble()) {
                    System.out.println("Invalid amount.");
                    scanner.next();
                    continue;
                }
                double amount = scanner.nextDouble();
                if (found.addCharge(amount)) {
                    System.out.println("Charge added. New balance: " + found.getOutstandingBalance());
                } else {
                    System.out.println("Failed to add charge.");
                }
            } else if (choice == 7) {
                System.out.print("Enter patient ID: ");
                if (!scanner.hasNextInt()) {
                    System.out.println("Invalid ID.");
                    scanner.next();
                    continue;
                }
                int id = scanner.nextInt();
                Patient found = null;
                for (int i = 0; i < patients.length; i++) {
                    if (patients[i].getId() == id) {
                        found = patients[i];
                        break;
                    }
                }
                if (found == null) {
                    System.out.println("Patient not found.");
                    continue;
                }
                System.out.print("Enter payment amount: ");
                if (!scanner.hasNextDouble()) {
                    System.out.println("Invalid amount.");
                    scanner.next();
                    continue;
                }
                double amount = scanner.nextDouble();
                if (found.payBill(amount)) {
                    System.out.println("Payment successful. New balance: " + found.getOutstandingBalance());
                } else {
                    System.out.println("Payment failed.");
                }
            } else if (choice == 8) {
                System.out.print("Enter doctor ID: ");
                if (!scanner.hasNextInt()) {
                    System.out.println("Invalid ID.");
                    scanner.next();
                    continue;
                }
                int id = scanner.nextInt();
                Doctor found = null;
                for (int i = 0; i < doctors.length; i++) {
                    if (doctors[i].getId() == id) {
                        found = doctors[i];
                        break;
                    }
                }
                if (found == null) {
                    System.out.println("Doctor not found.");
                    continue;
                }
                scanner.nextLine();
                System.out.print("Enter new specialization: ");
                String spec = scanner.nextLine();
                if (spec != null && !spec.isBlank()) {
                    found.setSpecialization(spec);
                    System.out.println("Specialization updated: " + found.displayinfo());
                } else {
                    System.out.println("Invalid specialization.");
                }
            } else if (choice == 0) {
                System.out.println("Exiting.");
            } else {
                System.out.println("Invalid menu option.");}}
        scanner.close();
}}