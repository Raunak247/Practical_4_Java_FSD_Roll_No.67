public class linearsearch {
    public static void main(String[] args) {

        int arr[] = {99,7,6,1,100,108};
        int key = 1;

        for(int i=0;i<arr.length;i++){
            if(arr[i]==key){
                System.out.println("Element "+key+"  found at index "+i);
                break;
            }
        }

    }
}