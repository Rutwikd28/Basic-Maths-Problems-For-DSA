
import java.util.Scanner;

public class CheckPalindrome {
        void calc1(int n){
          int revPalNum = 0;
          int dup = n;
          while(n > 0){
            int ld = n % 10;
            revPalNum = (revPalNum * 10) + ld;
            n = n/10;

            
          }
          if(dup == revPalNum){
            System.out.println("Palindrome");
          }else{
            System.out.println("Not a Palindrome");
          }
        }

    

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        sc.close();

        CheckPalindrome method = new CheckPalindrome();
        method.calc1(n);
       
    }
}
