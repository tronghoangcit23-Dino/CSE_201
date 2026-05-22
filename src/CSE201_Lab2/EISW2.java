package CSE201_Lab2;

import java.util.Scanner;

public class EISW2 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int k = sc.nextInt();

        int[] nums = new int[n];
        for (int i = 0; i < n; i++) {
            nums[i] = sc.nextInt();
        }

        long currentWindowSum = 0;
        for (int i = 0; i < k; i++) {
            currentWindowSum += nums[i];
        }

        long maxWindowSum = currentWindowSum;

        for (int i = k; i < n; i++) {
            currentWindowSum = currentWindowSum + nums[i] - nums[i - k];
            if (currentWindowSum > maxWindowSum) {
                maxWindowSum = currentWindowSum;
            }
        }

        double maxAverage = (double) maxWindowSum / k;
        System.out.println(Math.round(maxAverage*100)/100.0);

    }

}