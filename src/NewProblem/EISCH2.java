package NewProblem;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class EISCH2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StringBuilder sb = new StringBuilder();
        int n = sc.nextInt();
        List<Student> students = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            String name = sc.next();
            int numSubjects = sc.nextInt();
            double sum = 0;
            for (int j = 0; j < numSubjects; j++) {
                sum += sc.nextInt();
            }
            double gpa =  sum / numSubjects;
            students.add(new Student(name, gpa));
        }

        Collections.sort(students, (s1, s2) -> {
            int compare = Double.compare(s2.gpa, s1.gpa);
            if (compare == 0) {
                compare = s1.name.compareTo(s2.name);
            }
            return compare;
        });

        //Debug chỗ này : Sysout kiểm tra số lượng hc bổng
        double limitA = n / 12;
        double limitB = n / 3;
        double limitC = n / 2;

        double removeA = students.get(n/12).gpa;
        double removeB = students.get(n/3).gpa;
        double removeC = students.get(n/2).gpa;

        for (Student student : students) {
            double roundedGpa = Math.round(student.gpa * 100.0) / 100.0;
            if (student.gpa > removeA) {
                student.scholarshipType = "A";
                sb.append(student.name).append(" ").append(roundedGpa).append(" ").append(student.scholarshipType).append("\n");
            } else if (student.gpa > removeB) {
                student.scholarshipType = "B";
                sb.append(student.name).append(" ").append(roundedGpa).append(" ").append(student.scholarshipType).append("\n");
            } else if (student.gpa > removeC) {
                student.scholarshipType = "C";
                sb.append(student.name).append(" ").append(roundedGpa).append(" ").append(student.scholarshipType).append("\n");
            }
        }

        System.out.println(sb.toString());
       
    }
    static class Student {
        String name;
        double gpa;
        String scholarshipType;

        public Student(String name, double gpa) {
            this.name = name;
            this.gpa = gpa;
            this.scholarshipType = "";
        }
    }
}