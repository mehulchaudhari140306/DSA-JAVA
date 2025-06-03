public class recursionbasics2 {
    public static int tilingprblm(int n)//2 x n (floor size)
    {
        if(n==0 || n==1){
            return 1;
        }

        //vertical choice
        int fnm1=tilingprblm(n-1);
        //horizontal choice
        int fnm2=tilingprblm(n-2);

        int totalways=fnm1+fnm2;

        return totalways;

    }

    public static void removeduplicates(String str,int idx,StringBuilder newstr,boolean map[]){
        if(idx==str.length()){
            System.out.println(newstr);
            return;
        }

        //work

        char currchar=str.charAt(idx);

        if(map[currchar-'a']==true){
            //duplicate
            removeduplicates(str, idx+1, newstr, map);
        }
        else{
            map[currchar-'a']=true;
            removeduplicates(str, idx+1, newstr.append(currchar), map);

        }
    }

    public static int friendpairing(int n){
        if(n==1||n==2){
            return n;
        }
        //choice
        //single
        int fnm1=friendpairing(n-1);
        //pair
        int fnm2=friendpairing(n-2);

        int pair=(n-1)*fnm2;

        return fnm1+pair;
    }

    public static void binarystring(int n,int lastplace,String str){
        if(n==0){
            System.out.println(str);
            return;
        }
        binarystring(n-1, 0, str+"0");
        if (lastplace==0){
            binarystring(n-1, 1, str+"1");
        }
    }

    public static void main(String[] args) {
       // System.out.println(tilingprblm(3));

    //    String str="meehuuullll";
    //    removeduplicates(str, 0, new StringBuilder(""), new boolean[26]);

        // System.out.println(friendpairing(3));

        binarystring(4, 0, new String(""));


        
    }
}
