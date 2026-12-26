// Singly linked list to keep track of active restaurant orders
public class OrderList {

    // Inner node class for the linked list
    static class Node {
        Order data;
        Node next;

        Node(Order data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node head;
    private Node tail;
    private int size;

    public OrderList() {
        this.head = null;
        this.tail = null;
        this.size = 0;
    }

    // Adds a new order to the end of the list in O(1) time
    public void addOrder(Order o) {
        Node newNode = new Node(o);
        if (head == null) {
            head = newNode;
            tail = newNode;
        } else {
            tail.next = newNode;
            tail = newNode;
        }
        size++;
    }

    // Removes an order by its orderId in O(n) time
    public boolean removeOrder(int id) {
        if (head == null) {
            return false;
        }

        // Check if the head node is the one to remove
        if (head.data.getOrderId() == id) {
            head = head.next;
            if (head == null) {
                tail = null;
            }
            size--;
            return true;
        }

        Node current = head;
        while (current.next != null) {
            if (current.next.data.getOrderId() == id) {
                if (current.next == tail) {
                    tail = current;
                }
                current.next = current.next.next;
                size--;
                return true;
            }
            current = current.next;
        }
        return false;
    }

    // Searches for an order by orderId and returns it if found
    public Order findOrder(int id) {
        Node current = head;
        while (current != null) {
            if (current.data.getOrderId() == id) {
                return current.data;
            }
            current = current.next;
        }
        return null;
    }

    // Prints all orders currently stored in the list
    public void printList() {
        if (head == null) {
            System.out.println("Order list is currently empty.");
            return;
        }
        Node current = head;
        while (current != null) {
            System.out.println("  " + current.data);
            current = current.next;
        }
    }

    // Helper methods needed later for Task 4 sorting
    public Node getHead() {
        return head;
    }

    public void setHead(Node head) {
        this.head = head;
        Node temp = head;
        if (temp == null) {
            this.tail = null;
            return;
        }
        while (temp.next != null) {
            temp = temp.next;
        }
        this.tail = temp;
    }

    public int getSize() {
        return size;
    }
}