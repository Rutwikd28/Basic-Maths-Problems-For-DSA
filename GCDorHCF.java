
import java.util.Scanner;

public class GCDorHCF {
        void calc1(int a, int b){
           while(a > 0 && b > 0){
            if(a > b ){
                a = a % b;
            }else{
                b = b % a;
            }
           }
            if(a == 0) System.out.println(b);
            else System.out.println(a);
        }

    

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter First number: ");
        int a = sc.nextInt();
        System.out.print("Enter Second Number:");
        int b = sc.nextInt();
        sc.close();

        GCDorHCF method = new GCDorHCF();
        method.calc1(a,b);
       
    }
}
