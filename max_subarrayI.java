public class max_subarrayI {
    public static void maxsubarray(int numbers[]){
        int largest=Integer.MIN_VALUE;
        for(int i=0;i<numbers.length;i++){
            for(int j=i;j<numbers.length;j++){
                int sum=0;
                for(int k=i;k<=j;k++){
                    sum=sum+numbers[k];

                }
                System.out.print("Sum: "+sum);
                if(sum>=largest){
                    largest=sum;
                }

                System.out.println();
            }
            System.out.println();
        }
        System.out.println("Max Sum: "+largest);


    }
    public static void main(String args[]){
        int numbers[]={1,-2,6,-1,3};
        maxsubarray(numbers);
    }
}
