package CSE201_Lab1;

import java.util.Scanner;

public class EIUTHU {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String First = sc.nextLine();
        String Second = sc.nextLine();
        int similarRate = Math.min(First.length(), Second.length()); 
        
        int maxSimilar = 0;
        for (int i = similarRate; i >= 0; i--) {
            // substring(beginIndex) là ấy từ vị trí tại đó 
            // khi trừ 16-12 = 4 thì lấy từ vị trí thứ 4 đến hết chuỗi
            String suffix = First.substring(First.length()-i);
            String prefix = Second.substring(0,i);
            if (suffix.equals(prefix)) { 
                maxSimilar = i;
                break;
            }
        }
        int letterLength = First.length() + Second.length();
        System.out.println(letterLength - maxSimilar);
        sc.close();
        
    }
}
