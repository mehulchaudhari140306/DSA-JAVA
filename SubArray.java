public class SubArray {
    public static void printsubarray(int numbers[]){
        int largest=Integer.MIN_VALUE;
        int smallest=Integer.MAX_VALUE;
        for(int i=0;i<numbers.length;i++){
            for(int j=i;j<numbers.length;j++){
                int sum=0;
                for(int k=i;k<=j;k++){
                    System.out.print(numbers[k]+" ");
                    sum=sum+numbers[k];

                }
                System.out.print("Sum: "+sum);
                if(sum>=largest){
                    largest=sum;
                }
                if(sum<smallest){
                    smallest=sum;
                }
                System.out.println();
            }
            System.out.println();
        }
        System.out.println("Max Sum: "+largest);
        System.out.println("Min Sum: "+smallest);

    }
    public static void main(String args[]){
        int numbers[]={1,2,3,4,5,6,7};
        printsubarray(numbers);
    }
}

