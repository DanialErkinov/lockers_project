public class Locker {
    private int number;
    private int size;
    private boolean isFree = true;

    public Locker(int number, int size) {
        this.number = number;
        if (size >= 1 && size <= 100) {this.size = size;}
        else Errors.printError(Errors.sizeError);
    }

    public String isFree() {
        return (this.isFree) ? "free" : "not free";
    }

    public int getNumber() {
        return number;
    }

    public int getSize() {
        return size;
    }

    public void setNumber(int number) {this.number = number;}

    public void setSize(int size) {this.size = size;}
}
