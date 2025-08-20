package Lec4;

import java.util.Scanner;
public class baitap2
{
    public static void main(String []arg)
    {
    Scanner scanner =  new Scanner(System.in);
    System.out.print("Nhap 1 so bat ky: ");
    int percent = scanner.nextInt();
    if (percent >= 90)
    {
    System.out.println("You got an A!");
}
if (percent >= 80)
    {
    System.out.println("You got an B!");
}    
if (percent >= 70)
    {
    System.out.println("You got an C!");
}    
if (percent >= 60)
    {
    System.out.println("You got an D!");
}    
if (percent < 60)
    {
    System.out.println("You got an F!");
}    
    }
}