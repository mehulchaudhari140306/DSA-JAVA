public class invertedtripattern {
    public static void inverted_pyramid_pattern(int row,int col){
        //outer loop
        for (int i = 1; i <=row; i++) {
            //space
            for (int j = 1; j <= col-i; j++) {
                System.out.print("  ");

                
            }
            //star
            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
                
            }
            System.out.println();

            
        }

    }
    public static void main(String[] args) {
        inverted_pyramid_pattern(4, 4);
        
    }
}
