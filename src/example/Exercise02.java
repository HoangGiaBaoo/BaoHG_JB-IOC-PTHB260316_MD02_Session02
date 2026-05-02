package example;

import java.util.Scanner;

public class Exercise02 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int thang = s.nextInt();
        if (thang < 1 || thang > 12)
            System.out.println("Tháng không hợp lệ.");
        else {
            int soNgay;
            switch (thang) {
                case 1:
                case 3:
                case 5:
                case 7:
                case 8:
                case 10:
                case 12:
                    System.out.printf("Tháng %d có 31 ngày", thang);
                    break;
                case 4:
                case 6:
                case 9:
                case 11:
                    System.out.printf("Tháng %d có 30 ngày", thang);
                    break;
                default:
                    System.out.println("Tháng 2 có 28 hoặc 29 ngày");
            }

        }
    }
}