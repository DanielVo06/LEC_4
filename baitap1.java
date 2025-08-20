package Lec4;

public class baitap1 {

    public static  int maxNumber(int a, int b) {
        if (a > b) {
            return a;
        } else {
            return b;
        }
    }
    public static int minNumber(int a, int b)
    {
        if(a < b)
        {
            return a;
        }
        else
        {
            return b;
        }
    }

    public static void main(String[] args) {
        int a = 12;
        int b = 25;
        {
            int max = maxNumber(a, b);
            {
                System.out.println("So lon nhat la: " + max);
            }
            int min = minNumber(a, b);
            {
                System.out.println("So nho nhat la: " + min);
            }
        }
}
}
