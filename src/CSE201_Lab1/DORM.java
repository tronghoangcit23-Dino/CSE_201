package CSE201_Lab1;

import java.util.Scanner;

public class DORM {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int dormCount = 0;
        for (int i = 0; i < n; i++) {
            int student = sc.nextInt();
            int maxStudent = sc.nextInt();
            if (maxStudent - student >= 2) {
                dormCount++;
            }
        }
        System.out.println(dormCount);
        sc.close();
    }
}
