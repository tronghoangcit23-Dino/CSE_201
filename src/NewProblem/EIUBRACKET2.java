package NewProblem;

import java.util.Scanner;

public class EIUBRACKET2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < n; i++) {
            String s = sc.nextLine();
            if (isValid(s)) {
                System.out.println("true");
            } else {
                System.out.println("false");
            }
        }
        sc.close();
    }

    public static boolean isValid(String s) {
        int len = s.length();
        char[] customStack = new char[len];
        int top = -1;

        for (int i = 0; i < len; i++) {
            char ch = s.charAt(i);

            if (ch == '(' || ch == '{' || ch == '[') {
                top++;
                customStack[top] = ch;
            } else if (ch == ')' || ch == '}' || ch == ']') {
                if (top == -1) {
                    return false;
                }

                char openBracket = customStack[top];
                top--;

                if (ch == ')' && openBracket != '(')
                    return false;
                if (ch == '}' && openBracket != '{')
                    return false;
                if (ch == ']' && openBracket != '[')
                    return false;
            }
        }

        return top == -1;
    }
}