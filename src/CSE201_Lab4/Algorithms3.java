package CSE201_Lab4;

import java.util.Arrays;
import java.util.Scanner;

public class Algorithms3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StringBuilder sb = new StringBuilder();
        
        int n = sc.nextInt();
        int t = sc.nextInt();
        long[] arr = new long[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextLong();
        }
        

        long[] prefixSum = new long[n + 1];
        for (int i = 1; i <= n; i++) {
            prefixSum[i] = prefixSum[i - 1] + arr[i - 1];
        }

        long[] sortedArr = arr.clone();
        Arrays.sort(sortedArr);

        for (int i = 0; i < t; i++) {
            String type = sc.next();
            if (type.equals("SlidingWindow")) {
                int k = sc.nextInt();
                sb.append(slidingWindow(arr, k)).append("\n");
            } else if (type.equals("TwoPointer")) {
                long k = sc.nextLong();
                sb.append(twoPointer(sortedArr, k)).append("\n");
            } else if (type.equals("PrefixSum")) {
                int l = sc.nextInt();
                int r = sc.nextInt();
                sb.append(getPrefixSum(prefixSum, l, r)).append("\n");
            }
        }
        System.out.print(sb.toString());
    }

    static long slidingWindow(long[] arr, int k) {
        long windowSum = 0;
        for (int i = 0; i < k; i++) {
            windowSum += arr[i];
        }
        long maxSum = windowSum;
        for (int i = k; i < arr.length; i++) {
            windowSum += arr[i] - arr[i - k];
            if (windowSum > maxSum) {
                maxSum = windowSum;
            }
        }
        return maxSum;
    }

    static long getPrefixSum(long[] prefixSum, int l, int r){
        return prefixSum[r + 1] - prefixSum[l];
    }
    
    static String twoPointer(long[] arr, long k) {
        int left = 0;
        int right = arr.length - 1;
        long resLeft = -1;
        long resRight = -1;
        boolean found = false;

        while (left < right) {
            long sum = arr[left] + arr[right];
            if (sum == k){
                resLeft = arr[left];
                resRight = arr[right];
                found = true;
            } 
            if (sum < k) left++;
            else right--;
        }
        if (found) {
            return resLeft + " " + resRight;
        }
        return "-1 -1";
    }
}
