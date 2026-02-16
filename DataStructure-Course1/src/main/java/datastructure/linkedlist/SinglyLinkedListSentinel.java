package datastructure.linkedlist;

import java.util.Iterator;
import java.util.function.Consumer;

/**
 * 单向链表(带哨兵)
 */
public class SinglyLinkedListSentinel implements Iterable<Integer> {
    private Node head = new Node(666, null); // 头指针

    /**
     * 节点类
     */
    private static class Node {
        int value; // 值
        Node next; // 下一个节点指针

        public Node(int value, Node next) {
            this.value = value;
            this.next = next;
        }
    }

    /**
     * 向链表头部添加
     * @param value 待添加值
     */
    public void addFirst(int value) {
        // 1.链表为空
        // head.next = new Node(value, null);
        // 2. 链表非空
        head.next = new Node(value, head.next);

        // 也可直接调insert方法
        // insert(0, value);
    }

    /**
     * 遍历链表1
     * @param consumer 要执行的操作
     */
    public void loop1(Consumer<Integer> consumer) {
        Node pointer = head.next;
        while (pointer != null) {
            consumer.accept(pointer.value);
            pointer = pointer.next;
        }
    }

    /**
     * 遍历链表2
     * @param consumer 要执行的操作
     */
    public void loop2(Consumer<Integer> consumer) {
        for (Node pointer = head.next; pointer != null; pointer = pointer.next) {
            consumer.accept(pointer.value);
        }
    }

    /**
     * 遍历链表3——使用迭代器
     * @return
     */
    @Override
    public Iterator<Integer> iterator() {
        // 匿名内部类
        return new Iterator<>() {
            Node pointer = head.next;

            @Override
            public boolean hasNext() { // 是否有下一个元素
                return pointer != null;
            }

            @Override
            public Integer next() { // 返回当前值, 并指向下一个元素
                Integer value = pointer.value;
                pointer = pointer.next;
                return value;
            }
        };

        // return new NodeIterator();
    }

    // 带名字内部类
    private class NodeIterator implements Iterator<Integer> {
        Node p = head.next;

        @Override
        public boolean hasNext() { // 是否有下一个元素
            return p != null;
        }

        @Override
        public Integer next() { // 返回当前值, 并指向下一个元素
            int value = p.value;
            p = p.next;
            return value;
        }
    }

    // 获取最后一个节点
    private Node findLast() {
        Node pointer = head;
        while (pointer.next != null) {
            pointer = pointer.next;
        }
        return pointer;
    }

    /**
     * 向链表尾部添加
     * @param value 待添加值
     */
    public void addLast(int value) {
        Node last = findLast();
        last.next = new Node(value, null);
    }

    // 根据索引获取节点
    private Node findNode(int index) {
        int i = -1;
        Node pointer = head;
        while (pointer != null) {
            if (i == index) {
                return pointer;
            }
            i++;
            pointer = pointer.next;
        }
        return null; // 没有找到
    }

    private Node findNode2(int index) {
        int i = -1;
        for (Node pointer = head; pointer != null; pointer = pointer.next, i++) {
            if (i == index) {
                return pointer;
            }
        }
        return null; // 没有找到
    }

    /**
     * 根据索引查找
     * @param index 索引
     * @return 找到, 返回该索引位置节点的值
     * @throws IllegalArgumentException 找不到, 抛出 index 非法异常
     */
    public int get(int index) {
        Node node = findNode(index);
        if (node == null) {
            throw illegalIndex(index);
        }
        return node.value;
    }

    private IllegalArgumentException illegalIndex(int index) {
        return new IllegalArgumentException(String.format("Index [%d] is illegal", index));
    }

    /**
     * 向索引位置插入
     * @param index 索引
     * @param value 待插入值
     * @throws IllegalArgumentException 找不到, 抛出 index 非法异常
     */
    public void insert(int index, int value) {
        Node pre = findNode(index - 1); // 找到上一个节点
        if (pre == null) { // 找不到
            throw illegalIndex(index);
        }
        pre.next = new Node(value, pre.next);
    }

    /**
     * 删除第一个
     * @throws IllegalArgumentException 如果不存在, 抛出 index 非法异常
     */
    public void removeFirst() {
        if (head.next == null) {
            throw illegalIndex(head.value);
        }
        head.next = head.next.next;

        // 也可直接调用remove方法
        // remove(0);
    }

    /**
     * 从索引位置删除
     * @param index 索引
     * @throws IllegalArgumentException 找不到, 抛出 index 非法异常
     */
    public void remove(int index) {
        Node prev = findNode(index - 1); // 上一个节点
        if (prev == null) {
            throw illegalIndex(index);
        }

        Node removed = prev.next; // 被删除的节点
        if (removed == null) {
            throw illegalIndex(index);
        }

        prev.next = removed.next;
    }

    // remove方法的简洁写法
    public void remove2(int index) {
        Node prev = findNode(index - 1);
        Node removed;
        if (prev != null && (removed = prev.next) != null) {
            prev.next = removed.next;
        } else {
            throw illegalIndex(index);
        }
    }
}
