public class trap_rainwater {
    public static void trapwater(int height[]){
        int n=height.length;
        //calculate left max array
        int leftmax[]=new int[n];
        leftmax[0]=height[0];
        for(int i=1;i<n;i++){
            leftmax[i]=Math.max(height[i], leftmax[i-1]);
        }

        //calculate right max array
        int rightmax[]=new int[n];
        rightmax[n-1]=height[n-1];
        for (int i = n-2; i >= 0; i--) {
            rightmax[i]=Math.max(height[i], rightmax[i+1]);
            
        }
        //loop
        int trappedwater=0;
        for (int i = 0; i < n; i++) {
            //waterlevel=min(left,right)
            int waterlevel=Math.min(rightmax[i], leftmax[i]);

            //trappedwater=waterlevel-height
            trappedwater+=waterlevel-height[i];      
        }

        System.out.println(trappedwater);


    }
    public static void main(String[] args) {
        // int height[]={4,2,0,6,3,2,5};
        // int height[]={1,2,3,4,5,6,7,8};
        int height[]={8,7,6,5,4,3,2,1,0};
        trapwater(height);
    }
}
