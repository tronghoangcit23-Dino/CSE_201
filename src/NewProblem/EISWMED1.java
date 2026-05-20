package NewProblem;

import java.util.Scanner;

public class EISWMED1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String B = sc.next();
        int k = sc.nextInt();
        int n = B.length();
        int currentWCount = 0;

        for (int i = 0; i < k; i++) {
            if (B.charAt(i) == 'W') {
                currentWCount++;
            }
        }

        int minWCount = currentWCount;

        for (int i = k; i < n; i++) {
            if (B.charAt(i - k) == 'W') {
                currentWCount--;
            }

            if (B.charAt(i) == 'W') {
                currentWCount++;
            }

            if (currentWCount < minWCount) {
                minWCount = currentWCount;
            }
        }

        System.out.println(minWCount);
        sc.close();
    }
}