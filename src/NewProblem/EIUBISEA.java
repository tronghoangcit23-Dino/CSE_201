package NewProblem;

import java.util.Arrays;
import java.util.Scanner;

public class EIUBISEA {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        int[] list = new int[n];
        int[] test = new int[m];
        for (int i = 0; i < n; i++) {
            list[i] = sc.nextInt();
        }
        Arrays.sort(list);
        for (int i = 0; i < m; i++) {
            test[i] = sc.nextInt();
            int index = binarySearch(list, test[i]);
            System.out.println(index);
        }
    }

    static int binarySearch(int[] list, int target) {
        int left = 0;
        int right = list.length - 1;
        int temp = -1;
        while (left <= right) {
            int mid = (right + left) / 2;
            if (list[mid] == target) {
                temp = mid;
                right = mid - 1; 
            } else if (list[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return temp;
    }
}
