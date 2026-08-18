// Queue using Linked List

import java.util.*;
import java.util.Queue;

public class Queue_3 {
    Node head;
    Node tail;
    class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }
    public boolean isEmpty() {
        return head == null && tail == null;
    }
    public void add(int data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = tail = newNode;
            return;
        }
        tail.next = newNode;
        tail = newNode;
    }
    public int remove() {
        if (isEmpty()) return -1;
        if (head == tail) {
            tail = null;
        }
        int front = head.data;
        head = head.next;
        return front;
    }
    public int peek() {
        if (isEmpty()) return -1;
        return head.data;
    }

    public static void main(String[] args) {
        Queue_3 q = new Queue_3();
//        Queue<Integer> q = new LinkedList<>();
//        Queue<Integer> q = new ArrayDeque<>();
        q.add(1);
        q.add(2);
        q.add(3);
        q.add(4);
        q.add(5);

        while (!q.isEmpty()) {
            System.out.println(q.peek());
            q.remove();
        }

    }
}
