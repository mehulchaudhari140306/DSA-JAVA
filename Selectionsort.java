

public class Selectionsort {
    public static void selectionsorting(int num[]){

        for (int i = 0; i < num.length-1; i++) {
             int minpos=i;

             for (int j = i+1; j < num.length; j++) {
                if (num[minpos]>num[j]) {
                    minpos=j;
                    
                }               
             }

            //swap
            int temp=num[minpos];
            num[minpos]=num[i];
            num[i]=temp;

            
        }

    }

    public static void printarr(int nums[]){
        for (int i = 0; i < nums.length; i++) {
            System.out.print(nums[i]+" ");
        }
    }
    public static void main(String[] args) {
        int nums[]={5,4,1,3,2};
        //int nums[]={1,2,3,4,5};
        selectionsorting(nums);
        printarr(nums);
        
    }
}
