package CSE201_Lab2;

import java.util.Scanner;

public class EIPFS3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] num = new int[n];
        int totalSum = 0;
        for (int i = 0; i < n; i++) {
            num[i] = sc.nextInt();
            totalSum += num[i];
        }
        // int left = 0;
        // int right = 0;
        
        // for (int i = 0; i < n; i++) {
        //     left += num[i];
        //     right = 0;
        //     int count =0;
        //     int j =i;
        //     while (count<=i-1 && j < num.length - 1) {
        //         right += num[j+1];
        //         if (right > left) {
        //             break;
        //         }
        //         j++;
        //         count++;
        //     }
        // }
            int index = -1;
            int prefixSum = 0;
        for (int i = 0; i < n; i++) {
            int suffixSum = totalSum - prefixSum - num[i];
            if  (suffixSum == prefixSum) {
                index = i;
                System.out.println(index);
                break;
            }
            prefixSum += num[i];
        }
        if (index == -1) {
            System.out.println(-1);
        }
    }
}
