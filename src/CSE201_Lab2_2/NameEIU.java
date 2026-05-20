package CSE201_Lab2_2;

import java.util.Scanner;

public class NameEIU {

    public static String repeat(String s, int count) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < count; i++) {
            sb.append(s);
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
                    
        int n = sc.nextInt();
        int wide = n / 2;
        StringBuilder sb = new StringBuilder();

        for (int row = 0; row <= n; row++) {
            if (row == 0) {
                sb.append(" ").append(repeat("_", wide));
            } else if (row == n / 2 || row == n) {
                sb.append("|").append(repeat("_", wide));
            } else {
                sb.append("|").append(repeat(" ", wide));
            }

            sb.append("  ");

            if (row == 0) {
                sb.append(" ");
            } else {
                sb.append("|");
            }

            sb.append("  ");

            if (row == 0) {
                sb.append(repeat(" ", wide + 2));
            } else if (row == n) {
                sb.append("|").append(repeat("_", wide)).append("|");
            } else {
                sb.append("|").append(repeat(" ", wide)).append("|");
            }

            sb.append("\n");
        }

        System.out.print(sb.toString());
        sc.close();
    }
}