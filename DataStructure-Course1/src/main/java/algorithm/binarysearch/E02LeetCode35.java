package algorithm.binarysearch;

/**
 * LeetCode 35 搜索插入位置
 */
public class E02LeetCode35 {
    // 参考JDK中关于二分查找的实现
    public int searchInsert1(int[] nums, int target) {
        int low = 0;
        int high = nums.length - 1;

        while (low <= high) {
            int mid = (low + high) >>> 1;
            long midVal = nums[mid];

            if (midVal < target)
                low = mid + 1;
            else if (midVal > target)
                high = mid - 1;
            else
                return mid;
        }
        return low;
    }

    // leftmost版
    public int searchInsert2(int[] nums, int target) {
        int i = 0, j = nums.length - 1;
        while (i <= j) {
            int m = (i + j) >>> 1;
            if (target <= nums[m]) {
                j = m - 1;
            } else {
                i = m + 1;
            }
        }
        return i;
    }

    // 二分查找平衡版略改
    public int searchInsert(int[] nums, int target) {
        int i = 0, j = nums.length;
        while (1 < j - i) {
            int mid = (i + j) >>> 1;
            if (target < nums[mid]) {
                j = mid;
            } else {
                i = mid;
            }
        }
        return (target <= nums[i]) ? i : i + 1;
    }
}
