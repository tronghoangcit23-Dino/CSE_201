package NewProblem;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Scanner;

public class EIUGRADE {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StringBuilder sb = new StringBuilder();
        HashMap<Integer, Grade> mapGrade = new HashMap<>();
        int n = sc.nextInt();
        
        for (int i = 0; i < n; i++) {
            int id = sc.nextInt();
            int course = sc.nextInt();
            double grade = sc.nextDouble();
            Grade student = mapGrade.getOrDefault(id, new Grade(id));
            mapGrade.put(id, student);
            student.addGrade(grade);
        }
        for (Grade grade : mapGrade.values()) {
            grade.calcAvg();
        }
        List<Grade> list = new ArrayList<>(mapGrade.values());
        list.sort((s1, s2) -> {
            int compare = Double.compare(s2.avg, s1.avg);
            if (compare == 0) {
                return Integer.compare(s1.id, s2.id);
            }
            return compare;
        });
        for (Grade grade : list) {
            sb.append(grade.id).append(" ").append(grade.avg).append("\n");
        }
        System.out.println(sb);
    }

    static class Grade {
        double totalGrade;
        int id;
        double avg;
        int count;

        public Grade(int id) {
            this.id = id;
            this.count = 0;
        }

        public void addGrade(double grade) {
            avg += grade;
            count++;
        }

        public void calcAvg() {
            avg /= count;
        }
    }
}
