package algorithm.binarysearch;

/**
 * LeetCode 34 在排序数组中查找元素的第一个和最后一个位置
 */
public class E03LeetCode34 {
    public int[] searchRange(int[] nums, int target) {
        int index = leftmost(nums, target);
        if (index == -1) {
            return new int[]{-1, -1};
        } else {
            return new int[]{index, rightmost(nums, target)};
        }
    }

    private int leftmost(int[] nums, int target) {
        int i = 0, j = nums.length - 1;
        int candidate = -1;
        while (i <= j) {
            int m = (i + j) >>> 1;
            if (target < nums[m]) {
                j = m - 1;
            } else if (target > nums[m]) {
                i = m + 1;
            } else {
                candidate = m;
                j = m - 1;
            }
        }
        return candidate;
    }

    private int rightmost(int[] nums, int target) {
        int i = 0, j = nums.length - 1;
        int candidate = -1;
        while (i <= j) {
            int m = (i + j) >>> 1;
            if (target < nums[m]) {
                j = m - 1;
            } else if (target > nums[m]) {
                i = m + 1;
            } else {
                candidate = m;
                i = m + 1;
            }
        }
        return candidate;
    }
}
