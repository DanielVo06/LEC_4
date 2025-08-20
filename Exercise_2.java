package Lec4;

import java.util.Scanner;

public class Exercise_2 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Nhap do tuoi: ");
        int age = scanner.nextInt();
        if (age <= 12) {
            System.out.println("Tre Em.");
        } else if (age <= 19) {
            System.out.println("Thanh Thieu Nien.");
        } else if (age <= 59) {
            System.out.println("Nguoi Truong Thanh.");
        } else {
            System.out.println("Nguoi Lon Tuoi.");
        }
    }
}
