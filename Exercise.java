package Lec4;

import java.util.Scanner;
public class Exercise
{
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhap n: ");
        int n = scanner.nextInt();
        switch(n)
        {
            case 5 -> System.out.print("Five \n");
            case 4 -> System.out.print("four \n");
            case 3 -> System.out.print("Three \n");
            case 2 -> System.out.print("Two \n");
            case 1 -> System.out.print("One \n");
            default -> System.out.print("Error!!! \n");
        }
    }
}