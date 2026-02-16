package algorithm.binarysearch;

/**
 * 二分查找的各种版本
 */
public class BinarySearch {
    /**
     * 二分查找基础版
     * @param a      待查找的升序数组
     * @param target 待查找的目标值
     * @return 找到则返回索引，找不到返回 -1
     */
    public static int binarySearchBasic(int[] a, int target) {
        // 设置指针和初值
        int i = 0, j = a.length - 1;
        while (i <= j) { // 范围内有东西
            //int m = (i + j) / 2;
            int m = (i + j) >>> 1;
            if (target < a[m]) { // 目标在左边
                j = m - 1;
            } else if (a[m] < target) { // 目标在右边
                i = m + 1;
            } else { // 找到了
                return m;
            }
        }
        return -1;
    }

    /**
     * 二分查找改动版
     * @param a      待查找的升序数组
     * @param target 待查找的目标值
     * @return 找到则返回索引，找不到返回 -1
     */
    public static int binarySearchAlternative(int[] a, int target) {
        int i = 0, j = a.length;
        while (i < j) {
            int m = (i + j) >>> 1;
            if (target < a[m]) { // 目标在左边
                j = m;
            } else if (a[m] < target) { // 目标在右边
                i = m + 1;
            } else { // 找到了
                return m;
            }
        }
        return -1;
    }

    /**
     * 二分查找平衡版
     * @param a      待查找的升序数组
     * @param target 待查找的目标值
     * @return 找到则返回索引，找不到返回-1
     */
    public static int binarySearchBalance(int[] a, int target) {
        int i = 0, j = a.length;
        while (1 < j - i) {        // 范围内待查找的元素个数 > 1 时
            int m = (i + j) >>> 1;
            if (target < a[m]) {   // 目标在左边
                j = m;
            } else {               // 目标在 m 或右边
                i = m;
            }
        }
        /*if (a[i] == target) {
            return i;
        } else {
            return -1;
        }*/
        return (a[i] == target) ? i : -1;
    }

    /**
     * 二分查找 Leftmost
     * @param a      待查找的升序数组
     * @param target 待查找的目标值
     * @return 找到则返回最靠左索引，找不到返回-1
     */
    public static int binarySearchLeftmost1(int[] a, int target) {
        int i = 0, j = a.length - 1;
        int candidate = -1;
        while (i <= j) {
            int m = (i + j) >>> 1;
            if (target < a[m]) {
                j = m - 1;
            } else if (a[m] < target) {
                i = m + 1;
            } else {
                candidate = m; // 记录候选位置
                j = m - 1;     // 继续向左
            }
        }
        return candidate;
    }

    /**
     * 二分查找 Rightmost
     * @param a      待查找的升序数组
     * @param target 待查找的目标值
     * @return 找到则返回最靠右索引，找不到返回 -1
     */
    public static int binarySearchRightmost1(int[] a, int target) {
        int i = 0, j = a.length - 1;
        int candidate = -1;
        while (i <= j) {
            int m = (i + j) >>> 1;
            if (target < a[m]) {
                j = m - 1;
            } else if (a[m] < target) {
                i = m + 1;
            } else {
                candidate = m;
                i = m + 1;
            }
        }
        return candidate;
    }

    /**
     * 二分查找 Leftmost 改动版
     * @param a      待查找的升序数组
     * @param target 待查找的目标值
     * @return 返回 >= target 的最靠左索引
     */
    public static int binarySearchLeftmost2(int[] a, int target) {
        int i = 0, j = a.length - 1;
        while (i <= j) {
            int m = (i + j) >>> 1;
            if (target <= a[m]) {
                j = m - 1;
            } else {
                i = m + 1;
            }
        }
        return i;
    }

    /**
     * 二分查找 Rightmost 改动版
     * @param a      待查找的升序数组
     * @param target 待查找的目标值
     * @return 返回 <= target 的最靠右索引
     */
    public static int binarySearchRightmost2(int[] a, int target) {
        int i = 0, j = a.length - 1;
        while (i <= j) {
            int m = (i + j) >>> 1;
            if (target < a[m]) {
                j = m - 1;
            } else {
                i = m + 1;
            }
        }
        return i - 1;
    }
}
