// LIFO Stack implemented from scratch using a singly linked list
public class CompletedOrderStack {

    private static class Node {
        CompletedOrderRecord data;
        Node next;

        Node(CompletedOrderRecord data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node top;
    private int count;

    public CompletedOrderStack() {
        this.top = null;
        this.count = 0;
    }

    // Pushes a completed order record onto the top of the stack - O(1)
    public void push(CompletedOrderRecord record) {
        Node newNode = new Node(record);
        newNode.next = top;
        top = newNode;
        count++;
    }

    // Removes and returns the most recent record from the top of the stack - O(1)
    public CompletedOrderRecord pop() {
        if (top == null) {
            return null;
        }
        CompletedOrderRecord popped = top.data;
        top = top.next;
        count--;
        return popped;
    }

    // Returns the top record without removing it - O(1)
    public CompletedOrderRecord peek() {
        if (top == null) {
            return null;
        }
        return top.data;
    }

    // Prints all records in the stack from top (most recent) to bottom
    public void printStack() {
        if (top == null) {
            System.out.println("Completed order stack is empty.");
            return;
        }
        Node current = top;
        while (current != null) {
            System.out.println("  " + current.data);
            current = current.next;
        }
    }

    public int size() {
        return count;
    }
}