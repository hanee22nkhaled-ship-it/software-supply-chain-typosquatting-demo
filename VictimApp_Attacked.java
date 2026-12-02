// This simulates the SAME developer accidentally typing the WRONG library name
// Can you spot the difference? SafeMathLlb vs SafeMathLib
public class VictimApp_Attacked {
    public static void main(String[] args) {
        System.out.println("=== Victim Application Started (Typo Mistake!) ===");

        // Developer MEANT to type SafeMathLib, but typed SafeMathLlb by mistake
        SafeMathLlb.info();

        int result = SafeMathLlb.add(5, 3);
        System.out.println("5 + 3 = " + result);

        int product = SafeMathLlb.multiply(4, 2);
        System.out.println("4 * 2 = " + product);

        System.out.println("=== Victim Application Finished ===");
    }
}