import java.util.Scanner;

public class fac {
    public static int facl(int n ){
        int fact =1;

        if(n==0){
            return 0;
        }

        while(n>0){
            fact = fact *n;
            n--;
        }
        return fact ;
    } 
    public static void main(String args[]){
        Scanner sc  = new Scanner(System.in);
        int a = sc.nextInt();
        System.out.println(facl(a));
        
    }
}
