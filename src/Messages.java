public class Messages {
    public static String notIntError() { return " while creating lockers, inputs have to be integers%n"; }
    public static String alienError() { return " has no locker%n"; }
    public static String sizeError() { return " a locker size must be 1-100%n"; }
    public static String bagSizeError() { return " a bag must have 1-100 l%n"; }
    public static String capacityError() { return " a number of created lockers must be at least 1%n"; }
    public static String commandError() { return " no such command exists%nList of commands: status, report, put <user> <bag size>, take <name>, where <name>, exit%n"; }
    public static String noFitError() { return " got no free locker for them%n"; }
    public static String alreadyHasError() { return " already has a locker%n"; }
    public static String noLockerError() { return " has no locker%n"; }
    public static String tooManyStudentsError() { return " too many students put their bags in lockers%n";}
    public static String takeMessage() { return " took the bag from locker "; }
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
