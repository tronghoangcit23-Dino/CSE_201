package CSE201_Lab4;

import java.util.Scanner;

public class iosad {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StringBuilder sb = new StringBuilder();
        String type = sc.next();
        int n = sc.nextInt();
        int t = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int[] prefixSum = new int[n + 1];
        for (int i = 1; i <= n; i++) {
            prefixSum[i] = prefixSum[i - 1] + arr[i - 1];
        }
        for (int i = 0; i < t; i++) {
            if (type.equals("BinarySearch")) {
                int v = sc.nextInt();
                sb.append(binarySearch(arr, v)).append("\n");
            } else if (type.equals("PrefixSum")) {
                int l = sc.nextInt();
                int r = sc.nextInt();
                sb.append(getPrefixSum(prefixSum, l, r)).append("\n");
            } else if (type.equals("TwoPointer")) {
                int v = sc.nextInt();
                sb.append(twoPointer(arr, v)).append("\n");
            }
        }
        System.out.print(sb);
    }
    static int binarySearch(int[] arr, int v) {
        int left = 0;
        int right = arr.length - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (arr[mid] == v) return mid;
            if (arr[mid] < v) left = mid + 1;
            else right = mid - 1;
        }
        return -1;
    }
    static int getPrefixSum(int[] prefixSum, int l, int r) {
        return prefixSum[r + 1] - prefixSum[l];
    }
    static boolean twoPointer(int[] arr, int v) {
        int left = 0;
        int right = arr.length - 1;
        while (left < right) {
            int sum = arr[left] + arr[right];
            if (sum == v) return true;
            if (sum < v) left++;
            else right--;
        }
        return false;
    }
}