package NewProblem;

import java.util.ArrayList;
import java.util.Scanner;

public class EICREDIT {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StringBuilder sb = new StringBuilder();
        ArrayList<Student> student = new ArrayList<>();
        int n = sc.nextInt();
        
        for (int i = 0; i < n; i++) {
            String id = sc.next();
            int course = sc.nextInt();
            int credit = 0;
            for (int j = 0; j < course; j++) {
                int grade = sc.nextInt();
                if (grade >= 50) {
                    credit += 4;
                }
            }
            student.add(new Student(id, credit));
        }
        for (Student st : student) {
            sb.append(st.id).append(" ").append(st.credit).append("\n");
        }
        System.out.println(sb);
    }

    static class Student {
        String id;
        int credit;

        public Student(String id, int credit) {
            this.credit = credit;
            this.id = id;
        }

    }
}
