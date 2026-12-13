package Functions;
import java.util.*;
public class Palindrome {

    public static boolean isPalindrome(int num) {
        if (num < 0) {
            return false;
        }

        int originalNumber = num;
        int reverse = 0;
        while (num > 0) {
            int digit = num % 10;
            reverse = reverse * 10 + digit;
            num = num / 10;
        }
        return originalNumber == reverse;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = sc.nextInt();

        if (isPalindrome(number)) {
            System.out.println(number + " is a Palindrome Number");
        } else {
            System.out.println(number + " is Not a Palindrome Number");
        }
        sc.close();
    }
}