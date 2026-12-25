package Functions;
import java.util.*;
public class LargestDigit {
    public static int findLargest(int num) {
        int max = 0;
        while (num > 0) {
            int digit = num % 10;
            if (digit > max) {
                max = digit;
            }
            num = num / 10;
        }
        return max;
    }
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        System.out.println("Largest Digit: " + findLargest(num));
        sc.close();
    }
}