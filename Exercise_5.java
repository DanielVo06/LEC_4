package Lec4;

import java.util.Scanner;
public class Exercise_5
{
public static void main(String[] args)
{
    Scanner scanner = new Scanner(System.in);
    System.out.println("Nhap so: ");
    int number = scanner.nextInt();
    switch(number)
    {
        case 1:
            System.out.println("Thu Hai");
            break;
        case 2:
            System.out.println("Thu Ba");
            break;
        case 3:
            System.out.println("Thu Tu");
        case 4:
            System.out.println("Thu Nam");
            break;
        case 5:
            System.out.println("Thu Sau");
            break;
        case 6:
            System.out.println("Thu Bay");
        case 7:
            System.out.println("Chu Nhat");
        default:
            System.out.println("Loi!!!So khong ho le.");
    }
      
        
}
}