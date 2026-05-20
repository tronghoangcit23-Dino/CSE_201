package CSE201_Lab2;

import java.util.Scanner;

public class EIPFS1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }
        //int[] ps = new int[n];
        for (int i = 0; i < arr.length; i++) {
            // if (i == 0) {
            //     ps[i] = arr[i];
            // } else {
            //     ps[i] = ps[i - 1] + arr[i];
            // }
            if (i == 0) {
                arr[i] = arr[i];
            } else {
                arr[i] = arr[i] + arr[i - 1];
            }
            System.out.print(arr[i] + " ");
        }
        
    }
}
