package NewProblem;import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Scanner;

public class EIUSTULI {

    static class Student {
        String id;
        String name;
        double gpaUnrounded; 
        int gpaRounded;      
        int credits;         
        int originalIndex;  

        public Student(String id, String name, double gpaUnrounded, int gpaRounded, int credits, int originalIndex) {
            this.id = id;
            this.name = name;
            this.gpaUnrounded = gpaUnrounded;
            this.gpaRounded = gpaRounded;
            this.credits = credits;
            this.originalIndex = originalIndex;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int k = sc.nextInt();

        ArrayList<Student> students = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            String id = sc.next();
            String name = sc.next();
            int numCourses = sc.nextInt();

            double totalScore = 0;
            int validCoursesCount = 0;

            for (int j = 0; j < numCourses; j++) {
                double score = sc.nextDouble();
                // Chỉ xét các môn có số điểm từ 50 trở lên
                if (score >= 50) {
                    totalScore += score;
                    validCoursesCount++;
                }
            }

            double gpaUnrounded = 0;
            int gpaRounded = 0;
            int credits = 0;

            if (validCoursesCount > 0) {
                gpaUnrounded = totalScore / validCoursesCount;
                // Làm tròn chuẩn số học đến hàng đơn vị (ví dụ: 82.5 -> 83)
                gpaRounded = (int) Math.round(gpaUnrounded);
                // Mỗi môn học hợp lệ tương đương với 4 tín chỉ
                credits = validCoursesCount * 4;
            }

            students.add(new Student(id, name, gpaUnrounded, gpaRounded, credits, i));
        }

        // Sắp xếp danh sách sinh viên theo luật:
        // 1. Điểm chưa làm tròn giảm dần.
        // 2. Nếu bằng điểm, ai nhập vào trước đứng trước.
        Collections.sort(students, new Comparator<Student>() {

            public int compare(Student s1, Student s2) {
                if (Double.compare(s2.gpaUnrounded, s1.gpaUnrounded) != 0) {
                    return Double.compare(s2.gpaUnrounded, s1.gpaUnrounded);
                }
                return Integer.compare(s1.originalIndex, s2.originalIndex);
            }
        });

        // Xác định số lượng sinh viên thực tế được in ra dựa theo luật chặn Top k
        int printCount = k;

        // Nếu số lượng sinh viên trong danh sách ít hơn k, in hết cả danh sách
        if (printCount > students.size()) {
            printCount = students.size();
        }

        // Kiểm tra ranh giới tại vị trí k: 
        // Nếu sinh viên đứng cuối cùng được chọn (vị trí printCount - 1) 
        // có cùng điểm số chưa làm tròn với sinh viên bị loại ngay sau nó (vị trí printCount)...
        if (printCount > 0 && printCount < students.size()) {
            double boundaryScore = students.get(printCount - 1).gpaUnrounded;
            if (Double.compare(students.get(printCount).gpaUnrounded, boundaryScore) == 0) {
                
                // Quy tắc: Không được phép in một người và bỏ người kia nếu họ bằng điểm nhau.
                // Do giới hạn tối đa là k sinh viên, ta bắt buộc phải loại bỏ cả nhóm bằng điểm này.
                while (printCount > 0 && Double.compare(students.get(printCount - 1).gpaUnrounded, boundaryScore) == 0) {
                    printCount--;
                }
            }
        }

        for (int i = 0; i < printCount; i++) {
            Student s = students.get(i);
            System.out.println(s.id + " " + s.name + " " + s.gpaRounded + " " + s.credits);
        }

        sc.close();
    }
}