import java.util.*;
public class Palindrome {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter string");
        String str=sc.nextLine();
        String rev="";
        for(int i=str.length()-1; i>=0 ;i--){
            rev=rev + str.charAt(i);
        }
        if(str.equals(rev)){
            System.out.println("given String is Palindrome");
        }
        else{
            System.out.println("given string is not palindrome");
        }
        sc.close();
    }
    
}
