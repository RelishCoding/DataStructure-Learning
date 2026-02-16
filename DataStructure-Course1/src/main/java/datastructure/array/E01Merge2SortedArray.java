package datastructure.array;

import java.util.Arrays;

/**
 * 合并两个有序数组 (LeetCode 88 题改)
 */
public class E01Merge2SortedArray {
    public static void main(String[] args) {
        int[] a1 = {1, 5, 6, 2, 4, 10, 11};
        int[] a2 = new int[a1.length];

        // 测试方法一
        merge(a1, 0, 2, 3, 6, a2, 0);
        System.out.println(Arrays.toString(a2));
        System.arraycopy(a2, 0, a1, 0, a2.length);
        System.out.println(Arrays.toString(a1));

        // 测试方法二
        merge(a1, 0, 2, 3, 6, a2);
        System.out.println(Arrays.toString(a2));
    }

    // 方法二，非递归版本
    public static void merge(int[] a1, int i, int iEnd, int j, int jEnd, int[] a2) {
        int k = 0;
        while (i <= iEnd && j <= jEnd) {
            if (a1[i] < a1[j]) {
                a2[k] = a1[i];
                i++;
            } else {
                a2[k] = a1[j];
                j++;
            }
            k++;
        }
        if (i > iEnd) {
            System.arraycopy(a1, j, a2, k, jEnd - j + 1);
        }
        if (j > jEnd) {
            System.arraycopy(a1, i, a2, k, iEnd - i + 1);
        }
    }

    /*
         merge([1,5,6] [2,4,10,11], a2=[]) {
           merge([5,6] [2,4,10,11], a2=[1]) {
             merge([5,6] [4,10,11], a2=[1,2]) {
               merge([5,6] [10,11], a2=[1,2,4]) {
                 merge([6] [10,11], a2=[1,2,4,5]) {
                   merge([] [10,11], a2=[1,2,4,5,6]) {
                     // 拷贝10和11到a2
                     merge([], [], a2=[1,2,4,5,6,10,11]) {
     */
    /**
     * 方法一，递归版本
     * @param a1 原始数组
     * @param i 第一个有序区间的起点
     * @param iEnd 第一个有序区间的终点
     * @param j 第二个有序区间的起点
     * @param jEnd 第二个有序区间的终点
     * @param a2 结果数组
     * @param k 结果数组的索引
     */
    public static void merge(int[] a1, int i, int iEnd, int j, int jEnd, int[] a2, int k) {
        if (i > iEnd) {
            System.arraycopy(a1, j, a2, k, jEnd - j + 1);
            return;
        }
        if (j > jEnd) {
            System.arraycopy(a1, i, a2, k, iEnd - i + 1);
            return;
        }

        if (a1[i] < a1[j]) {
            a2[k] = a1[i];
            merge(a1, i + 1, iEnd, j, jEnd, a2, k + 1);
        } else {
            a2[k] = a1[j];
            merge(a1, i, iEnd, j + 1, jEnd, a2, k + 1);
        }
    }
}
