public class Student {
    private String name;
    private int bagSize;
    private int lockerNum = -1;

    public Student(String name, int bagSize) {
        this.name = name;
        this.bagSize = bagSize;
    }

    public void setBagSize(int bagSize) {
        this.bagSize = bagSize;
    }

    public String getName() {
        return this.name;
    }

    public int getBagSize() {
        return this.bagSize;
    }

    public int getLockerNum() {
        return this.lockerNum;
    }

    public void setLockerNum(int lockerNum) {
        this.lockerNum = lockerNum;
    }
}
