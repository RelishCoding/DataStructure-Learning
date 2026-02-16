package datastructure.array;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * 测试动态数组相关方法
 */
public class DynamicArrayTest {
    @Test
    @DisplayName("测试添加")
    public void testAdd() {
        DynamicArray dynamicArray = new DynamicArray();
        dynamicArray.addLast(1);
        dynamicArray.addLast(2);
        dynamicArray.addLast(3);
        dynamicArray.addLast(4);
        dynamicArray.addLast(5);

        dynamicArray.add(2, 6);

        for (int i = 0; i < 6; i++) {
            System.out.println(dynamicArray.get(i));
        }
        assertEquals(1, dynamicArray.get(0));
        assertEquals(2, dynamicArray.get(1));
        assertEquals(6, dynamicArray.get(2));
        assertEquals(3, dynamicArray.get(3));
        assertEquals(4, dynamicArray.get(4));
        assertEquals(5, dynamicArray.get(5));
    }

    @Test
    @DisplayName("测试遍历1")
    public void testTraverse1() {
        DynamicArray dynamicArray = new DynamicArray();
        dynamicArray.addLast(1);
        dynamicArray.addLast(2);
        dynamicArray.addLast(3);
        dynamicArray.addLast(4);

        // dynamicArray.forEach();
        dynamicArray.forEach1(element -> System.out.println(element));
    }

    @Test
    @DisplayName("测试遍历2")
    public void testTraverse2() {
        DynamicArray dynamicArray = new DynamicArray();
        dynamicArray.addLast(1);
        dynamicArray.addLast(2);
        dynamicArray.addLast(3);
        dynamicArray.addLast(4);

        for (Integer element : dynamicArray) {
            System.out.println(element);
        }
        assertIterableEquals(List.of(1, 2, 3, 4), dynamicArray);
    }

    @Test
    @DisplayName("测试遍历3")
    public void testTraverse3() {
        DynamicArray dynamicArray = new DynamicArray();
        dynamicArray.addLast(1);
        dynamicArray.addLast(2);
        dynamicArray.addLast(3);
        dynamicArray.addLast(4);

        dynamicArray.forEach3().forEach(element -> System.out.println(element));
    }

    @Test
    @DisplayName("测试删除")
    public void testRemove() {
        DynamicArray dynamicArray = new DynamicArray();
        dynamicArray.addLast(1);
        dynamicArray.addLast(2);
        dynamicArray.addLast(3);
        dynamicArray.addLast(4);
        dynamicArray.addLast(5);

        int removed = dynamicArray.remove(2);
        System.out.println(removed);
        System.out.println("------------------");
        assertEquals(3, removed);

        dynamicArray.forEach3().forEach(element -> System.out.println(element));
        assertIterableEquals(List.of(1, 2, 4, 5), dynamicArray);

        int remove = dynamicArray.remove(3);
        assertEquals(5, remove);
        assertIterableEquals(List.of(1, 2, 4), dynamicArray);
    }

    @Test
    @DisplayName("测试扩容")
    public void testGrow() {
        DynamicArray dynamicArray = new DynamicArray();
        for (int i = 0; i < 9; i++) {
            dynamicArray.addLast(i + 1);
        }
        assertIterableEquals(List.of(1, 2, 3, 4, 5, 6, 7, 8, 9), dynamicArray);
    }
}
