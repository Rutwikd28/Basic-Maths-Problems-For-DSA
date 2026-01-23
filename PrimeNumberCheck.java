
import java.util.Scanner;

public class PrimeNumberCheck {
        void calc1(int n){
           int cnt = 0;
          for(int i = 1; i*i <= n;i++){
            if(n % i == 0){
                cnt++;
                if((n/i) != i)
                cnt++;
            }
        }   
          if(cnt == 2){
            System.out.println("Prime Number");
          }else{
            System.out.println("Not a Prime Number");
          }
        }

    

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        sc.close();

        PrimeNumberCheck method = new PrimeNumberCheck();
        method.calc1(n);
       
    }
}
