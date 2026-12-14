package Functions;
import java.util.*;
public class PrimeInRange {
    public static boolean IsPrime(int n){
        if (n <= 1) {
            return false;
        }
        for (int i = 2; i < n; i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }
    public static void Prime(int n) {
        for (int i = 2; i <= n; i++) {
            if (IsPrime(i)) {
                System.out.println(i);
            }
        }
    }
    public static void main(String args[]) {
        Prime(20);
    }
}