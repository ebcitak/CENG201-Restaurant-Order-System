// Integrated Restaurant Order Management System combining Linked List, Queue, Stack, and Merge Sort
public class RestaurantSystem {
    private OrderList activeOrders;
    private FoodQueue preparationQueue;
    private CompletedOrderStack completedOrders;

    public RestaurantSystem() {
        this.activeOrders = new OrderList();
        this.preparationQueue = new FoodQueue();
        this.completedOrders = new CompletedOrderStack();
    }

    // Adds a new active order to the linked list
    public void addOrder(Order order) {
        activeOrders.addOrder(order);
    }

    // Adds a food preparation request to the FIFO queue
    public void addFoodRequest(FoodRequest request) {
        preparationQueue.enqueue(request);
    }

    // Manually adds a completed order record to the LIFO stack
    public void addCompletedOrder(CompletedOrderRecord record) {
        completedOrders.push(record);
    }

    // Processes the next food request in FIFO order, updates active orders, and logs to stack
    public void processFoodRequest() {
        FoodRequest request = preparationQueue.dequeue();
        if (request == null) {
            System.out.println("  No food requests left to process.");
            return;
        }

        Order order = activeOrders.findOrder(request.getOrderId());
        String customerName = (order != null) ? order.getCustomerName() : "Unknown Customer";

        if (order != null) {
            activeOrders.removeOrder(request.getOrderId());
        }

        long completionTime = request.getRequestTime() + 600L; // Simulated preparation duration
        CompletedOrderRecord record = new CompletedOrderRecord(request.getOrderId(), customerName, completionTime);
        completedOrders.push(record);

        System.out.println("  Processed Request for OrderID=" + request.getOrderId() +
                " (" + customerName + ") -> Moved to Completed Stack.");
    }

    // Sorts the active orders linked list by waiting time (ascending orderTime) using Merge Sort - O(n log n)
    public void sortOrdersByWaitingTime() {
        OrderList.Node sortedHead = mergeSort(activeOrders.getHead());
        activeOrders.setHead(sortedHead);
    }

    // Recursive Merge Sort on singly linked list
    private OrderList.Node mergeSort(OrderList.Node head) {
        if (head == null || head.next == null) {
            return head;
        }

        // Split the list into two halves using slow/fast pointers
        OrderList.Node middle = getMiddle(head);
        OrderList.Node nextOfMiddle = middle.next;
        middle.next = null;

        OrderList.Node left = mergeSort(head);
        OrderList.Node right = mergeSort(nextOfMiddle);

        return sortedMerge(left, right);
    }

    // Finds the middle node of the linked list
    private OrderList.Node getMiddle(OrderList.Node head) {
        if (head == null) {
            return null;
        }
        OrderList.Node slow = head;
        OrderList.Node fast = head.next;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }

    // Merges two sorted linked lists by orderTime (earliest orderTime = longest waiting time)
    private OrderList.Node sortedMerge(OrderList.Node left, OrderList.Node right) {
        if (left == null) return right;
        if (right == null) return left;

        OrderList.Node result;
        if (left.data.getOrderTime() <= right.data.getOrderTime()) {
            result = left;
            result.next = sortedMerge(left.next, right);
        } else {
            result = right;
            result.next = sortedMerge(left, right.next);
        }
        return result;
    }

    // Print methods for each component
    public void printActiveOrders() {
        System.out.println("--- Active Orders (Linked List) ---");
        activeOrders.printList();
    }

    public void printFoodQueue() {
        System.out.println("--- Pending Food Requests (Queue - FIFO) ---");
        preparationQueue.printQueue();
    }

    public void printCompletedOrders() {
        System.out.println("--- Completed Order Records (Stack - LIFO) ---");
        completedOrders.printStack();
    }

    public void printSystemState() {
        printActiveOrders();
        System.out.println();
        printFoodQueue();
        System.out.println();
        printCompletedOrders();
    }

    // Getters for GUI / Creativity extension later
    public OrderList getActiveOrders() { return activeOrders; }
    public FoodQueue getPreparationQueue() { return preparationQueue; }
    public CompletedOrderStack getCompletedOrders() { return completedOrders; }
}