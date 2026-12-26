// FIFO Queue implemented from scratch using a singly linked list
public class FoodQueue {

    private static class Node {
        FoodRequest data;
        Node next;

        Node(FoodRequest data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node front;
    private Node rear;
    private int count;

    public FoodQueue() {
        this.front = null;
        this.rear = null;
        this.count = 0;
    }

    // Adds a food preparation request to the rear of the queue - O(1)
    public void enqueue(FoodRequest request) {
        Node newNode = new Node(request);
        if (rear == null) {
            front = newNode;
            rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }
        count++;
    }

    // Removes and returns the first request from the front of the queue - O(1)
    public FoodRequest dequeue() {
        if (front == null) {
            return null;
        }
        FoodRequest removed = front.data;
        front = front.next;
        if (front == null) {
            rear = null;
        }
        count--;
        return removed;
    }

    // Returns the number of requests currently waiting in the queue - O(1)
    public int size() {
        return count;
    }

    // Prints all requests in the queue from front to rear
    public void printQueue() {
        if (front == null) {
            System.out.println("Food preparation queue is empty.");
            return;
        }
        Node current = front;
        while (current != null) {
            System.out.println("  " + current.data);
            current = current.next;
        }
    }
}