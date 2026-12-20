import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Throwable {
        Scanner sc = new Scanner(System.in);
        int count;
        try {count = sc.nextInt();} catch (Exception InputMismatchException) {
            Messages.printError(Messages.notIntError);
            throw Messages.causeCrash();
        }
        int requestedStudentIndex;
        boolean found;
        int studentCount = 0;
        Student[] student = new Student[100000];
        LockerRoom lockerRoom = new LockerRoom(count);
        for (int i = 0; i < count; i++) {
            int size;
            try {size = sc.nextInt();} catch (Exception InputMismatchException) {
                Messages.printError(Messages.notIntError);
                throw Messages.causeCrash();
            }
            lockerRoom.addLocker(i, size);
        }
        sc.nextLine();
        String[] command = sc.nextLine().split(" ");
        while(!command[0].equals("exit")) {
            int occupied = 0;
            int occupiedBagSpace = 0;
            int freeVolume = 0;
            int occupiedVolume = 0;
            switch(command[0]) {
                case "status":
                    for (int i = 0; i < count; ++i) {
                        String isFree = lockerRoom.getCurrentLockerFree(i);
                        int size = lockerRoom.getCurrentLockerSize(i);
                        int localNumber = lockerRoom.getCurrentLockerNumber(i);
                        System.out.printf("Locker " + localNumber + " (" + size + " l): " + isFree + "%n");
                    }
                    break;
                case "report":
                    for (int i = 0; i < count; ++i) {
                        String isFree = lockerRoom.getCurrentLockerFree(i);
                        int size = lockerRoom.getCurrentLockerSize(i);
                        int localNumber = lockerRoom.getCurrentLockerNumber(i);
                        System.out.printf("Locker " + localNumber + " (" + size + " l): " + isFree);
                        if (!isFree.equals("free")) {
                            int empty = lockerRoom.getCurrentLockerEmptySpace(i);
                            System.out.printf(", empty " + empty + " l");
                            occupied += 1;
                            occupiedVolume += size;
                            occupiedBagSpace += size - empty;
                        }
                        else { freeVolume += size; }
                        System.out.println();
                    }
                    System.out.printf("Occupied lockers: " + occupied + " of " + count + "%n");
                    System.out.printf("Free volume: " + freeVolume + " l%n");
                    System.out.printf("Occupied volume: " + occupiedVolume + " (bags " + (occupiedBagSpace) + " l, empty " + (occupiedVolume - occupiedBagSpace) + " l)%n");
                    break;
                case "put":
                    if (command.length != 3) {
                        Messages.printError(Messages.commandError);
                        break;
                    }
                    boolean isIntInt;
                    try { Integer.parseInt(command[2]); isIntInt = true ;} catch (NumberFormatException e) {
                        isIntInt = false;
                    }
                    if (!isIntInt) {
                        Messages.printError(Messages.commandError);
                        break;
                    }
                    requestedStudentIndex = -1;
                    found = false;
                    for (int i = 0; i < studentCount; ++i) {
                        if (command[1].equals(student[i].getName())) { requestedStudentIndex = i; found = true; break; }
                    }
                    if (found && student[requestedStudentIndex].getLockerNum() != -1) {
                        Messages.printPersonalizedError(command[1], Messages.alreadyHasError);
                        break;
                    }
                    if (Integer.parseInt(command[2]) < 1 || Integer.parseInt(command[2]) > 100) {
                        Messages.printError(Messages.bagSizeError);
                        break;
                    }
                    student[studentCount] = new Student(command[1], Integer.parseInt(command[2]));
                    lockerRoom.putStudent(student[studentCount]);
                    studentCount += 1;
                    break;
                case "take":
                    if (command.length != 2) {
                        Messages.printError(Messages.commandError);
                        break;
                    }
                    requestedStudentIndex = -1;
                    found = false;
                    for (int i = 0; i < studentCount; ++i) {
                        if (command[1].equals(student[i].getName())) { requestedStudentIndex = i; found = true; break; }
                    }
                    if (found) {
                        lockerRoom.take(student[requestedStudentIndex]);
                        student[requestedStudentIndex] = new Student(null, 0);
                        break;
                    }
                    Messages.printPersonalizedError(command[1], Messages.alienError);
                    break;
                case "where":
                    if (command.length != 2) {
                        Messages.printError(Messages.commandError);
                        break;
                    }
                    requestedStudentIndex = -1;
                    found = false;
                    for (int i = 0; i < studentCount; ++i) {
                        if (command[1].equals(student[i].getName())) { requestedStudentIndex = i; found = true; break; }
                    }
                    if (found && student[requestedStudentIndex].getLockerNum() != -1) {
                        System.out.printf(command[1] + ": locker " + (student[requestedStudentIndex].getLockerNum() + 1) + "%n");
                        break;
                    }
                    Messages.printPersonalizedError(command[1], Messages.alienError);
                    break;
                case "exit":
                    break;
                default:
                    Messages.printError(Messages.commandError);
            }
            command = sc.nextLine().split(" ");
        }
        System.exit(0);
    }
}