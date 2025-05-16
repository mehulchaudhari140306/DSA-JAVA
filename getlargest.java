public class getlargest {
    public static int largest(int numbers[]){
        int largest=Integer.MIN_VALUE;

        for(int i=0;i<numbers.length;i++){
            if(numbers[i]>largest){
                largest=numbers[i];
            }
        }
        return largest;
    }
    public static void main(String[] args) {
        int number[]={1,2,3,4,5,77,54,32,85,94,26,0,-98};
        System.out.println("The largest Number in the Array is "+largest(number));

    }
}
