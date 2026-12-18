public class LockerRoom {
    private Locker[] lockers;
    private int count;

    LockerRoom(int capacity) {
        if (capacity > 0) {this.count = capacity;}
        else Errors.printError(Errors.capacityError);
        this.lockers = new Locker[this.count];
    }

    public void addLocker(int number, int size) {
        this.lockers[number] = new Locker(number, size);
    }

    public String getCurrentLockerFree(int number) {
        return this.lockers[number].isFree();
    }

    public int getCurrentLockerSize(int number) {
        return this.lockers[number].getSize();
    }
}