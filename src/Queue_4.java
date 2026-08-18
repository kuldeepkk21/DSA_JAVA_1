// DeQueue using Linked List

public class Queue_4 {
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
        return head == null;
    }
    public void addLast(int data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = tail = newNode;
            return;
        }
        tail.next = newNode;
        tail = newNode;
    }
    public void addFirst(int data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = tail = newNode;
            return;
        }
        newNode.next = head;
        head = newNode;
    }
    public int removeFirst() {
        if (isEmpty()) return -1;
        if (head == tail) {
            tail = null;
        }
        int front = head.data;
        head = head.next;
        return front;
    }
    public int removeLast() {
        if (isEmpty()) return -1;
        if (head == tail) {
            tail = null;
        }
        int rear = tail.data;
        Node secondLast = head;
        Node lastNode = head.next;
        while (lastNode.next != null) {
            lastNode = lastNode.next;
            secondLast = secondLast.next;
        }
        secondLast.next = null;
        tail = secondLast;
        return rear;
    }
    public int peek() {
        if (isEmpty()) return -1;
        return head.data;
    }

    public static void main(String[] args) {
        Queue_4 q = new Queue_4();
        q.addLast(1);
        q.addLast(2);
        q.addLast(3);
        q.addLast(4);
        q.addFirst(30);
        q.addFirst(20);
        q.addFirst(10);
        q.removeLast();
        q.removeLast();
        q.removeFirst();

        while (!q.isEmpty()) {
            System.out.println(q.peek());
            q.removeFirst();
        }
    }
}
