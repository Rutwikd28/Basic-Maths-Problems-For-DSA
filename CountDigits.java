
import java.util.Scanner;

public class CountDigits {
        void calc1(int n){
            // Using simple maths
          int cnt = 0;
            while(n > 0){
                cnt = cnt + 1;
                n = n/10;
            }

            // Using log method
    /*     int cnt =(int) (log10(n) + 1);
            System.out.println(cnt);
            */
        }

    

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        sc.close();

        CountDigits method = new CountDigits();
        method.calc1(n);
       
    }
}
