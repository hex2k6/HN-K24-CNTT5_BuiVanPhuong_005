package Cau_2;

public class RotateArray {
    public static void rotate(int[] arr, int k) {
        int n = arr.length;
        k = k % n; // kiểm tra trường hợp k > n

        // đảo toàn bộ mảng
        reverse(arr, 0, n - 1);
        // đảo k phần tử đầu
        reverse(arr, 0, k - 1);
        // đảo phần còn lại
        reverse(arr, k, n - 1);
    }

    private static void reverse(int[] arr, int start, int end) {
        while (start < end) {
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }
    }

    private static void printArray(int[] arr) {
        System.out.print("[");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]);
            if (i < arr.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }

    public static void main(String[] args) {
        int[] arr1 = {1, 2, 3, 4, 5};
        rotate(arr1, 2);
        printArray(arr1); // [4, 5, 1, 2, 3]

        int[] arr2 = {-1, -100, 3, 99};
        rotate(arr2, 2);
        printArray(arr2); // [3, 99, -1, -100]
    }
}


