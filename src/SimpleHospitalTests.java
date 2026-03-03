public class SimpleHospitalTests {
    
    public static void main(String[] args) {
        System.out.println("╔════════════════════════════════════╗");
        System.out.println("║   HOSPITAL SYSTEM UNIT TESTS      ║");
        System.out.println("║   (No JUnit Required)             ║");
        System.out.println("╚════════════════════════════════════╝");
        
        int testsPassed = 0;
        int totalTests = 3;
        
        System.out.println("\n📋 TEST 1: Patient Queue Operations");
        System.out.println("----------------------------------------");
        if (testPatientQueue()) {
            System.out.println("✅ TEST 1 PASSED!");
            testsPassed++;
        } else {
            System.out.println("❌ TEST 1 FAILED!");
        }
        
        System.out.println("\n📋 TEST 2: Patient History Navigation");
        System.out.println("----------------------------------------");
        if (testPatientHistory()) {
            System.out.println("✅ TEST 2 PASSED!");
            testsPassed++;
        } else {
            System.out.println("❌ TEST 2 FAILED!");
        }
        
        System.out.println("\n📋 TEST 3: Emergency Insertion");
        System.out.println("----------------------------------------");
        if (testEmergencyInsertion()) {
            System.out.println("✅ TEST 3 PASSED!");
            testsPassed++;
        } else {
            System.out.println("❌ TEST 3 FAILED!");
        }
        
        System.out.println("\n📊 TEST SUMMARY:");
        System.out.println("   Passed: " + testsPassed + "/" + totalTests);
        if (testsPassed == totalTests) {
            System.out.println("🎉 All tests passed! Program meets requirements!");
        } else {
            System.out.println("⚠ Some tests failed. Review your code.");
        }
    }
    
    // TEST CASE 1: Test Queue Operations
    public static boolean testPatientQueue() {
        System.out.println("Testing: Add and serve patients in FIFO order");
        
        PatientQueue queue = new PatientQueue();
        
        // Create test patients
        Patient p1 = new Patient("T001", "Alice", "Fever");
        Patient p2 = new Patient("T002", "Bob", "Headache");
        Patient p3 = new Patient("T003", "Charlie", "Injury");
        
        // Add to queue
        queue.addPatient(p1);
        queue.addPatient(p2);
        queue.addPatient(p3);
        
        // Check size
        if (queue.getSize() != 3) {
            System.out.println("  ❌ Queue size wrong: expected 3, got " + queue.getSize());
            return false;
        }
        System.out.println("  ✅ Queue size correct: 3");
        
        // Check FIFO order
        Patient served = queue.servePatient();
        if (!served.equals(p1)) {
            System.out.println("  ❌ FIFO violation: Expected Alice first, got " + served.getName());
            return false;
        }
        System.out.println("  ✅ First patient served correctly: " + served.getName());
        
        served = queue.servePatient();
        if (!served.equals(p2)) {
            System.out.println("  ❌ FIFO violation: Expected Bob second, got " + served.getName());
            return false;
        }
        System.out.println("  ✅ Second patient served correctly: " + served.getName());
        
        // Test empty queue handling
        queue.servePatient(); // Remove last
        Patient shouldBeNull = queue.servePatient(); // Try from empty
        
        if (shouldBeNull != null) {
            System.out.println("  ❌ Empty queue should return null");
            return false;
        }
        System.out.println("  ✅ Empty queue returns null correctly");
        
        return true;
    }
    
    // TEST CASE 2: Test History Navigation
    public static boolean testPatientHistory() {
        System.out.println("Testing: Navigate through patient history");
        
        PatientHistory history = new PatientHistory();
        
        // Test 1: Cannot go before oldest
        System.out.println("  Testing boundary: before oldest");
        PatientRecord result = history.previousRecord();
        if (result != null) {
            System.out.println("  ❌ Should not be able to go before oldest record");
            return false;
        }
        System.out.println("  ✅ Cannot go before oldest - good");
        
        // Test 2: Navigate forward
        System.out.println("  Testing: forward navigation");
        int steps = 0;
        while (history.nextRecord() != null) {
            steps++;
        }
        
        if (steps != 9) { // From record 1 to 10 = 9 steps
            System.out.println("  ❌ Navigation count wrong: expected 9 steps, got " + steps);
            return false;
        }
        System.out.println("  ✅ Can navigate through all " + (steps + 1) + " records");
        
        // Test 3: Cannot go after newest
        System.out.println("  Testing boundary: after newest");
        result = history.nextRecord();
        if (result != null) {
            System.out.println("  ❌ Should not be able to go after newest record");
            return false;
        }
        System.out.println("  ✅ Cannot go after newest - good");
        
        // Test 4: Can go backward
        System.out.println("  Testing: backward navigation");
        history.resetToBeginning();
        steps = 0;
        while (history.nextRecord() != null) {
            steps++;
        }
        // Now at end, go backward
        int backSteps = 0;
        while (history.previousRecord() != null) {
            backSteps++;
        }
        
        if (backSteps != 9) {
            System.out.println("  ❌ Backward navigation count wrong: expected 9 steps, got " + backSteps);
            return false;
        }
        System.out.println("  ✅ Can navigate backward through all records");
        
        return true;
    }
    
    // TEST CASE 3: Test Emergency Insertion
    public static boolean testEmergencyInsertion() {
        System.out.println("Testing: Emergency patient insertion");
        
        PatientQueue queue = new PatientQueue();
        
        Patient p1 = new Patient("T001", "Normal 1", "Checkup");
        Patient p2 = new Patient("T002", "Normal 2", "Checkup");
        Patient emergency = new Patient("E001", "Emergency Patient", "Heart Attack");
        
        // Add normal patients
        queue.addPatient(p1);
        queue.addPatient(p2);
        
        System.out.println("  Initial queue size: " + queue.getSize());
        
        // Insert emergency at position 0 (front)
        queue.insertAtPosition(0, emergency);
        
        if (queue.getSize() != 3) {
            System.out.println("  ❌ Queue size wrong after emergency: expected 3, got " + queue.getSize());
            return false;
        }
        System.out.println("  ✅ Queue size correct after emergency: 3");
        
        // Check if emergency is first
        Patient firstPatient = queue.servePatient();
        if (!firstPatient.equals(emergency)) {
            System.out.println("  ❌ Emergency patient should be first, got " + firstPatient.getName());
            return false;
        }
        System.out.println("  ✅ Emergency patient served first: " + firstPatient.getName());
        
        // Check order of remaining
        Patient secondPatient = queue.servePatient();
        if (!secondPatient.equals(p1)) {
            System.out.println("  ❌ Order wrong after emergency: expected " + p1.getName() + ", got " + secondPatient.getName());
            return false;
        }
        System.out.println("  ✅ Normal patients maintain order: " + secondPatient.getName());
        
        // Test invalid positions
        System.out.println("  Testing: invalid position handling");
        queue.insertAtPosition(-1, p1); // Should fail gracefully
        if (queue.getSize() != 1) { // Only p2 left
            System.out.println("  ❌ Invalid negative position should not change queue");
            return false;
        }
        System.out.println("  ✅ Invalid negative position handled correctly");
        
        return true;
    }
}