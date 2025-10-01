package Problem3;

public class Problem3 {
    public static int doIt(int n) {
        if (n == 0) return 1;
        else if (n == 1) return 1;
        else if (n == 2) return 2;
        else return doIt(n - 1) + doIt(n - 2) - doIt(n - 3);
    }

    public static void main(String[] args) {
        System.out.println("doIt(1) = " + doIt(1));
        System.out.println("doIt(3) = " + doIt(3));
        System.out.println("doIt(6) = " + doIt(6));
    }
}
