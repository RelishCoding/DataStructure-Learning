package datastructure.linkedlist;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * 测试单链表
 */
public class SinglyLinkedListTest {
    @Test
    @DisplayName("测试 addFirst 和遍历")
    public void testAddFirstAndReverse() {
        SinglyLinkedList list = new SinglyLinkedList();
        list.addFirst(1);
        list.addFirst(2);
        list.addFirst(3);
        list.addFirst(4);

        assertIterableEquals(List.of(4, 3, 2, 1), list);

        // 测试遍历1
        list.loop1(value -> System.out.print(value + " "));
        System.out.println();

        // 测试遍历2
        list.loop2(value -> System.out.print(value + " "));
        System.out.println();

        // 测试遍历3
        for (Integer value : list) {
            System.out.print(value + " ");
        }
    }

    private SinglyLinkedList getLinkedList() {
        SinglyLinkedList list = new SinglyLinkedList();
        list.addLast(1);
        list.addLast(2);
        list.addLast(3);
        list.addLast(4);
        return list;
    }

    @Test
    @DisplayName("测试 addLast")
    public void testAddLast() {
        SinglyLinkedList list = getLinkedList();
        assertIterableEquals(List.of(1, 2, 3, 4), list);
    }

    @Test
    @DisplayName("测试 get")
    public void testGet() {
        SinglyLinkedList list = getLinkedList();
        int i = list.get(2);
        System.out.println(i);
        assertEquals(4, list.get(3));
        assertThrows(IllegalArgumentException.class, () -> list.get(10));
    }

    @Test
    @DisplayName("测试 insert")
    public void testInsert() {
        SinglyLinkedList list = getLinkedList();

        list.insert(2, 5);
        assertIterableEquals(List.of(1, 2, 5, 3, 4), list);

        list.insert(5, 6);
        assertIterableEquals(List.of(1, 2, 5, 3, 4, 6), list);

        list.insert(0, 7);
        assertIterableEquals(List.of(7, 1, 2, 5, 3, 4, 6), list);

        for (Integer value : list) {
            System.out.print(value + " ");
        }
        System.out.println();

        // list.insert(10, 8); // illegal index
        assertThrows(IllegalArgumentException.class, () -> list.insert(10, 8));
    }

    @Test
    @DisplayName("测试 removeFirst")
    public void testRemoveFirst() {
        SinglyLinkedList list = getLinkedList();

        list.removeFirst();
        assertIterableEquals(List.of(2, 3, 4), list);

        list.removeFirst();
        assertIterableEquals(List.of(3, 4), list);

        list.removeFirst();
        assertIterableEquals(List.of(4), list);

        list.removeFirst();
        assertIterableEquals(List.of(), list);

        assertThrows(IllegalArgumentException.class, list::removeFirst);
    }

    @Test
    @DisplayName("测试 remove")
    public void testRemove() {
        SinglyLinkedList list = getLinkedList();

        list.remove(2);
        assertIterableEquals(List.of(1, 2, 4), list);

        list.remove(0);
        assertIterableEquals(List.of(2, 4), list);

        // list.remove(5); // illegal
        assertThrows(IllegalArgumentException.class, () -> list.remove(5));

        // list.remove(2); // illegal
        assertThrows(IllegalArgumentException.class, () -> list.remove(2));
    }

    @Test
    @DisplayName("测试递归遍历")
    public void testLoop4() {
        SinglyLinkedList list = getLinkedList();
        // list.loop4();
        list.loop4(value -> System.out.println("before: " + value),
                value -> System.out.println("after: " + value));
    }
}
