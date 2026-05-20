package CSE201_Lab2_2;

import java.util.Arrays;
import java.util.Scanner;

public class WomenDay {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        long k = sc.nextLong();
        long[] prices = new long[n];
        for (int i = 0; i < n; i++) {
            prices[i] = sc.nextLong();
        }
        Arrays.sort(prices);

        long maxTotal = -1;
        long minDiff = Long.MAX_VALUE;
        boolean found = false;

        int left = 0;
        int right = n - 1;

        // TWO POINTERS: left bắt đầu từ đầu mảng, right bắt đầu từ cuối mảng
        while (left < right) {
            // tổng 2 món quà hiện tại
            long currentTotal = prices[left] + prices[right];
            
            if (currentTotal <= k) {  // Trong ngân sách
                long currentDiff = prices[right] - prices[left];  //tính chênh lệch

                if (currentTotal > maxTotal) { // tìm tổng gần nhất với k
                    maxTotal = currentTotal;
                    minDiff = currentDiff;
                    found = true;
                } else if (currentTotal == maxTotal) { //nếu bằng thì cập nhật min
                    if (currentDiff < minDiff) {
                        minDiff = currentDiff;
                    }
                }
                left++;
            } else {
                right--;
            }
        }

        if (!found) {
            System.out.println("-1 -1");
        } else {
            System.out.println(maxTotal + " " + minDiff);
        }

        sc.close();
    }
}