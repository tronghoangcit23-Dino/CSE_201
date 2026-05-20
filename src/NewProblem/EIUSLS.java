package NewProblem;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class EIUSLS {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        ArrayList<Student> students = new ArrayList<>();
        
        for (int i = 0; i < n; i++) {
            String name = sc.next();
            int m = sc.nextInt(); 
            
            double totalScore = 0;
            for (int j = 0; j < m; j++) {
                totalScore += sc.nextDouble(); 
            }
            
            double avg = totalScore / m; 
            
            students.add(new Student(name, avg, i)); 
        }
        
        Collections.sort(students, (s1, s2) -> {
            if (s1.avg != s2.avg) {
                return Double.compare(s2.avg, s1.avg); 
            }
            return Integer.compare(s1.STT, s2.STT);
        });
        
        int scholarship = Math.min(2, students.size());
        for (int i = 0; i < scholarship; i++) {
            System.out.println(students.get(i).name);
        }
        
        sc.close();
    }

    static class Student {
        String name;
        double avg;
        int STT; 

        public Student(String name, double avg, int STT) {
            this.name = name;
            this.avg = avg;
            this.STT = STT;
        }
    }
}