package Functions;
import java.util.*;
public class CountDigit {
    public static int count(int n){
        int count = 0;
        while(n > 0){
            count++;
            n /= 10;
        }
        return count;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        int result = count(n);
        System.out.println("Number of digits in " + n + " is: " + result);
    }
}
