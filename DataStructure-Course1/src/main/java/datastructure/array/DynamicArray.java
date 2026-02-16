package datastructure.array;

import java.util.Arrays;
import java.util.Iterator;
import java.util.function.Consumer;
import java.util.stream.IntStream;

/**
 * 动态数组
 */
public class DynamicArray implements Iterable<Integer> {
    private int size = 0; // 逻辑大小
    private int capacity = 8; // 容量
    // private int[] array = new int[capacity];
    private int[] array = {}; // 懒惰初始化

    /**
     * 向最后位置 [size] 添加元素
     * @param element 待添加元素
     */
    public void addLast(int element) {
        // array[size] = element;
        // size++;
        add(size, element);
    }

    /**
     * 向 [0 .. size] 位置添加元素
     * @param index   索引位置
     * @param element 待添加元素
     */
    public void add(int index, int element) {
        checkAndGrow();

        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException();
        }

        /*if (index >= 0 && index < size) {
            System.arraycopy(array, index, array, index + 1, size - index);
            array[index] = element;
            size++;
        } else if (index == size) { // 相当于addLast
            array[size] = element;
            size++;
        }*/

        // 简化写法
        if (index >= 0 && index < size) {
            // 向后挪动, 空出待插入位置
            System.arraycopy(array, index, array, index + 1, size - index);
        }
        array[index] = element;
        size++;
    }

    private void checkAndGrow() {
        // 容量检查
        if (0 == size) {
            array = new int[capacity];
        } else if (size == capacity) {
            // 进行扩容1.5倍
            capacity += capacity >> 1;
            int[] newArray = new int[capacity];
            System.arraycopy(array, 0, newArray, 0, size);
            array = newArray;
        }
    }

    /**
     * 查询元素
     * @param index 索引位置, 在 [0..size) 区间内
     * @return 该索引位置的元素
     */
    public int get(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException();
        }
        return array[index];
    }

    /**
     * 遍历方法1
     * @param consumer 遍历要执行的操作, 入参: 每个元素
     */
    public void forEach1(Consumer<Integer> consumer) {
        for (int i = 0; i < size; i++) {
            // System.out.print(array[i] + " ");
            // 提供array[i]，接受的返回值为void，所以用Consumer
            consumer.accept(array[i]);
        }
    }

    /**
     * 遍历方法2 - 迭代器遍历
     */
    @Override
    public Iterator<Integer> iterator() {
        return new Iterator<>() {
            int i = 0;

            // 有没有下一个元素
            @Override
            public boolean hasNext() {
                return i < size;
            }

            // 返回当前元素,并移动到下一个元素
            @Override
            public Integer next() {
                return array[i++];
            }
        };
    }

    /**
     * 遍历方法3 - stream 遍历
     * @return stream 流
     */
    public IntStream forEach3() {
        return IntStream.of(Arrays.copyOfRange(array, 0, size));
    }

    /**
     * 从 [0 .. size) 范围删除元素
     * @param index 索引位置
     * @return 被删除元素
     */
    public int remove(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException();
        }
        int removed = array[index];
        // 删除最后一个元素时不用移动任何元素
        if (index < size - 1) {
            System.arraycopy(array, index + 1, array, index, size - index - 1);
        }
        size--;
        return removed;
    }
}
