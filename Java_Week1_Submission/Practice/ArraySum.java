import java.util.Scanner;

public class ArraySum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter array size: ");

        int n = sc.nextInt();
        if (n < 0) {
            System.out.println("Invalid size.");
            sc.close();
            return;
        }

        int[] a = new int[n];
        long sum = 0;
        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
            sum += a[i];
        }

        System.out.println("Sum: " + sum);
        sc.close();
    }
}
