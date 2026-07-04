public class Searching{
    public static void main(String[] args) {
        int[]arr={2,3,4,5,6};
        int search=3;
        int position=-1;
        for(int i=0;i<arr.length; i++){
            position=i;
            if(search==arr[i]){
               System.out.println("found searching value in index "+ position);
            }
        }

    }
}