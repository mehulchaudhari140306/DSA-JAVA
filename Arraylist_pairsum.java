import java.util.ArrayList;

public class Arraylist_pairsum {
    // Brute force approach (commented out)
    /*
    public static boolean pairsum1(ArrayList<Integer> list, int target) {
        for(int i = 0; i < list.size(); i++) {
            for(int j = i + 1; j < list.size(); j++) {
                if(list.get(i) + list.get(j) == target) {
                    return true;
                }
            }
        }
        return false;
    }
    */

    // 2-pointer approach for sorted list
    public static boolean pairsum1(ArrayList<Integer> list, int target) {
        int lp = 0;
        int rp = list.size() - 1;

        while(lp < rp) {
            int sum = list.get(lp) + list.get(rp);
            if(sum == target) {
                return true;
            }
            else if(sum < target) {
                lp++;
            }
            else {
                rp--;
            }
        }
        return false;
    }

    // 2-pointer approach for rotated sorted list
    public static boolean pairsum2(ArrayList<Integer> list, int target) {
        int bp = -1;
        int n = list.size();

        // Find the breaking point (pivot)
        for(int i = 0; i < n ; i++) {
            if(list.get(i) > list.get(i + 1)) {
                bp = i;
                break;
            }
        }

        int lp = bp + 1;  // Smallest element
        int rp = bp;      // Largest element

        while(lp != rp) {
            int sum = list.get(lp) + list.get(rp);
            
            if(sum == target) {
                return true;
            }
            else if(sum < target) {
                lp = (lp + 1) % n;      // Move lp forward with wrap-around
            }
            else {
                rp = (n + rp - 1) % n;  // Move rp backward with wrap-around
            }
        }
        return false;
    }

    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(7);
        list.add(8);
        list.add(3);
        list.add(4);
        list.add(5);
        list.add(6);
        
        System.out.println(pairsum2(list, 20));  // true
    }
}