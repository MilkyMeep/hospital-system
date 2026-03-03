import java.util.LinkedList;

public class PatientQueue {
    private LinkedList<Patient> queue;
    
    public PatientQueue() {
        queue = new LinkedList<>();
    }
    
    public void addPatient(Patient patient) {
        queue.add(patient);
        System.out.println("✓ Patient added to queue: " + patient.getName());
    }
    
    public Patient servePatient() {
        if (isEmpty()) {
            System.out.println("⚠ Queue is empty! No patients to serve.");
            return null;
        }
        Patient served = queue.remove();
        System.out.println("✓ Serving patient: " + served.getName());
        return served;
    }
    
    public void insertAtPosition(int position, Patient patient) {
        if (position < 0 || position > queue.size()) {
            System.out.println("⚠ Invalid position! Position must be between 0 and " + queue.size());
            return;
        }
        queue.add(position, patient);
        System.out.println("✓ Emergency! Patient " + patient.getName() + " inserted at position " + (position + 1));
    }
    
    public void printQueue() {
        if (isEmpty()) {
            System.out.println("📋 Waiting Queue is empty.");
            return;
        }
        System.out.println("\n📋 CURRENT WAITING QUEUE:");
        System.out.println("=========================");
        for (int i = 0; i < queue.size(); i++) {
            System.out.println((i + 1) + ". " + queue.get(i));
        }
        System.out.println("=========================");
        System.out.println("Total patients waiting: " + queue.size());
    }
    
    public boolean isEmpty() {
        return queue.isEmpty();
    }
    
    public int getSize() {
        return queue.size();
    }
    
    public Patient peekNextPatient() {
        if (isEmpty()) return null;
        return queue.peek();
    }
}