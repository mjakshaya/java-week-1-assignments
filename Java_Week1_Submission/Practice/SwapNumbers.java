import java.util.Scanner;

public class SwapNumbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter two integers: ");
        int a = sc.nextInt(), b = sc.nextInt();
        System.out.println("Before swapping: " + a + " " + b);
        a = a + b;
        b = a - b;
        a = a - b;
        System.out.println("After swapping: " + a + " " + b);
        sc.close();
    }
}
