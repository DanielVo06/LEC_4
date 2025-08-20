package Lec4;

import java.util.Scanner;

public class Exercise_9 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Nhap mot so: ");
        int number = scanner.nextInt();
        int absoluteValue = (number >= 0) ? number : -number;

        System.out.println("Gia tri tuyet doi cua " + number + " la: " + absoluteValue);
    }
}
