package CSE201_Lab2_2;

import java.util.Arrays;
import java.util.Scanner;

public class GiftWarping {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        long[] sizeGift = new long[n];
        long[] sizeWarp = new long[m];
        for (int i = 0; i < n; i++) {
            sizeGift[i] = sc.nextLong();
        }
        for (int i = 0; i < m; i++) {
            sizeWarp[i] = sc.nextLong();
        }
        Arrays.sort(sizeGift);
        Arrays.sort(sizeWarp);

        // Sử dụng hai con trỏ để so sánh cặp quà-giấy
        int count = 0;
        int i = 0;
        int j = 0;

        while (i < n && j < m) {
            //giấy quá nhỏ thì tăng giấy
            if (sizeWarp[j] < 2 * sizeGift[i]) {
                j++; 
            // giấy quá lớn thì tăng quà
            } else if (sizeWarp[j] > 3 * sizeGift[i]) {
                i++; 
            // điều kiện : 2*sizeGift[i] <= sizeWarp[j] <= 3*sizeGift[i]
            } else {
                count++;
                i++;
                j++;
            }
        }
        System.out.println(count);
        sc.close();
    }
}