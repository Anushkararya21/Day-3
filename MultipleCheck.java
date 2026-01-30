import java.util.Scanner;

public class MultipleCheck {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();
        int M = sc.nextInt();

        if (N % M == 0) {
            System.out.println("Exact Multiple");
        } else {
            System.out.println("Not Exact Multiple");
        }
    }
}
