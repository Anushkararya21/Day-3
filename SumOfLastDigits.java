import java.util.Scanner;

public class SumOfLastDigits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int b = sc.nextInt();

        int A = Math.abs(a) % 10;
        int B = Math.abs(b) % 10;

        int sum = A + B;

        System.out.println(sum);
    }
}
