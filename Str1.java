import java.util.*;
public class Str1 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter first string");
        String str=sc.nextLine();
        System.out.println(str.length());
        String str2=sc.nextLine();
        System.out.println(str.concat(str2));
        String result=str +" "+ str2;
        System.out.println("concat string using + sighn "+" " +result);
        System.out.println(str.equals(str2));
        sc.close();
    }
    
}
