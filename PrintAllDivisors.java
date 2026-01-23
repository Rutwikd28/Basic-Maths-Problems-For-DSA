
import java.util.Scanner;

public class PrintAllDivisors {
        void calc1(int n){
          for(int i = 1; i <= n;i++){
            if(n % i == 0){
                System.out.println(i);
                
            }
          }
        }

    

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        sc.close();

        PrintAllDivisors method = new PrintAllDivisors();
        method.calc1(n);
       
    }
}
