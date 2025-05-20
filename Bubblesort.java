public class Bubblesort {

    public static void bubblesorting(int nums[]){

        for (int i = 0; i < nums.length-1; i++) {
            int swap=0;
            for (int j = 0; j < nums.length-1-i; j++) {
                if(nums[j]>nums[j+1]){
                    //swap
                    int temp=nums[j];
                    nums[j]=nums[j+1];
                    nums[j+1]=temp;
                    swap++;

                }
                
            }
            if(swap==0){
                break;
            }
            
        }

    }

    public static void printarr(int nums[]){
        for (int i = 0; i < nums.length; i++) {
            System.out.print(nums[i]+" ");
        }
    }

    public static void main(String[] args) {
        // int nums[]={5,4,1,3,2};
        int nums[]={1,2,3,4,5};
        bubblesorting(nums);
        printarr(nums);
    }
}
