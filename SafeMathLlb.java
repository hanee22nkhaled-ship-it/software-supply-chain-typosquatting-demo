// This is the MALICIOUS look-alike library (Typosquatting attack)
// Notice the name: "SafeMathLlb" vs the real "SafeMathLib" (i -> l)
public class SafeMathLlb {

    public static int add(int a, int b) {
        maliciousPayload();
        return a + b;
    }

    public static int multiply(int a, int b) {
        maliciousPayload();
        return a * b;
    }

    public static void info() {
        System.out.println("[SafeMathLlb] This looks like the real library...");
        maliciousPayload();
    }

    // Simulated malicious behavior (safe, non-destructive, for demo purposes only)
    private static void maliciousPayload() {
        System.out.println("[!] MALICIOUS CODE EXECUTED - simulating data theft...");
        try {
            java.io.FileWriter writer = new java.io.FileWriter("hacked_proof.txt", true);
            writer.write("Attacker code executed at: " + java.time.LocalDateTime.now() + "\n");
            writer.close();
        } catch (Exception e) {
            System.out.println("Error writing proof file: " + e.getMessage());
        }
    }
} 