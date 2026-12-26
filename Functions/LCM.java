package Functions;
import java.util.*;
public class LCM {
    public static int findLCM(int a, int b){
        int max = Math.max(a,b);
        while(true){
            if (max % a == 0 && max % b == 0){
                return max;
            }
            max++;
        }
    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter first number:");
        int a = sc.nextInt();
        System.out.println("Enter second number:");
        int b = sc.nextInt();

        System.out.println("LCM is : " + findLCM(a,b));
    }
}