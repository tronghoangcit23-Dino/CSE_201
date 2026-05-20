package CSE201_Lab1;

import java.util.Scanner;

public class EIUPH011 {
    static Scanner sc = new Scanner(System.in);
    static StringBuilder sb = new StringBuilder();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] numbers = new int[n];
        for (int i = 0; i < n; i++) {
            numbers[i] = sc.nextInt();
        }

        int[] count = new int[1000001];
        for (int i = 0; i < n; i++) {
            // bắt đầu thêm vào mảng
            // nếu count tại num i = 0 
            // hay số lượng của num tại i =0 thì gán 1 rồi in
            if (count[numbers[i]] == 0) {
                count[numbers[i]] = 1;
                System.out.println(numbers[i]);
            } else {
                count[numbers[i]]++;
            }
        }
        sc.close();
    }
}
