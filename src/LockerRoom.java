public class LockerRoom {
    private Locker[] lockers;
    private int count;

    LockerRoom(int capacity) {
        if (capacity > 0) {this.count = capacity;}
        else {
            Messages.printError(Messages.capacityError); Messages.causeCrash();}
        this.lockers = new Locker[this.count];
    }

    public void putStudent(Student student) {
//        if (student.getLockerNum() != -1) {Messages.printPersonalizedError(student.getName(), Messages.alreadyHasError); return;}
        int chosenLocker = 0;
        boolean wasChosen = false;
        for (int i = 0; i < this.count; ++i) {
             if (this.lockers[i].isFree().equals("free") && (this.lockers[i].getSize() >= student.getBagSize())) {
                 if (wasChosen && (this.lockers[i].getSize() < this.lockers[chosenLocker].getSize())) {
                     chosenLocker = i;
                 }
                 if (!wasChosen) {
                     chosenLocker = i;
                     wasChosen = true;
                 }
             }
        }
        if (!wasChosen) { Messages.printPersonalizedError(student.getName(), Messages.noFitError); return; }
        lockers[chosenLocker].putStudent(student);
        student.setLockerNum(chosenLocker);
        String localMessage = (student.getName() + " -> locker " + lockers[chosenLocker].getNumber() + " (" + lockers[chosenLocker].getSize() + " l)");
        System.out.println(localMessage);
    }

    public void take(Student name) {
        if (name.getLockerNum() == -1) {Messages.printPersonalizedError(name.getName(), Messages.noLockerError); return; }
        lockers[name.getLockerNum()].take();
        Messages.printTakeMessage(name.getName(), Messages.takeMessage, name.getLockerNum() + 1);
        name.setLockerNum(-1);
    }

    public void addLocker(int number, int size) {
        this.lockers[number] = new Locker((number + 1), size);
    }

    public String getCurrentLockerFree(int number) {
        return this.lockers[number].isFree();
    }

    public int getCurrentLockerSize(int number) {
        return this.lockers[number].getSize();
    }

    public int getCurrentLockerNumber(int number) {
        return this.lockers[number].getNumber();
    }
}