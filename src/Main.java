import java.util.Scanner;

public class Main {
    private static PatientQueue patientQueue = new PatientQueue();
    private static PatientHistory patientHistory = new PatientHistory();
    private static Scanner scanner = new Scanner(System.in);
    private static int patientCounter = 11; // Start after the 10 history records
    
    public static void main(String[] args) {
        System.out.println("╔════════════════════════════════════╗");
        System.out.println("║   HOSPITAL MANAGEMENT SYSTEM      ║");
        System.out.println("║      by: Your Name                ║");
        System.out.println("╚════════════════════════════════════╝");
        
        while (true) {
            displayMainMenu();
            int choice = getUserChoice();
            
            switch (choice) {
                case 1:
                    patientQueueMenu();
                    break;
                case 2:
                    patientHistoryMenu();
                    break;
                case 3:
                    System.out.println("\n👋 Thank you for using the Hospital Management System!");
                    System.out.println("Goodbye!");
                    scanner.close();
                    System.exit(0);
                    break;
                default:
                    System.out.println("⚠ Invalid choice. Please enter 1-3.");
            }
        }
    }
    
    private static void displayMainMenu() {
        System.out.println("\n═══════════════════════════════════════");
        System.out.println("           MAIN MENU");
        System.out.println("═══════════════════════════════════════");
        System.out.println("1. 🏥 Patient Waiting Queue");
        System.out.println("2. 📋 Patient History System");
        System.out.println("3. ❌ Exit");
        System.out.println("───────────────────────────────────────");
        System.out.print("Enter your choice: ");
    }
    
    private static int getUserChoice() {
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            return -1;
        }
    }
    
    private static void patientQueueMenu() {
        while (true) {
            System.out.println("\n═══════════════════════════════════════");
            System.out.println("      PATIENT WAITING QUEUE");
            System.out.println("═══════════════════════════════════════");
            System.out.println("1. ➕ Add patient to queue");
            System.out.println("2. ✅ Serve next patient");
            System.out.println("3. 🚑 Emergency - Insert at position");
            System.out.println("4. 👀 View all patients in queue");
            System.out.println("5. 🔍 Peek next patient");
            System.out.println("6. 🔙 Return to main menu");
            System.out.println("───────────────────────────────────────");
            System.out.print("Enter your choice: ");
            
            int choice = getUserChoice();
            
            switch (choice) {
                case 1:
                    addPatientToQueue();
                    break;
                case 2:
                    patientQueue.servePatient();
                    break;
                case 3:
                    insertPatientAtPosition();
                    break;
                case 4:
                    patientQueue.printQueue();
                    break;
                case 5:
                    Patient next = patientQueue.peekNextPatient();
                    if (next != null) {
                        System.out.println("🔍 Next patient to serve: " + next);
                    } else {
                        System.out.println("🔍 No patients in queue.");
                    }
                    break;
                case 6:
                    return;
                default:
                    System.out.println("⚠ Invalid choice. Please enter 1-6.");
            }
            
            // Pause to let user see result
            if (choice >= 1 && choice <= 5) {
                System.out.println("\nPress Enter to continue...");
                scanner.nextLine();
            }
        }
    }
    
    private static void addPatientToQueue() {
        System.out.println("\n--- Add New Patient ---");
        String patientId = "P" + String.format("%03d", patientCounter++);
        System.out.println("🆔 Auto-generated ID: " + patientId);
        
        System.out.print("Enter patient name: ");
        String name = scanner.nextLine();
        
        System.out.print("Enter reason for visit: ");
        String reason = scanner.nextLine();
        
        Patient patient = new Patient(patientId, name, reason);
        patientQueue.addPatient(patient);
    }
    
    private static void insertPatientAtPosition() {
        System.out.println("\n--- Emergency Insert ---");
        
        if (patientQueue.isEmpty()) {
            System.out.println("Queue is empty. Adding as first patient.");
            addPatientToQueue();
            return;
        }
        
        patientQueue.printQueue();
        System.out.print("\nEnter position to insert (1-" + (patientQueue.getSize() + 1) + "): ");
        int position = getUserChoice() - 1; // Convert to 0-based index
        
        if (position < 0 || position > patientQueue.getSize()) {
            System.out.println("⚠ Invalid position!");
            return;
        }
        
        String patientId = "P" + String.format("%03d", patientCounter++);
        System.out.println("🆔 Auto-generated ID: " + patientId);
        
        System.out.print("Enter patient name: ");
        String name = scanner.nextLine();
        
        System.out.print("Enter reason for visit: ");
        String reason = scanner.nextLine();
        
        Patient patient = new Patient(patientId, name, reason);
        patientQueue.insertAtPosition(position, patient);
    }
    
    private static void patientHistoryMenu() {
        while (true) {
            System.out.println("\n═══════════════════════════════════════");
            System.out.println("      PATIENT HISTORY SYSTEM");
            System.out.println("═══════════════════════════════════════");
            System.out.println("1. ⏩ Next record");
            System.out.println("2. ⏪ Previous record");
            System.out.println("3. 📌 Show current record");
            System.out.println("4. 🆕 Show newest record");
            System.out.println("5. 📀 Show oldest record");
            System.out.println("6. 📚 Show all records");
            System.out.println("7. 🎯 Show current position");
            System.out.println("8. 🔄 Reset to beginning");
            System.out.println("9. 🔄 Reset to end");
            System.out.println("10. 🔙 Return to main menu");
            System.out.println("───────────────────────────────────────");
            System.out.print("Enter your choice: ");
            
            int choice = getUserChoice();
            
            switch (choice) {
                case 1:
                    patientHistory.nextRecord();
                    patientHistory.displayCurrentRecord();
                    break;
                case 2:
                    patientHistory.previousRecord();
                    patientHistory.displayCurrentRecord();
                    break;
                case 3:
                    patientHistory.displayCurrentRecord();
                    break;
                case 4:
                    patientHistory.displayNewestRecord();
                    break;
                case 5:
                    patientHistory.displayOldestRecord();
                    break;
                case 6:
                    patientHistory.displayAllRecords();
                    break;
                case 7:
                    patientHistory.showCurrentPosition();
                    break;
                case 8:
                    patientHistory.resetToBeginning();
                    patientHistory.displayCurrentRecord();
                    break;
                case 9:
                    patientHistory.resetToEnd();
                    patientHistory.displayCurrentRecord();
                    break;
                case 10:
                    return;
                default:
                    System.out.println("⚠ Invalid choice. Please enter 1-10.");
            }
            
            // Pause to let user see result
            if (choice >= 1 && choice <= 9) {
                System.out.println("\nPress Enter to continue...");
                scanner.nextLine();
            }
        }
    }
}