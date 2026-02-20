public class BinarySearch2 {
    public static void main(String[] args) {

        int arr[] = {1, 3, 5, 7, 9, 11};

        int key = 7;

        int low = 0;
        int high = arr.length - 1;

        while(low <= high) {

            int mid = (low + high) / 2;

            if(arr[mid] == key) {

                System.out.println("Element found at index " + mid);
                break;

            }
            else if(arr[mid] < key) {

                low = mid + 1;

            }
            else {

                high = mid - 1;

            }
        }

    }
}