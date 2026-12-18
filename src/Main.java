import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int count = sc.nextInt();
        LockerRoom lockerRoom = new LockerRoom(count);
        for (int i = 0; i < count; i++) {
            int size = sc.nextInt();
            lockerRoom.addLocker(i, size);
        }
        for (int i = 0; i < count; ++i) {
            String isFree = lockerRoom.getCurrentLockerFree(i);
            int size = lockerRoom.getCurrentLockerSize(i);
            System.out.printf("Locker " + (i + 1) + " (" + size + " l) : " + isFree + "%n");
        }
    }
}