package Lec4;

import java.util.Scanner;
public class Exercise_6 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Nhap diem: ");
        double number = scanner.nextDouble();
        if (number <= 10) {
            System.out.println("Xuat Sac");
        } else if (number <= 8.9) {
            System.out.println("Gioi");
        } else if (number <= 7.9) {
            System.out.println("Kha");
        } else if (number <= 6.4) {
            System.out.println("Trung Binh");
        } else if (number <= 5.0) {
            System.out.println("Yeu");
        } else {
            System.out.println("ERROR!!!");
        }

    }
}
