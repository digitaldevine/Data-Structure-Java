import java.util.*;
public class Factorialrecursion{
    static int factorial(int n){
        if(n==0 || n==1){
            
            return 1;
        }
        else{
            return n*factorial(n-1);
        }
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter number , you want factorial");
        int num=sc.nextInt();
        if(num<0){
            System.out.println("factorial is not for negative number");
        }
        else{
            int result=factorial(num);
            System.out.println("factorial of" +" "+ num +" "+ "is"+" "+result);
        }
        sc.close();

    }
}