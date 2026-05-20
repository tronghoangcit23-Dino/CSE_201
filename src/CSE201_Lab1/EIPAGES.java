package CSE201_Lab1;

import java.util.Arrays;
import java.util.Scanner;

public class EIPAGES {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] pages = new int[n];
        for (int i = 0; i < n; i++) {
            pages[i] = sc.nextInt();
        }
        Arrays.sort(pages);
        for (int i = 0; i < n; i++) {
            int start = i; // Đánh dấu điểm bắt đầu của một đoạn

            // Vòng lặp while tìm điểm kết thúc của đoạn liên tiếp
            while (i < n - 1 && pages[i + 1] - pages[i] == 1) {
                i++;
            }
            int end = i; // Đánh dấu điểm kết thúc
            int count = end - start + 1; // Tính số lượng số trong đoạn này

            if (count >= 3) {
                System.out.print(pages[start] + "-" + pages[end]); //141-143
            } else if (count == 2) {
                System.out.print(pages[start] + " " + pages[end]); //174 175
            } else {
                System.out.print(pages[start]);
            }

            if (i < n - 1) {
                System.out.print(" ");  // đảm bảo khoảng trắng giữa các nhóm số
            }
        }

        System.out.println();
        sc.close();
    }
}