
import java.util.Scanner;

public class ArmStrongNum {
        void calc1(int n){
          int sum = 0;
          int dup = n;
          while(n > 0){
            int ld = n % 10;
            sum = sum + (ld*ld*ld);
            n = n/10;
            
          }
          if(dup == sum){
            System.out.println("Armstrong Number");
          }else{
            System.out.println("Not an Armstrong Number");
          }
        }

    

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        sc.close();

        ArmStrongNum method = new ArmStrongNum();
        method.calc1(n);
       
    }
}
