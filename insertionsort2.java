public class insertionsort2 {
    public static void main(String[] args) {

        int arr[] = {8, 3, 5, 2, 9, 1};

        int n = arr.length;

        for(int i = 1; i < n; i++) {

            int key = arr[i];
            int j = i - 1;

            while(j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                j = j - 1;
            }

            arr[j + 1] = key;
        }


        System.out.println("Sorted Array:");

        for(int i = 0; i < n; i++) {
            System.out.println(arr[i]);
        }
    }
}