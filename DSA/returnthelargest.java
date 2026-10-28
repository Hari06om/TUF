
import java.util.Scanner;

public class returnthelargest {
    public static void larg(int n){
        int a =0;
        while(n>0){
            int z = n%10;
            if(z>a){
                a=z;
            }
            n=n/10;
        }
        System.out.println(a);
    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        larg(a);
    }
}
