import java.util.*;
public class SmallestLargest {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter array");
        int num=sc.nextInt();
        int[]arr=new int[num];
        for(int i=0; i<num ;i++){
            arr[i]=sc.nextInt();
        }
        int smallest=arr[0];
        int largest=arr[0];
        for(int i=0; i<num; i++){
            if(arr[i]<smallest){
                smallest=arr[i];
            }
            if(arr[i]>largest){
                largest=arr[i];
            }
        }
        System.out.println("print smallest array"+" "+ smallest);
        System.out.println("print largest array"+" "+ largest);
        sc.close();
    }
    
}
