// Singly Linked List

import java.util.*;
public class Linked_List {
    int size;
    Linked_List() {
        this.size = 0;
    }
    Node head;
    class Node {
        String data;
        Node next;

        Node(String data) {
            this.data = data;
            this.next = null;
            size++;
        }
    }

    // add - first

    public void addFirst(String data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
            return;
        }
        newNode.next = head;
        head = newNode;
    }

    // add - last

    public void addLast(String data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
            return;
        }
        Node currNode = head;
        while (currNode.next != null) {
            currNode = currNode.next;
        }
        currNode.next = newNode;
    }

    // add - mid

    public void addMid(String data, String value) {
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
            return;
        }
        Node currNode = head;
        while (currNode.next != null) {
            if (currNode.data == value) {
                newNode.next = currNode.next;
                currNode.next = newNode;
            }
            currNode = currNode.next;
        }
    }

    // print list

    public void printList() {
        if (head == null) {
            System.out.println("list is empty");
            return;
        }
        Node currNode = head;
        while (currNode != null) {
            System.out.print(currNode.data + " -> ");
            currNode = currNode.next;
        }
        System.out.println("NULL");
    }

    // delete - first

    public void deleteFirst() {
        size--;
        if (head == null) {
            System.out.println("list is empty");
            return;
        }
        head = head.next;
    }

    // delete - last

    public void deleteLast() {
        size--;
        if (head == null) {
            System.out.println("list is empty");
            return;
        }

        if (head.next == null) {
            head = null;
            return;
        }

        Node secondLast = head;
        Node lastNode = head.next;
        while (lastNode.next != null) {
            lastNode = lastNode.next;
            secondLast = secondLast.next;
        }
        secondLast.next = null;
    }

    // delete - mid

    public void deleteMid(String value) {
        Node secondLast = head;
        Node lastNode = head.next;
        while (lastNode.next != null) {
            if (lastNode.data == value) {
                secondLast.next = lastNode.next;
                lastNode.next = null;
                return;
            }
            lastNode = lastNode.next;
            secondLast = secondLast.next;
        }
    }


    public int getSize() {
        return size;
    }

    public static void main(String[] args) {
        System.out.println("kuldeep");
        Linked_List list = new Linked_List();
        list.addFirst("a");
        list.addFirst("is");
        list.addFirst("this");
        list.addLast("linked list");
        list.printList();
        System.out.println(list.getSize());

        list.addMid("of", "is");
        list.printList();

        list.deleteMid("of");
        list.printList();

        list.deleteFirst();
        list.printList();
        list.deleteLast();
        list.printList();
        System.out.println(list.getSize());

        LinkedList<String> List = new LinkedList<String>();
        List.add("kuldeep");
        List.addFirst("is");
        List.addFirst("my name");
        List.add(1, "kumar");
        System.out.println(List);
        System.out.println(List.size());

        for (int i = 0; i < List.size(); i++) {
            System.out.print(List.get(i) + " -> ");
        }
        System.out.println("null");

        List.remove(1);
        System.out.println(List);
        List.removeLast();
        System.out.println(List);

    }
}
