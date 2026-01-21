
import java.util.Scanner;

public class ReverseNum {
        void calc1(int n){
          int revNum = 0;
          while(n > 0){
            int ld = n % 10;
            revNum = (revNum * 10) + ld;
            n = n/10;
          }
          System.out.println(revNum);
        }

    

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        sc.close();

        ReverseNum method = new ReverseNum();
        method.calc1(n);
       
    }
}
