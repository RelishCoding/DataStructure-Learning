package datastructure.linkedlist;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * 测试带哨兵的单链表
 */
public class SinglyLinkedListSentinelTest {
    private SinglyLinkedListSentinel getLinkedList() {
        SinglyLinkedListSentinel list = new SinglyLinkedListSentinel();
        list.addLast(1);
        list.addLast(2);
        list.addLast(3);
        list.addLast(4);
        return list;
    }

    @Test
    @DisplayName("测试 addLast")
    public void testAddLast() {
        SinglyLinkedListSentinel list = getLinkedList();
        assertIterableEquals(List.of(1, 2, 3, 4), list);
    }

    @Test
    @DisplayName("测试 get")
    public void testGet() {
        SinglyLinkedListSentinel list = getLinkedList();
        assertEquals(3, list.get(2));
        assertThrows(IllegalArgumentException.class, () -> list.get(10));
    }

    @Test
    @DisplayName("测试 insert")
    public void testInsert() {
        SinglyLinkedListSentinel list = getLinkedList();
        list.insert(0, 5);
        assertIterableEquals(List.of(5, 1, 2, 3, 4), list);

        list.insert(2, 6);
        assertIterableEquals(List.of(5, 1, 6, 2, 3, 4), list);

        list.insert(6, 7);
        assertIterableEquals(List.of(5, 1, 6, 2, 3, 4, 7), list);

        assertThrows(IllegalArgumentException.class, () -> list.insert(10, 8));
    }

    @Test
    @DisplayName("测试 addFirst")
    public void testAddFirst() {
        SinglyLinkedListSentinel list = getLinkedList();
        list.addFirst(5);
        assertIterableEquals(List.of(5, 1, 2, 3, 4), list);

        SinglyLinkedListSentinel list2 = new SinglyLinkedListSentinel();
        list2.addFirst(1);
        assertIterableEquals(List.of(1), list2);
    }

    @Test
    @DisplayName("测试 remove")
    public void testRemove() {
        SinglyLinkedListSentinel list = getLinkedList();
        list.remove(2);
        assertIterableEquals(List.of(1, 2, 4), list);

        list.remove2(0);
        assertIterableEquals(List.of(2, 4), list);

        assertThrows(IllegalArgumentException.class, () -> list.remove(5));

        assertThrows(IllegalArgumentException.class, () -> list.remove(2));
    }

    @Test
    @DisplayName("测试 removeFirst")
    public void testRemoveFirst() {
        SinglyLinkedListSentinel list = getLinkedList();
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
}
