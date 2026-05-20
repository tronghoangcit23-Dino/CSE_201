package CSE201_Lab2;

import java.util.Scanner;

public class EIPFS2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int queries = sc.nextInt();
        long[] arr = new long[n];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }
        long[] ps = new long[n];
        for (int i = 0; i < arr.length; i++) {
            if (i == 0) {
                ps[i] = arr[i];
            } else {
                ps[i] = ps[i - 1] + arr[i];
            }
        }
        for (int i = 0; i < queries; i++) {
            int l = sc.nextInt();
            int r = sc.nextInt();
            if (l == 0) {
                System.out.println(ps[r]);
            } else {
                System.out.println(ps[r] - ps[l - 1]);
            }
        }
    }
}
