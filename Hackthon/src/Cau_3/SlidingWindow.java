package Cau_3;

public class SlidingWindow {
    public static void findSumarray(int[] arr, int S) {
        int n = arr.length;
        for (int i = 0; i < n; i++) {
            int sum = 0;
            for (int j = i; j < n; j++) {
                sum += arr[j];
                if (sum == S) {
                    System.out.println("[" + i + ", " + j + "]");
                    return; // dừng ngay khi tìm thấy đầu tiên
                }
            }
        }

        // khi không tìm thấy
        System.out.println(-1);
    }

    public static void main(String[] args) {
        int[] arr1 = {1, 2, 3, 7, 5};
        findSumarray(arr1, 12); // [1, 3]

        int[] arr2 = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        findSumarray(arr2, 15); // [0, 4]

        int[] arr3 = {5, 2, 8};
        findSumarray(arr3, 100); // -1
    }
}
