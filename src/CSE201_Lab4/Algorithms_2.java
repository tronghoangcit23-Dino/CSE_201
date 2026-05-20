package CSE201_Lab4;

import java.util.Scanner;

public class Algorithms_2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StringBuilder sb = new StringBuilder();
       
        String type = sc.next();
        int n = sc.nextInt();
        int t = sc.nextInt();

        long[] arr = new long[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextLong();
        }

        long[] ps = new long[n];
        for (int i = 0; i < n; i++) {
            if (i == 0) {
                ps[i] = arr[i];
            } else {
                ps[i] = ps[i - 1] + arr[i];
            }
        }

        for (int i = 0; i < t; i++) {
            if (type.equals("BinarySearch")) {
                long v = sc.nextLong();
                sb.append(binarySearch(arr, v)).append("\n");
            } else if (type.equals("PrefixSum")) {
                int l = sc.nextInt();
                int r = sc.nextInt();
                sb.append(getPrefixSum(ps, l, r)).append("\n");
            }
        }
        
        System.out.print(sb.toString());
        sc.close();
    }

    static int binarySearch(long[] arr, long v) {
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

    static long getPrefixSum(long[] ps, int l, int r) {
        if (l == 0) {
            return ps[r];
        } else {
            return ps[r] - ps[l - 1];
        }
    }
}