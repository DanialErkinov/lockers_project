public class Locker {
    private int number;
    private int size;
    private Student owner;
    private boolean isFree = true;

    public Locker(int number, int size) {
        this.number = number;
        if (size >= 1 && size <= 100) {this.size = size;}
        else { Messages.printError(Messages.sizeError()); Messages.causeCrash();}
    }

    public void putStudent(Student student) {
        if (student.getBagSize() <= this.size && this.isFree) {
            this.owner = student;
            this.isFree = false;
        }
    }
    public void take() {
        if (!this.isFree) {
            this.isFree = true;
            this.owner = null;
        }
    }

    public String isFree() { return (this.isFree) ? "free" : this.owner.getName() + ", bag " + this.owner.getBagSize() + " l"; }

    public int getNumber() { return number; }

    public int getSize() { return size; }

    public int getEmptySpace() { return this.size - this.owner.getBagSize(); }
}
