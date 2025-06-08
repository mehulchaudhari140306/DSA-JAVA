public class backtracking{

    public static void changearr(int arr[],int i, int val){
        //base case
        if(i==arr.length){
            printarr(arr);
            return;
        }
        arr[i]=val;
        changearr(arr, i+1, val+1);
        arr[i]=arr[i]-2;
    }

    public static void printarr(int arr[]){
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]+", ");
        }
        System.out.println("");
    }

    public static void findsubsets(String str,String ans,int i){
        //base case
        if(i==str.length()){
            if(ans.length()==0){
                System.out.println("null");
            }else{
                System.out.println(ans);
            
            }
            return;

        }

        //yes choice
        findsubsets(str, ans+str.charAt(i), i+1);

        //no choice
        findsubsets(str, ans, i+1);
    }

    public static void findsubsets(String str, StringBuilder ans, int i) {
        // base case
        if (i == str.length()) {
            if (ans.length() == 0) {
                System.out.println("null");
            } else {
                System.out.println(ans.toString());
            }
            return;
        }

        // yes choice → include str.charAt(i)
        ans.append(str.charAt(i));
        findsubsets(str, ans, i + 1);

        // backtrack
        ans.deleteCharAt(ans.length() - 1);

        // no choice → exclude str.charAt(i)
        findsubsets(str, ans, i + 1);
    }


    public static void main(String[] args) {

        // int arr[]=new int[5];


        // changearr(arr, 0, 1);
        // printarr(arr);

        String str="abc";
        // String ans="";
        // findsubsets(str, ans, 0);

        StringBuilder ans = new StringBuilder();
        findsubsets(str, ans, 0);
        

    }
}
