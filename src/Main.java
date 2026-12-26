public class Main {
    public static void main(String[] args) {
        runTask1();
        System.out.println();
        runTask2();
    }

    public static void runTask1() {
        System.out.println("========== TASK 1: ORDER LIST (LINKED LIST) ==========");
        OrderList orderList = new OrderList();

        // Add 5 orders to the list
        orderList.addOrder(new Order(101, "Ahmet Yilmaz", 4, 3, 1700000100L));
        orderList.addOrder(new Order(102, "Ayse Demir", 7, 2, 1700000250L));
        orderList.addOrder(new Order(103, "Mehmet Kaya", 2, 5, 1700000400L));
        orderList.addOrder(new Order(104, "Zeynep Celik", 9, 1, 1700000550L));
        orderList.addOrder(new Order(105, "Can Aydin", 5, 4, 1700000700L));

        System.out.println("Initial 5 orders:");
        orderList.printList();

        // Remove one order by ID
        System.out.println("\nRemoving order with ID 103...");
        boolean isRemoved = orderList.removeOrder(103);
        System.out.println("Order 103 removed: " + isRemoved);

        // Search for one order by ID
        System.out.println("\nSearching for order with ID 104...");
        Order foundOrder = orderList.findOrder(104);
        if (foundOrder != null) {
            System.out.println("Found: " + foundOrder);
        } else {
            System.out.println("Order not found.");
        }

        // Print the final list
        System.out.println("\nFinal order list:");
        orderList.printList();
    }

    public static void runTask2() {
        System.out.println("========== TASK 2: FOOD PREPARATION QUEUE (FIFO) ==========");
        FoodQueue foodQueue = new FoodQueue();

        // Add 8 food preparation requests
        foodQueue.enqueue(new FoodRequest(201, 2, 1700001000L));
        foodQueue.enqueue(new FoodRequest(202, 4, 1700001100L));
        foodQueue.enqueue(new FoodRequest(203, 1, 1700001200L));
        foodQueue.enqueue(new FoodRequest(204, 3, 1700001300L));
        foodQueue.enqueue(new FoodRequest(205, 5, 1700001400L));
        foodQueue.enqueue(new FoodRequest(206, 2, 1700001500L));
        foodQueue.enqueue(new FoodRequest(207, 3, 1700001600L));
        foodQueue.enqueue(new FoodRequest(208, 1, 1700001700L));

        System.out.println("Initial queue size: " + foodQueue.size());

        // Process (dequeue) 3 requests
        System.out.println("\nProcessing 3 requests (FIFO):");
        for (int i = 0; i < 3; i++) {
            FoodRequest processed = foodQueue.dequeue();
            System.out.println("  Processed: " + processed);
        }

        // Print the remaining queue
        System.out.println("\nRemaining queue (size=" + foodQueue.size() + "):");
        foodQueue.printQueue();
    }
}