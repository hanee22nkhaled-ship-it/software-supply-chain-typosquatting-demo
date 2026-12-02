// This simulates the PROTECTED version of the application
// It verifies the library name against a trusted whitelist before using it
public class VictimApp_Protected {

    // Only this exact class name is trusted
    private static final String TRUSTED_LIBRARY = "SafeMathLib";

    public static void main(String[] args) {
        System.out.println("=== Protected Application Started ===");

        // Simulate: the developer declares which library they intend to use
        String libraryToUse = "SafeMathLlb"; // <- imagine this came from a typo again

        if (verifyLibrary(libraryToUse)) {
            SafeMathLib.info();
            int result = SafeMathLib.add(5, 3);
            System.out.println("5 + 3 = " + result);
        } else {
            System.out.println("[BLOCKED] '" + libraryToUse +
                "' is NOT the trusted library '" + TRUSTED_LIBRARY + "'.");
            System.out.println("[BLOCKED] Execution stopped to prevent a supply chain attack.");
        }

        System.out.println("=== Protected Application Finished ===");
    }

    // Defense mechanism: strict name verification against a whitelist
    private static boolean verifyLibrary(String libraryName) {
        return libraryName.equals(TRUSTED_LIBRARY);
    }
} 