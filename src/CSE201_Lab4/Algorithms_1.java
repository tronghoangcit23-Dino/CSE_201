package CSE201_Lab4;

import java.util.Scanner;

public class Algorithms_1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StringBuilder sb = new StringBuilder();
        String Type = sc.next();
        int n = sc.nextInt();
        int t = sc.nextInt();

        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        for (int i = 0; i < t; i++) {
            int x = sc.nextInt();
            if (Type.equals("SlidingWindow")) {
                sb.append(SlidingWindow(arr, x)).append(" \n");
            } else if (Type.equals("BinarySearch")) {
                sb.append(BinarySearch(arr, x)).append(" \n");
            }
        }
        System.out.println(sb.toString());
        sc.close();
    }

    static int SlidingWindow(int[] arr, int x) {
        int sum = 0;
        for (int i = 0; i < x; i++) {
            sum += arr[i];
        }
        int minSum = sum;
        for (int i = x; i < arr.length; i++) {
            sum += arr[i] - arr[i - x];
            if (sum < minSum) {
                minSum = Math.min(minSum, sum);
            }
        }
        return minSum;
    }

    static int BinarySearch(int[] arr, int x) {
        int left = 0;
        int right = arr.length - 1;
        int target = x;
        while (left <= right) {
            int mid = (right + left) / 2;
            if (arr[mid] == target) {
                return mid;
            }
            if (arr[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return -1;
    }
}