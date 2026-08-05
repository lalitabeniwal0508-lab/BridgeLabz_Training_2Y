package Array;

public class Armstrong_Number {
    public static int Count(int n){
        int Count=0;
        while(n>0){
            Count++;
            n=n/10;
        }
        return Count;
    }
    public static boolean IsArmstrong(int n) {
        int original = n;
        int sum = 0;
        int d = Count(n);
        while (n > 0) {
            int rem = n % 10;
            sum = (int)(sum+Math.pow(rem, d));
            n = n / 10;
        }
        if (sum == original) {
            return true;
        } else {
            return false;
        }
    }
        public static void main(String args[]){
            int n=153;
            System.out.println(IsArmstrong(n));

    }
}
