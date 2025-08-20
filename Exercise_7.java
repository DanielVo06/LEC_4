package Lec4;

import java.util.Scanner;

public class Exercise_7 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Nhap so thu nhat: ");
        int num1 = scanner.nextInt();
        System.out.println("Nhap so thu hai: ");
        int num2 = scanner.nextInt();
        System.out.println("Nhap so thu ba: ");
        int num3 = scanner.nextInt();

        int maxNumber;
        if (num1 > num2 && num1 > num3) 
        {
            maxNumber = num1;
        }
        else if (num2 > num1 && num2 > num3)
        {
            maxNumber = num2;
        }
        else
        {
            maxNumber = num3;
        }
        System.out.println("So lon nhat la: " + maxNumber);
    }
}
