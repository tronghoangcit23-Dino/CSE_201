package CSE201_Lab2;

import java.util.Scanner;

public class EISW3 {
public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        

        String s = sc.next();
        int n = s.length();
        int count = 0;

        for (int i = 0; i <= n - 3; i++) {
            char c1 = s.charAt(i);
            char c2 = s.charAt(i + 1);
            char c3 = s.charAt(i + 2);

            if (c1 != c2 && c2 != c3 && c1 != c3) {
                count++;
            }
        }

        System.out.println(count);
        sc.close();
    }
}