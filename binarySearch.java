public class binarySearch {
    public static void main(String[] args) {

        int arr[] = {1,6,7,99,100,108};
        int key = 1;

        int low = 0;
        int high = arr.length-1;

        while(low<=high){

            int mid = (low+high)/2;

            if(arr[mid]==key){
                System.out.println("Element "+key +"  found at index "+mid);
                break;
            }

            else if(arr[mid]<key){
                low = mid+1;
            }

            else{
                high = mid-1;
            }

        }

    }
}