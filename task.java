
import java.util.Scanner;
public class task{
    static int factorial(int n){
        if (n == 0)
            return 1;
        return n * factorial(n - 1);
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int num, temp, sum = 0, reverse = 0, count = 0;
        int arm = 0, digit;
        System.out.print("Enter a number: ");
        num = sc.nextInt();
        temp = num;
        while (temp > 0){
            digit = temp % 10;
            sum = sum + digit;
            reverse = reverse * 10 + digit;
            count++;
            temp = temp / 10;
        }
        if (num == reverse)
            System.out.println("Palindrome: Yes");
        else
            System.out.println("Palindrome: No");
        
        temp = num;
        while (temp > 0){
            digit = temp % 10;
            arm = arm + (int)Math.pow(digit, count);
            temp = temp / 10;
        }
        if (num == arm)
            System.out.println("Armstrong: Yes");
        else
            System.out.println("Armstrong: No");
        int c = 0;

        for (int i = 1; i <= num; i++){
            if (num % i == 0) {
                c++;
            }
        }
        if (c == 2)
            System.out.println("Prime: Yes");
        else
        System.out.println("Prime: No");
        System.out.println("===== NUMBER ANALYSIS =====");
        System.out.println("Original Number: " + num);
        System.out.println("Sum of Digits: " + sum);
        System.out.println("Reverse Number: " + reverse);
        System.out.println("Digit Count: " + count);
        System.out.println("Factorial of Digit Sum: " + factorial(sum));
        sc.close();
    }
}
