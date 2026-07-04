public class Binarysearch {

    public static void main(String[] args) {

        int[] arr = {1,2,3,4,5,6,7};

        int search = 6;

        int low = 0;
        int high = arr.length - 1;

        while (low <= high) {

            int mid = (low + high) / 2;

            if (search == arr[mid]) {
                System.out.println("Search value found at index " + mid);
                break;
            }

            else if (search < arr[mid]) {
                high = mid - 1;
            }

            else {
                low = mid + 1;
            }
        }
    }
}