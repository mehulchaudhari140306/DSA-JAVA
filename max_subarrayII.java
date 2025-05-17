public class max_subarrayII {
    public static void maxsubarray(int numbers[]){
        int currsum=0;  
        int largest=Integer.MIN_VALUE;
        int prefix[]=new int[numbers.length];

        prefix[0]=numbers[0];
        //calculate prefix array
        for (int i=1;i<numbers.length;i++){
            prefix[i]=prefix[i-1]+numbers[i];
        }
        //i=start and j=end
        for(int i=0;i<numbers.length;i++){
            for(int j=i;j<numbers.length;j++){
                currsum=i==0?prefix[j]:prefix[j]-prefix[i-1];
                if(currsum>=largest){
                    largest=currsum;
                }

 
            }

        }
        System.out.println("Max Sum: "+largest);


    }
    public static void main(String args[]){
        int numbers[]={1,-2,6,-1,3};
        maxsubarray(numbers);
    }
}
