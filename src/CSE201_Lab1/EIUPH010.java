package CSE201_Lab1;

import java.util.Scanner;

public class EIUPH010 {
    static Scanner sc = new Scanner(System.in);
    static StringBuilder sb = new StringBuilder();
    public static void main(String[] args) {
        int n = sc.nextInt();
        int[] numbers = new int[1000001];
        for (int i = 0; i < n; i++) {
            int value = sc.nextInt();
            numbers[value]++;

        }
        int countMostOccur = 0;
        int value = 0;
        
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i]>countMostOccur) {
                countMostOccur = numbers[i];
                value = i;
            }
        }
    
        sb.append(value).append(" ").append(countMostOccur);
        System.out.println(sb.toString());
        sc.close();
    }
}