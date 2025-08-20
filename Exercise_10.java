package Lec4;

import java.util.Scanner;

public class Exercise_10 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Nhap canh thu nhat: ");
        double a = scanner.nextDouble();

        System.out.print("Nhap canh thu hai: ");
        double b = scanner.nextDouble();

        System.out.print("Nhap canh thu ba: ");
        double c = scanner.nextDouble();

        if (a + b > c && a + c > b && b + c > a) {
            if (a == b && b == c) {
                System.out.println("Day la tam giac deu (equilateral).");
            } else if (a == b || a == c || b == c) {
                System.out.println("Day la tam giac can (isosceles).");
            } else {
                System.out.println("Day la tam giac thuong (scalene).");
            }
        } else {
            System.out.println("Ba canh vua nhap khong tao thanh tam giac hop le.");
        }
    }
}
