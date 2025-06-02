public class Insertionsort {
    public static void insertionSort(int arr[]) {
        for(int i=1; i<arr.length; i++) {
            int curr = arr[i];  // Store the current element value
            int prev = i-1;
            //finding out the correct pos to insert
            while(prev >=0 && arr[prev] > curr) {  // Compare with curr instead of arr[curr]
                arr[prev+1] = arr[prev];
                prev--;
            }
            //insertion
            arr[prev+1] = curr;  // Insert the stored value
        }
    }
    public static void printarr(int nums[]){
        for (int i = 0; i < nums.length; i++) {
            System.out.print(nums[i]+" ");
        }
    }
    public static void main(String[] args) {

        int arr[]={5,4,1,3,2};


        insertionSort(arr);
        printarr(arr);
        
        
    }
}
