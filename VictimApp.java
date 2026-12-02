// This simulates a developer's application using the legitimate library
public class VictimApp {
    public static void main(String[] args) {
        System.out.println("=== Victim Application Started ===");

        // Developer intends to use the REAL SafeMathLib
        SafeMathLib.info();

        int result = SafeMathLib.add(5, 3);
        System.out.println("5 + 3 = " + result);

        int product = SafeMathLib.multiply(4, 2);
        System.out.println("4 * 2 = " + product);

        System.out.println("=== Victim Application Finished ===");
    }
}