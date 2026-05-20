package CSE201_Theory;

import java.util.Scanner;

public class ArrayOperations_Chap1 {
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        int n = sc.nextInt();
        int[] numbers = new int[n];
        for (int i = 0; i < n; i++) {
            numbers[i] = sc.nextInt();
        }
        // 1. indexOf(value)
        System.out.println("1. Index of 20: " + indexOf(numbers, 20));

        // 2. lastIndexOf(value)
        System.out.println("2. Last index of 20: " + lastIndexOf(numbers, 20));

        // 3. contains(value)
        System.out.println("3. Contains 30: " + contains(numbers, 30));

        // 4 & 5. Find Max & Min
        System.out.println("4. Max value: " + findMax(numbers));
        System.out.println("5. Min value: " + findMin(numbers));

        // 6 & 7. Index of Max & Min
        System.out.println("6. Index of Max: " + indexOfMax(numbers));
        System.out.println("7. Index of Min: " + indexOfMin(numbers));

        // 8 & 9. Sum & Average
        int sum = calculateSum(numbers);
        System.out.println("8. Sum: " + sum);
        System.out.println("9. Average: " + (double) sum / numbers.length);
    }

    // --- CÁC PHƯƠNG THỨC THỰC THI ---

    public static int indexOf(int[] arr, int value) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == value) return i; // Trả về vị trí đầu tiên tìm thấy
        }
        return -1;
    }

    public static int lastIndexOf(int[] arr, int value) {
        for (int i = arr.length - 1; i >= 0; i--) {
            if (arr[i] == value) return i; // Duyệt ngược để tìm vị trí cuối
        }
        return -1;
    }

    public static boolean contains(int[] arr, int value) {
        return indexOf(arr, value) != -1;
    }

    public static int findMax(int[] arr) {
        int max = arr[0];
        for (int x : arr) {
            if (x > max) max = x;
        }
        return max;
    }

    public static int findMin(int[] arr) {
        int min = arr[0];
        for (int x : arr) {
            if (x < min) min = x;
        }
        return min;
    }

    public static int indexOfMax(int[] arr) {
        int index = 0;
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > arr[index]) index = i;
        }
        return index;
    }

    public static int indexOfMin(int[] arr) {
        int index = 0;
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < arr[index]) index = i;
        }
        return index;
    }

    public static int calculateSum(int[] arr) {
        int total = 0;
        for (int x : arr) total += x;
        return total;
    }
}