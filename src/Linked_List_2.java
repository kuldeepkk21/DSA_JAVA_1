// Doubly Linked List

public class Linked_List_2 {
    int size;
    Linked_List_2() {
        this.size = 0;
    }
    Node head;
    class Node {
        int data;
        Node next;
        Node prev;

        Node(int data) {
            this.data = data;
            this.next = null;
            this.prev = null;
            size++;
        }
    }

    // add - first

    public void addFirst(int data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
            return;
        }

        newNode.next = head;
        head.prev = newNode;
        head = newNode;

    }

    // add - last

    public void addLast(int data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
            return;
        }
        Node currNode = head;
        while (currNode.next != null) {
            currNode = currNode.next;
        }
        currNode.next = newNode ;
        newNode.prev = currNode;

    }

    // add - mid

    public void addMid(int data, int value) {
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
            return;
        }
        Node currNode = head;
        while (currNode.next != null) {
            if (currNode.data == value) {
                newNode.next = currNode.next;
                currNode.next.prev = newNode;
                newNode.prev = currNode;
                currNode.next = newNode;
            }
            currNode = currNode.next;
        }
    }

    // delete

    public void deleteMid(int value) {
        size--;
        Node currNode = head;
        if (currNode.data == value) {
            head = head.next;
            head.prev = null;
            return;
        }
        else {
            while (currNode.next != null) {
                if (currNode.data == value) {
                    currNode.prev.next = currNode.next;
                    currNode.next.prev = currNode.prev;
                    return;
                }
                currNode = currNode.next;
            }
        }
        if (currNode.data == value) {
            currNode.prev.next = null;
        }
    }

    public void printList() {
        if (head == null) {
            System.out.println("list is empty");
            return;
        }
        Node currNode = head;
        while (currNode != null) {
            System.out.print(currNode.data + " <-> ");
            currNode = currNode.next;
        }
        System.out.println("NULL");
    }

    public int getSize() {
        return size;
    }

    public static void main(String[] args) {
        Linked_List_2 list = new Linked_List_2();
        list.addFirst (10);
        list.addFirst(5);
        list.addLast(15);
        list.addLast(20);
        list.addLast(25);
        list.addLast(30);
        list.addLast(35);

        list.printList();
        System.out.println(list.getSize());
        list.addMid(12, 10);
        list.printList();
        System.out.println(list.getSize());

        list.deleteMid(35);
        list.printList();
        System.out.println(list.getSize());

    }
}
