package Functions;
import java.util.*;
public class PerfectNumber {
    public static boolean checkPerfect(int num) {
        int sum = 0;
        for (int i = 1; i < num; i++) {
            if (num % i == 0) {
                sum = sum + i;
            }
        }
        return sum == num;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        if (num > 0 && checkPerfect(num)) {
            System.out.println(num + " is a Perfect Number");
        }
        else {
            System.out.println(num + " is Not a Perfect Number");
        }
        sc.close();
    }
}
