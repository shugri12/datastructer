package assesmentQueue;


import java.util.Scanner;



    public class circulareQueu {



            int[] queue;
            int front = -1;
            int rear = -1;
            static int capacity;

            // Constructor
            circulareQueu(int size) {
                capacity = size;
                queue = new int[capacity];
            }

            // Check if queue is empty
            boolean isEmpty() {
                return front == -1;
            }

            // Check if queue is full
            boolean isFull() {
                return (rear + 1) % capacity == front;
            }

            // Check duplicate values
            boolean isDuplicate(int value) {

                if (isEmpty()) {
                    return false;
                }

                int i = front;

                while (true) {

                    if (queue[i] == value) {
                        return true;
                    }

                    if (i == rear) {
                        break;
                    }

                    i = (i + 1) % capacity;
                }

                return false;
            }

            // Insert (Enqueue)
            void enqueue(int value) {

                if (isFull()) {
                    System.out.println("Error: Queue is full!");
                    return;
                }

                if (isDuplicate(value)) {
                    System.out.println("Error: Duplicate value!");
                    return;
                }

                if (isEmpty()) {
                    front = 0;
                    rear = 0;
                } else {
                    rear = (rear + 1) % capacity;
                }

                queue[rear] = value;

                System.out.println(value + " inserted successfully.");
            }

            // Remove (Dequeue)
            void dequeue() {

                if (isEmpty()) {
                    System.out.println("Error: Queue is empty!");
                    return;
                }

                int removed = queue[front];

                if (front == rear) {
                    front = -1;
                    rear = -1;
                } else {
                    front = (front + 1) % capacity;
                }

                System.out.println("Removed: " + removed);
            }

            // Display all elements
            void display() {

                if (isEmpty()) {
                    System.out.println("Queue is empty!");
                    return;
                }

                System.out.print("Queue elements: ");

                int i = front;

                while (true) {

                    System.out.print(queue[i] + " ");

                    if (i == rear) {
                        break;
                    }

                    i = (i + 1) % capacity;
                }

                System.out.println();
            }

            // Search for an element
            void search(int value) {

                if (isEmpty()) {
                    System.out.println("Queue is empty!");
                    return;
                }

                int i = front;

                while (true) {

                    if (queue[i] == value) {
                        System.out.println(value + " found in queue.");
                        return;
                    }

                    if (i == rear) {
                        break;
                    }

                    i = (i + 1) % capacity;
                }

                System.out.println(value + " not found.");
            }

            // Main method
            public static void main(String[] args) {

                Scanner input = new Scanner(System.in);

                System.out.print("Enter queue capacity: ");
                int size = input.nextInt();

                if (size <= 0) {
                    System.out.println("Capacity must be greater than zero.");
                    input.close();
                    return;
                }

                circulareQueu cq = new circulareQueu(size);

                // Initial elements
                System.out.print("How many elements do you want to enter? ");
                int n = input.nextInt();

                while (n < 0 || n > capacity) {

                    System.out.print("Enter a number between 1 and "
                            + capacity + ": ");

                    n = input.nextInt();
                }

                for (int i = 0; i < n; i++) {

                    System.out.print("Enter elment " + (i + 1) + ": ");
                    int value = input.nextInt();

                    if (cq.isDuplicate(value)) {

                        System.out.println(
                                "Duplicate value! Enter another value."
                        );

                        i--;

                    } else {

                        cq.enqueue(value);
                    }
                }

                int choice;

                do {

                    System.out.println("\n===== CIRCULAR QUEUE MENU =====");
                    System.out.println("1. Insert (Enqueue)");
                    System.out.println("2. Delete (Dequeue)");
                    System.out.println("3. Display");
                    System.out.println("4. Search");
                    System.out.println("5. Check Empty");
                    System.out.println("6. Check Full");
                    System.out.println("0. Exit");

                    System.out.print("Enter your choice: ");
                    choice = input.nextInt();

                    switch (choice) {

                        case 1:

                            System.out.print("Enter value: ");
                            int value = input.nextInt();

                            cq.enqueue(value);
                            break;

                        case 2:

                            cq.dequeue();
                            break;

                        case 3:

                            cq.display();
                            break;

                        case 4:

                            System.out.print("Enter value to search: ");
                            int searchValue = input.nextInt();

                            cq.search(searchValue);
                            break;

                        case 5:

                            System.out.println(
                                    cq.isEmpty()
                                            ? "Queue is empty."
                                            : "Queue is not empty."
                            );

                            break;

                        case 6:

                            System.out.println(
                                    cq.isFull()
                                            ? "Queue is full."
                                            : "Queue is not full."
                            );

                            break;

                        case 0:

                            System.out.println("Program ended.");
                            break;

                        default:

                            System.out.println("Invalid choice!");
                    }

                } while (choice != 0);

               
            }
        }





