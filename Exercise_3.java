package Lec4;

import java.util.Scanner;
public class Exercise_3
{
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Nhap nam: ");
        int years = scanner.nextInt();
        if((years % 4 == 0 && years % 100 != 0) || (years % 400 == 0))
        {
           System.out.println(years + " la nam nhuan.");
        }
        else
        {
            System.out.println(years + " khong phai nam nhuan.");
        }
    }
}