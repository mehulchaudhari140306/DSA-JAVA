public class maxsubarrayIII {
    public static void kadane(int numbers[]){
        int cs=0;
        int ms=Integer.MIN_VALUE;

        for(int i=0;i<numbers.length;i++){
            cs=cs+numbers[i];
            if (cs<0){
                cs=0;
            }
            ms=Math.max(cs, ms);
        }

        System.out.println("The Max Sum: "+ms);

    }
    public static void main(String[] args) {
        int numbers[]={-2,-3,4,-1,-2,1,5,-3};
        kadane(numbers);
    }
}

// public class maxsubarrayIII {
//     public static void kadane(int numbers[]){
//         int cs = numbers[0];               // start with first element
//         int ms = numbers[0];               // max sum is at least the first element

//         for (int i = 1; i < numbers.length; i++) {
//             cs = Math.max(numbers[i], cs + numbers[i]);
//             ms = Math.max(ms, cs);
//         }

//         System.out.println("The Max Sum: " + ms);
//     }

//     public static void main(String[] args) {
//         int numbers[] = {-2, -3, 4, -1, -2, 1, 5, -3};
//         kadane(numbers);  // this will output 7

//         int numbers2[] = {-5, -2, -7, -3};
//         kadane(numbers2);  // this will output -2
//     }
// }
