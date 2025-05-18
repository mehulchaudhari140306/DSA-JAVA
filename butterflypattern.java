public class butterflypattern{
    public static void butterfly(int n){
        //first half
        for(int i=1;i<=n;i++){
            //first star part
            for(int j=1;j<=i;j++){
                System.out.print("* ");
            }
            //space part
            for (int j = 1; j <=2*(n-i); j++) 
            {
                System.out.print("  ");
                
            }
            //second star part
            for(int j=1;j<=i;j++){
                System.out.print("* ");
            }
            System.out.println();

        }

        //2nd half
        for (int i = n; i>=0; i--) {
            //first star part
            for(int j=1;j<=i;j++){
                System.out.print("* ");
            }
            //space part
            for (int j = 1; j <=2*(n-i); j++) 
            {
                System.out.print("  ");
                
            }
            //second star part
            for(int j=1;j<=i;j++){
                System.out.print("* ");
            }
            System.out.println();

            
        }

    }


    public static void main(String[] args) {
        butterfly(5);
    }
}



