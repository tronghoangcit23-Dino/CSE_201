package CSE201_Lab1;

import java.util.Scanner;

public class EPICNIC {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] numGroup = new int[5];
        for (int i = 0; i < n; i++) {
            int groupType = sc.nextInt();
            numGroup[groupType]++;
        }
        // tính số xe 4 ng
        int totalCars = numGroup[4];

        // tíng số xe 3 ng
        totalCars += numGroup[3];
        // giảm số nhóm 1 ng tương ứng với số xe 3 ng hiện có
        numGroup[1] = Math.max(0, numGroup[1] - numGroup[3]);

        //tính số xe 2 ng
        totalCars += numGroup[2] / 2; // chia 2 vì mỗi nhóm 2 ng gộp lại
        if (numGroup[2] % 2 != 0) {  // số nhóm 2 ng dư
            totalCars++;
            // giảm số nhóm 1 ng tương ứng với số xe 2 ng dư
            numGroup[1] = Math.max(0, numGroup[1] - 2);
        }
        //tính số xe 1 ng
        if (numGroup[1] > 0) {
            // +3 để làm tròn lên khi chia cho 4 
            // nếu dư 1, 2 hoặc 3 nhóm 1 ng thì cần thêm 1 xe nữa
            totalCars += (numGroup[1] + 3) / 4;
        }

        System.out.println(totalCars);
        sc.close();
    }

}