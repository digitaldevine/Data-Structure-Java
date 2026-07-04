public class Fabonacci {

    static int fab(int n){
        if(n==0 || n==1){
            return n;
        }
       return fab(n-1) + fab(n-2);
       
       
    }
    public static void main(String[] args) {
        int num=7;
        System.out.println(fab(num) + " <->");
        
    }
}
