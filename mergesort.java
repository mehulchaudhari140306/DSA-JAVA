

public class mergesort {
    public static void mergesorting(int arr[],int si,int ei){
        if(si>=ei){
            return;
        }

        int mid=si+(ei-si)/2;//(si+ei)/2

        mergesorting(arr, si, mid);
        mergesorting(arr, mid+1, ei);
        merge(arr, mid, si, ei);

    }

    public static void merge(int arr[],int mid,int si,int ei){
        int temp[]=new int[ei-si+1];
        int i=si;//iterator for left part
        int j=mid+1;//iterator for right part
        int k=0;//iterator for temp array

        while(i<=mid && j<=ei){
            if(arr[i]<arr[j]){
                temp[k]=arr[i];
                i++;
            }
            else{
                temp[k]=arr[j];;
                j++;
            }
            k++;
        }

        //left part
        while(i<=mid){
            temp[k++]=arr[i++];
        }

        //reight part
        while(j<=ei){
            temp[k++]=arr[j++];
        }

        //copy temp to original array
        for(k=0,i=si;k<temp.length;k++,i++){
            arr[i]=temp[k];
        }

    }

    public static void printarr(int nums[]){
        for (int i = 0; i < nums.length; i++) {
            System.out.print(nums[i]+" ");
        }
    }

    public static void main(String[] args) {

        int arr[]={5,4,1,3,2,-9,56};


        mergesorting(arr,0,arr.length-1);
        printarr(arr);
        

    }
}
