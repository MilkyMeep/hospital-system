import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class PatientRecord {
    private String patientId;
    private String patientName;
    private LocalDate visitDate;
    private String diagnosis;
    private String treatmentNotes;
    
    public PatientRecord(String patientId, String patientName, String visitDate, 
                        String diagnosis, String treatmentNotes) {
        this.patientId = patientId;
        this.patientName = patientName;
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        this.visitDate = LocalDate.parse(visitDate, formatter);
        this.diagnosis = diagnosis;
        this.treatmentNotes = treatmentNotes;
    }
    
    public String getPatientId() { return patientId; }
    public String getPatientName() { return patientName; }
    public LocalDate getVisitDate() { return visitDate; }
    public String getDiagnosis() { return diagnosis; }
    public String getTreatmentNotes() { return treatmentNotes; }
    
    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        return "┌────────────────────────────────────────┐\n" +
               "│ Patient ID: " + padRight(patientId, 20) + " │\n" +
               "│ Name: " + padRight(patientName, 24) + " │\n" +
               "│ Visit Date: " + padRight(visitDate.format(formatter), 18) + " │\n" +
               "│ Diagnosis: " + padRight(diagnosis, 19) + " │\n" +
               "│ Treatment: " + padRight(treatmentNotes, 19) + " │\n" +
               "└────────────────────────────────────────┘";
    }
    
    private String padRight(String s, int n) {
        return String.format("%-" + n + "s", s);
    }
}