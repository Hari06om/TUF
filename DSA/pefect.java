import java.util.Scanner;

public class pefect {

    public static void num(int a){

        int z = 0;
        for(int i =1;i<a;i++){
            if(a%i==0){
                z+=i;
            }
            else{
                i++;
            }
        }
        if(z==a){
            System.out.println("True");
        }else{
            System.out.println("False");
        }
    }

    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        num(a);
    }
}
