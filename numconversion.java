public class numconversion {
    public static int binarytodecimal(int num){
        int pow=0;
        int decimal=0;
        while(num>0){
            int rem=num%10;
            decimal=decimal+rem*(int)Math.pow(2, pow);
            pow++;
            num=num/10;
        }
        return decimal;

    }

    public static int decimaltobinary(int num){
        int binary = 0;
        int pow = 0;

        while (num > 0) {
            int rem = num % 2;
            binary = binary + rem * (int) Math.pow(10, pow);
            pow++;
            num = num / 2;
        }
        return binary;

    }
    public static void main(String[] args) {
        System.out.println(binarytodecimal(101));
        System.out.println(decimaltobinary(7));
        
    }
}
