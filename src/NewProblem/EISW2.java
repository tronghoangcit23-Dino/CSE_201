package NewProblem;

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
        
        long currentSum = 0;
        for (int i = 0; i < k; i++) {
            currentSum += nums[i];
        }
        
        long maxSum = currentSum;
        for (int i = k; i < n; i++) {
            currentSum = currentSum - nums[i - k] + nums[i];
            if (currentSum > maxSum) {
                maxSum = currentSum;
            }
        }
        
        double maxAverage = (double) maxSum / k;
        
        if (maxAverage == (long) maxAverage) {
            System.out.println((long) maxAverage + ".0");
        } else {
            System.out.printf("%.2f\n", maxAverage);
        }
        
        sc.close();
    }
}