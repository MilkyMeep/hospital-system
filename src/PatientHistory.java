import java.util.ArrayList;
import java.util.List;

public class PatientHistory {
    private class Node {
        PatientRecord record;
        Node next;
        Node prev;
        
        Node(PatientRecord record) {
            this.record = record;
            this.next = null;
            this.prev = null;
        }
    }
    
    private Node head;
    private Node tail;
    private Node current;
    private int size;
    
    public PatientHistory() {
        head = null;
        tail = null;
        current = null;
        size = 0;
        initializeHistory();
    }
    
    private void initializeHistory() {
        addRecord(new PatientRecord("P001", "John Doe", "2024-01-15", "Common Cold", "Rest and fluids prescribed"));
        addRecord(new PatientRecord("P002", "Jane Smith", "2024-01-20", "Migraine", "Pain medication prescribed"));
        addRecord(new PatientRecord("P003", "Bob Johnson", "2024-01-25", "Sprained Ankle", "Bandage and rest"));
        addRecord(new PatientRecord("P004", "Alice Brown", "2024-02-01", "Flu", "Antiviral medication"));
        addRecord(new PatientRecord("P005", "Charlie Wilson", "2024-02-05", "Allergies", "Antihistamines prescribed"));
        addRecord(new PatientRecord("P006", "Diana Prince", "2024-02-10", "Sinusitis", "Antibiotics prescribed"));
        addRecord(new PatientRecord("P007", "Edward Norton", "2024-02-15", "Back Pain", "Physical therapy recommended"));
        addRecord(new PatientRecord("P008", "Fiona Apple", "2024-02-20", "Strep Throat", "Antibiotics prescribed"));
        addRecord(new PatientRecord("P009", "George Clooney", "2024-02-25", "High Blood Pressure", "Lifestyle changes"));
        addRecord(new PatientRecord("P010", "Helen Hunt", "2024-03-01", "Diabetes Check", "Insulin dosage adjusted"));
        
        // Set current to head (oldest record) to start
        current = head;
    }
    
    public void addRecord(PatientRecord record) {
        Node newNode = new Node(record);
        
        if (head == null) {
            head = newNode;
            tail = newNode;
            current = newNode;
        } else {
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }
        size++;
    }
    
    public PatientRecord nextRecord() {
        if (current == null || current.next == null) {
            System.out.println("⚠ Already at the NEWEST record! Cannot go forward.");
            showCurrentPosition();
            return null;
        }
        current = current.next;
        System.out.println("✓ Moved to next record");
        showCurrentPosition();
        return current.record;
    }
    
    public PatientRecord previousRecord() {
        if (current == null || current.prev == null) {
            System.out.println("⚠ Already at the OLDEST record! Cannot go backward.");
            showCurrentPosition();
            return null;
        }
        current = current.prev;
        System.out.println("✓ Moved to previous record");
        showCurrentPosition();
        return current.record;
    }
    
    public void showCurrentPosition() {
        if (current == null) {
            System.out.println("No record selected");
            return;
        }
        
        int position = 1;
        Node temp = head;
        while (temp != null && temp != current) {
            position++;
            temp = temp.next;
        }
        
        System.out.println("📌 Viewing record " + position + " of " + size);
    }
    
    public void displayCurrentRecord() {
        if (current == null) {
            System.out.println("⚠ No records in history.");
            return;
        }
        System.out.println("\n📁 CURRENT RECORD (Position " + getCurrentPosition() + " of " + size + "):");
        System.out.println(current.record);
    }
    
    public void displayNewestRecord() {
        if (tail == null) {
            System.out.println("⚠ No records in history.");
            return;
        }
        System.out.println("\n📁 NEWEST RECORD (Record " + size + " of " + size + "):");
        System.out.println(tail.record);
    }
    
    public void displayOldestRecord() {
        if (head == null) {
            System.out.println("⚠ No records in history.");
            return;
        }
        System.out.println("\n📁 OLDEST RECORD (Record 1 of " + size + "):");
        System.out.println(head.record);
    }
    
    public void resetToBeginning() {
        current = head;
        System.out.println("✓ Reset to beginning (oldest record)");
        showCurrentPosition();
    }
    
    public void resetToEnd() {
        current = tail;
        System.out.println("✓ Reset to end (newest record)");
        showCurrentPosition();
    }
    
    private int getCurrentPosition() {
        if (current == null) return 0;
        int position = 1;
        Node temp = head;
        while (temp != null && temp != current) {
            position++;
            temp = temp.next;
        }
        return position;
    }
    
    public List<PatientRecord> getAllRecords() {
        List<PatientRecord> records = new ArrayList<>();
        Node temp = head;
        while (temp != null) {
            records.add(temp.record);
            temp = temp.next;
        }
        return records;
    }
    
    public void displayAllRecords() {
        List<PatientRecord> records = getAllRecords();
        System.out.println("\n📚 ALL PATIENT RECORDS (" + records.size() + " total)");
        System.out.println("========================================");
        for (int i = 0; i < records.size(); i++) {
            System.out.println("\n--- Record " + (i + 1) + " ---");
            System.out.println(records.get(i));
        }
    }
}