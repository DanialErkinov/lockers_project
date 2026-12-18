public class Errors {
    public static String sizeError = "a locker size must be 1-100%n";
    public static String capacityError = "a number of created lockers must be at least 1%n";
    public static void printError(String error) {
        System.out.printf("Error: " + error);
        System.exit(1);
    };
}
