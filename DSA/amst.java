import java.util.Scanner;
public class amst {
    public static void ams(int num){
        int a = num;
        int z =0;
        int n = String.valueOf(a).length();

        if(a<0){
             System.out.print("false");
             return;
        }

        while(a>0){
            int b=a%10;
            z += (int)Math.pow(b,n);
            a/=10;
        }
        System.out.println(num == z);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        ams(a);
    }
}
