package algorithm.binarysearch;

/**
 * LeetCode 704 二分查找
 */
public class E01LeetCode704 {
    // 平衡版
    public int search1(int[] nums, int target) {
        int i = 0, j = nums.length;
        while (i + 1 < j) {
            int m = (i + j) >>> 1;
            if (target < nums[m]) {
                j = m;
            } else {
                i = m;
            }
        }
        return (nums[i] == target) ? i : -1;
    }

    // 改进版
    public int search2(int[] nums, int target) {
        int i = 0, j = nums.length;
        while (i < j) {
            int m = (i + j) >>> 1;
            if (target < nums[m]) {
                j = m;
            } else if (target > nums[m]) {
                i = m + 1;
            } else {
                return m;
            }
        }
        return -1;
    }

    // 基础版
    public int search3(int[] nums, int target) {
        int i = 0, j = nums.length - 1;
        while (i <= j) {
            int m = (i + j) >>> 1;
            if (target < nums[m]) {
                j = m - 1;
            } else if (target > nums[m]) {
                i = m + 1;
            } else {
                return m;
            }
        }
        return -1;
    }
}
