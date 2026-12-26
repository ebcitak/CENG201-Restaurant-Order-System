public class Main {
    public static void main(String[] args) {
        runTask1();
        System.out.println();
        runTask2();
        System.out.println();
        runTask3();
        System.out.println();
        runTask4();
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

    public static void runTask3() {
        System.out.println("========== TASK 3: COMPLETED ORDER STACK (LIFO) ==========");
        CompletedOrderStack stack = new CompletedOrderStack();

        // Add 5 completed order records
        stack.push(new CompletedOrderRecord(301, "Elif Sahin", 1700002000L));
        stack.push(new CompletedOrderRecord(302, "Burak Ozturk", 1700002150L));
        stack.push(new CompletedOrderRecord(303, "Selin Arslan", 1700002300L));
        stack.push(new CompletedOrderRecord(304, "Emre Koc", 1700002450L));
        stack.push(new CompletedOrderRecord(305, "Deniz Aksoy", 1700002600L));

        System.out.println("Most recent record (peek): " + stack.peek());

        // Process (pop) 2 records
        System.out.println("\nPopping 2 most recent records (LIFO):");
        for (int i = 0; i < 2; i++) {
            CompletedOrderRecord popped = stack.pop();
            System.out.println("  Popped: " + popped);
        }

        // Print the remaining stack
        System.out.println("\nRemaining stack:");
        stack.printStack();
    }

    public static void runTask4() {
        System.out.println("========== TASK 4: INTEGRATED RESTAURANT SYSTEM ==========");
        RestaurantSystem system = new RestaurantSystem();

        // 1. Add 10 orders (intentionally mixed orderTime values to demonstrate sorting)
        system.addOrder(new Order(401, "Kerem Yildiz", 1, 3, 1700005500L));
        system.addOrder(new Order(402, "Merve Kurt", 2, 2, 1700005100L));
        system.addOrder(new Order(403, "Ozan Polat", 3, 4, 1700005900L));
        system.addOrder(new Order(404, "Ece Ozkan", 4, 1, 1700005300L));
        system.addOrder(new Order(405, "Hakan Bulut", 5, 5, 1700005000L));
        system.addOrder(new Order(406, "Buse Cetin", 6, 2, 1700005700L));
        system.addOrder(new Order(407, "Tarik Dogan", 7, 3, 1700005200L));
        system.addOrder(new Order(408, "Irem Sari", 8, 2, 1700005800L));
        system.addOrder(new Order(409, "Yusuf Tekin", 9, 4, 1700005400L));
        system.addOrder(new Order(410, "Nazli Erdem", 10, 1, 1700005600L));

        // 2. Add 5 food preparation requests
        system.addFoodRequest(new FoodRequest(401, 3, 1700005510L));
        system.addFoodRequest(new FoodRequest(402, 2, 1700005110L));
        system.addFoodRequest(new FoodRequest(403, 4, 1700005910L));
        system.addFoodRequest(new FoodRequest(404, 1, 1700005310L));
        system.addFoodRequest(new FoodRequest(405, 5, 1700005010L));

        // 3. Add 2 initial completed order records
        system.addCompletedOrder(new CompletedOrderRecord(398, "Ali Veli", 1700004800L));
        system.addCompletedOrder(new CompletedOrderRecord(399, "Fatma Kaya", 1700004900L));

        // 4. Process 4 food requests
        System.out.println("Processing 4 food requests:");
        for (int i = 0; i < 4; i++) {
            system.processFoodRequest();
        }

        // 5. Print the final system state before sorting
        System.out.println("\nFinal System State (Before Sorting):");
        system.printSystemState();

        // 6. Sort remaining active orders by waiting time (ascending orderTime) and print
        System.out.println("\nSorting remaining active orders by waiting time (Merge Sort)...");
        system.sortOrdersByWaitingTime();
        System.out.println("Active Orders Sorted by Waiting Time (Longest waiting first):");
        system.printActiveOrders();
    }
}