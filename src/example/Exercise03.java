package example;

import java.util.Scanner;

public class Exercise03 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int n = s.nextInt();
        if (n < 0)
            n = -n;
        int tong = 0;
        while (n > 0) {
            tong += n % 10;
            n /= 10;
        }
        System.out.printf("Tổng các chữ số là: %d", tong);
    }
}