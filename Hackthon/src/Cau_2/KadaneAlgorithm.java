package Cau_2;

public class KadaneAlgorithm {
    public static int maxSumArray(int[] nums) {
        int maxSoFar = nums[0];   // tổng lớn nhất tìm được
        int currentSum = nums[0]; // tổng hiện tại

        for (int i = 1; i < nums.length; i++) {
            // chọn giữa bắt đầu mới hoặc cộng dồn
            currentSum = Math.max(nums[i], currentSum + nums[i]);
            maxSoFar = Math.max(maxSoFar, currentSum);
        }

        return maxSoFar;
    }

    public static void main(String[] args) {
        int[] arr1 = {-2, 1, -3, 4, -1, 2, 1, -5, 4};
        System.out.println(maxSumArray(arr1)); // 6

        int[] arr2 = {5, 4, -1, 7, 8};
        System.out.println(maxSumArray(arr2)); // 23

        int[] arr3 = {-5, -2, -9};
        System.out.println(maxSumArray(arr3)); // -2
    }
}

