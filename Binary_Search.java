public class Binary_Search {
    public static int bsearch(int numbers[],int key){
        int start=0,end=numbers.length-1;

        while(start<=end){
            int mid=(start+end)/2;
            if (numbers[mid]<key){
                start=mid+1;
            }else if(numbers[mid]>key){
                end=mid-1;
            }else{
                return mid;

            }

        }

        return -1;
    }
    public static void main(String[] args) {
        int numbers[]={1,2,3,4,5,6,7,8,9,10};



        System.out.println("Key is found at position "+bsearch(numbers,8));
        
    }
}
