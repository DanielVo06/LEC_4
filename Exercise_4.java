package Lec4;

import java.util.Scanner;

public class Exercise_4 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Nhap so thu nhat: ");
        int num1 = scanner.nextInt();
        System.out.println("Nhap so thu hai: ");
        int num2 = scanner.nextInt();
        System.out.println("Nhap toan tu(+, -, *, /): ");
        char toanTu = scanner.next().charAt(0);

        switch (toanTu) {
            case '+':
                System.out.println(num1 + " + " + num2 + " = " +(num1 + num2
                ));
                break;
            case '-':
                System.out.println(num1 + " - " + num2 + " = " + (num1 - num2));
                break;
            case '*':
                System.out.println(num1 + " * " + num2 + " = " + (num1 * num2));
                break;
            case '/':
               if (num2 != 0)
               {
                   double ketQua = (double) num1/num2;
               }
               else
               {
                   System.out.println("Loi: Khong The Chia Het Cho 0!");
               }
               break;
            default:
                System.out.println("Toan Tu Khong Hop Le!!!");
        }
    }
}
