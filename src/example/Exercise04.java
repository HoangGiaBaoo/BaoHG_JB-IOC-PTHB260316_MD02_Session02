package example;

import java.util.Scanner;

public class Exercise04 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int a = s.nextInt();
        int b = s.nextInt();
        int c = s.nextInt();
        if (a + b > c && a + c > b && b + c > a) {
            if (a == b && b == c)
                System.out.println("Đây là tam giác đều");
            else if (a == b || b == c || a == c)
                System.out.println("Đây là tam giác cân");
            else if (a * a + b * b == c * c || a * a + c * c == b * b || b * b + c * c == a * a)
                System.out.println("Đây là tam giác vuông");
            else
                System.out.println("Đây là tam giác thường");
        } else
            System.out.println("Ba cạnh không tạo thành tam giác.");
    }
}