public class Skeleton extends Boss{
    private int count;
    public Skeleton(int health, int damage) {
        super(health, damage);
    }

    public int getCount() {
        return count;
    }

    public void setCount(int count) {
        this.count= count;
    }

    public void printInfo() {
        super.printInfo();
        System.out.println("Arrow Count: " + count);
    }
}