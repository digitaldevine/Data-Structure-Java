public class Selectionsort {
    public static void main(String[] args) {
        int[] arr = { 5, 4, 3, 2, 1 };
        for (int i = 0; i < arr.length - 1; i++) {
            int midindex = i;
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[j] < arr[midindex]) {
                    midindex = j;
                }

            }
            int temp = arr[i];
            arr[i] = arr[midindex];
            arr[midindex] = temp;
        }
        for (int num : arr) {
            System.out.println(num + " ");

        }

    }
}
