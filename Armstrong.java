import java.util.Scanner;

public class Armstrong{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        int temp = n;
        int digits = String.valueOf(n).length();
        long sum = 0;

        if (n >= 0) {
            do {
                int digit = temp % 10;
                sum += (long) Math.pow(digit, digits);
                temp /= 10;
            } while (temp > 0);
        }

        if (n >= 0 && sum == n)
            System.out.println("Armstrong number");
        else
            System.out.println("Not an Armstrong number");

        sc.close();
    }
}