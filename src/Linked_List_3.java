// Circular Linked List (2-way)

public class Linked_List_3 {
    Node head;
    Node tail;
    class Node {
        int data;
        Node next;
        Node prev;

        Node(int data) {
            this.data = data;
            this.next = null;
            this.prev = null;
        }
    }

    // add - first

    public void addFirst(int data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = tail = newNode;
            tail.next = head;
            return;
        }

        newNode.next = head;
        head.prev = newNode;
        head = newNode;
        tail.next = head;
    }

    // add - last

    public void addLast(int data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = tail = newNode;
            tail.next = head;
            return;
        }

        newNode.next = head;
        newNode.prev = tail;
        tail.next = newNode;
        tail = newNode;

    }

    // add - mid

    public void addMid(int data, int value) {
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
            return;
        }
        Node currNode = head;
        while (currNode.next != head) {
            if (currNode.data == value) {
                newNode.next = currNode.next;
                currNode.next.prev = newNode;
                newNode.prev = currNode;
                currNode.next = newNode;
                return;
            }
            currNode = currNode.next;
        }
        addLast(data);
    }

    // delete
    public void deleteMid(int value) {
        if (head == null) return;
        else if (head == tail) {
            head = tail = null;
            return;
        }
        else {
            Node currNode = head;
            if (currNode.data == value) {
                head = head.next;
                head.prev = null;
                tail.next = head;
                return;
            }

            while (currNode.next != head) {
                if (currNode.data == value) {
                    currNode.prev.next = currNode.next;
                    currNode.next.prev = currNode.prev;
                    return;
                }
                currNode = currNode.next;
            }

            if (currNode.data == value) {
                tail = currNode.prev;
                tail.next = head;
            }
        }

    }

    public void printList() {
        if (head == null) {
            System.out.println("list is empty");
            return;
        }
        System.out.print(head.data + " <-> ");
        Node currNode = head.next;
        while (currNode != head) {
            System.out.print(currNode.data + " <-> ");
            currNode = currNode.next;
        }
        System.out.println(currNode.data);
    }
    public static void main(String[] args) {
        Linked_List_3 list = new Linked_List_3();

        list.addLast(1);
        list.addLast(2);
        list.addLast(3);
        list.addLast(4);
        list.addLast(5);
        list.printList();

        list.addMid(7, 3);
        list.printList();

        list.deleteMid(5);
        list.printList();
    }
}
