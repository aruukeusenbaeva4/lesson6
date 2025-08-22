public class lesson6_dz {
    public static void main(String[] args) {
        Boss b1 = new Boss(700, 50);

        System.out.println("<-Boss->");
        b1.printInfo();


        Skeleton skeleton1 = new Skeleton(300, 30);
        Skeleton skeleton2 = new Skeleton(250, 25);

        System.out.println("\n<-Skeleton->");
        skeleton1.printInfo();
        System.out.println();
        skeleton2.printInfo();
    }
}
