

public class printrecursivenumbers {

    public static void decno(int n){
        if(n==1){
            System.out.println(n+" ");
            return;
        }
        System.out.print(n+" ");
        decno(n-1);
    }

    public static void incno(int n){
        if(n==1){
            System.out.print(n+" ");
            return;
        }
        incno(n-1);
        System.out.print(n+" ");

    }

    public static int factorial(int n){
        if(n==0){
            return 1;
        }

        int fac=n*factorial(n-1);
        return fac;

    }

    public static int recsum(int n) {
        if (n == 1) {
            return 1;
        }
        int snm1=recsum(n-1);
        int sn=n+snm1;
        return sn;
    }

    public static int fibonacci(int n){
        if(n==0 || n==1){
            return 1;
        }

        int fnm1=fibonacci(n-1);
        int fnm2=fibonacci(n-2);

        int fn=fnm1+fnm2;

        return fn;
    }

    public static boolean issorted(int arr[],int i){
        if(i==arr.length-1){
            return true;
        }

        if(arr[i]>arr[i+1]){
            return false;
        }

        return issorted(arr, i+1);

    }


    public static int firstocc(int arr[],int key,int i){
        if(i==arr.length){
            return -1;
        }
        if (arr[i]==key){
            return i;
        }

        return firstocc(arr, key, i+1);
    }

    public static int lastOccurrence(int arr[], int key, int i) {
        // Base case: If reached end of array
        if (i == arr.length) {
            return -1;
        }

        // Recursive call
        int isFound = lastOccurrence(arr, key, i + 1);

        // If not found in the rest and current element matches key
        if (isFound == -1 && arr[i] == key) {
            return i;
        }

        // Return the index found in further calls
        return isFound;
    }

    public static int power(int x,int n){
        if(n==0){
            return 1;
        }

        return x*power(x,n-1);

    }

    public static int optimizedpower(int x, int n) {
        if (n == 0) {
            return 1;
        }

        int halfPower = optimizedpower(x, n / 2);
        int halfPowerSq = halfPower * halfPower;

        if (n % 2 != 0) {
            halfPowerSq = x * halfPowerSq;
        }
        return halfPowerSq;
    }

    public static void main(String[] args) {
        //decno(100);
        //incno(10);
        //System.out.println(factorial(4));
        // System.out.println(recsum(10));
        //System.out.println(fibonacci(8));
        // int arr[]={1,2,3,4,5,6,7,8,9};
        // //System.out.println(issorted(arr, 0));
        // System.out.println(firstocc(arr, 4, 1));

        // int arr[] = {3, 5, 2, 5, 6, 5, 7};
        // int key = 5;
        // int result = lastOccurrence(arr, key, 0);
        // System.out.println("Last occurrence of " + key + " is at index: " + result);

        System.out.println(optimizedpower(2, 10));
        
    }
}
