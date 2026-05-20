package CSE201_Lab1;

import java.util.Scanner;

public class EIUPH014 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            int n = sc.nextInt();
            if (n == 0) // Dừng chương trình khi nhập n = 0
                break;
            int[] arr = new int[n];
            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextInt();
            }
            int count = 0;
            while (!compareValues(arr) && count <= 1000) {
                if (count == 1000) {
                    count = -1;
                    break;
                }

                int[] tempArr = new int[n];
                for (int i = 0; i <= n - 1; i++) {
                    if (i == n - 1) {
                        // số cuối trừ số đầu
                        tempArr[i] = Math.abs(arr[n - 1] - arr[0]);
                    } else {
                        // số hiện tại trừ số tiếp theo
                        tempArr[i] = Math.abs(arr[i] - arr[i + 1]);
                    }
                }
                arr = tempArr;
                count++;
            }
            System.out.println(count);

        }
        sc.close();
    }

    public static boolean compareValues(int[] arr) {
        int temp = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] != temp) {
                return false;
            }
        }
        return true;
    }
}
