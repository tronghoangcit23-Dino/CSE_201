package NewProblem;

import java.util.List;
import java.util.Scanner;

public class EIGRADU {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StringBuilder sb = new StringBuilder();
        List<Student> students = new java.util.ArrayList<>();
        int n = sc.nextInt();
        
        int credit = sc.nextInt();
        for (int i = 0; i < n; i++) {
            long id = sc.nextLong();
            String name = sc.next();
            int numCourse = sc.nextInt();
            double totalGrade = 0;
            int validCourseCount = 0;
            for (int j = 0; j < numCourse; j++) {
                double grade = sc.nextDouble();
                if (grade >= 50) {
                    totalGrade += grade;
                    validCourseCount+= 4;
                }
            }
            double avg = 0;
            if (validCourseCount >= credit) {
                avg = totalGrade / (validCourseCount / 4);
                avg = Math.floor(avg);
                int roundedAvg = (int) avg;
                students.add(new Student(roundedAvg, id, name));
            }
        }
        students.sort((s1, s2) -> {
            int compare = Double.compare(s2.avg, s1.avg);
            if (compare == 0)
                return Long.compare(s1.id, s2.id);
            return compare;
        });
        for (Student st : students) {
            sb.append(st.id).append(" ").append(st.name).append(" ").append(st.avg).append("\n");
        }
        System.out.println(sb);
    }
    static class Student {
        int avg;
        long id;
        String name;

        public Student(int avg, long id2, String name) {
            this.avg = avg;
            this.id = id2;
            this.name = name;
        }
    }
}
