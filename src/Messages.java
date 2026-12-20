public class Messages {
    public static String notIntError = " while creating lockers, inputs have to be integers";
    public static String alienError = " has no locker%n";
    public static String sizeError = " a locker size must be 1-100%n";
    public static String bagSizeError = " a bag must have 1-100 l%n";
    public static String capacityError = " a number of created lockers must be at least 1%n";
    public static String commandError = " no such command exists%nList of commands: status, report, put <user> <bag size>, take <name>, where <name>, exit%n";
    public static String noFitError = " got no free locker for them%n";
    public static String alreadyHasError = " already has a locker%n";
    public static String noLockerError = " has no locker%n";
    public static String takeMessage = " took the bag from locker ";
    public static void printError(String error) {
        System.out.printf("Error:" + error);
    }

    public static void printPersonalizedError(String name, String error) {
        System.out.printf("Error: " + name + error);
    }
    public static void printTakeMessage(String name, String message, int number) { System.out.printf(name + message + number + "%n"); }
    public static Throwable causeCrash() {
        System.exit(1);
        return null;
    }
}
