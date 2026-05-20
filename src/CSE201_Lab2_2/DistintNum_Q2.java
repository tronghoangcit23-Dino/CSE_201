package CSE201_Lab2_2;

import java.util.Arrays;
import java.util.Scanner;

public class DistintNum_Q2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }
        Arrays.sort(a);
        for (int i = 0; i < n; i++) {
            int currentVal = a[i]; // lấy giá trị hiện tại để đếm
            int countValue = 1;
            
            // Ktra xem còn giá trị nào giống currentVal nữa không
            while (i + 1 < n && a[i + 1] == currentVal) {
                countValue++;
                i++; 
            }
            
            System.out.println(currentVal + " " + countValue);
        }
        
        sc.close();
    }
}