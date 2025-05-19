public class Diamondpattern {
    public static void diamond(int n){
        //1st half
        for (int i = 1; i <=n; i++) {
            //space part
            for (int j = 1; j <= (n-i); j++) {
                System.out.print("  ");
                
            }
            //star part
            for (int j = 1; j <=(2*i-1); j++) {
                System.out.print("* ");
                
            }
            System.out.println();
            
        }
        //2nd half
        for (int i = n; i >=0; i--) {
            //space part
            for (int j = 1; j <= (n-i); j++) {
                System.out.print("  ");
                
            }
            //star part
            for (int j = 1; j <=(2*i-1); j++) {
                System.out.print("* ");
                
            }
            System.out.println();
            
        }

    }

    public static void main(String[] args) {
        diamond(4);
        
    }
}
