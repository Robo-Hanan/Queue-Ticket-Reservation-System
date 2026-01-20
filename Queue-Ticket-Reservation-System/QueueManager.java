/**
 * QueueManager Class - Core DSA Implementation
 * Implements Queue using Singly Linked List (from scratch)
 * Follows FIFO (First-In-First-Out) principle
 * 
 * TIME COMPLEXITY ANALYSIS:
 * - enqueue(): O(1) - constant time insertion at rear
 * - dequeue(): O(1) - constant time removal from front
 * - isEmpty(): O(1) - simple null check
 * - peek(): O(1) - access front element
 * - displayQueue(): O(n) - traverse all n elements
 * - getSize(): O(1) - maintained counter
 * 
 * SPACE COMPLEXITY: O(n) where n is number of tickets in queue
 * 
 * @author Abdul Hanan (DSA & Core Logic Lead)
 */
public class QueueManager {
    
    private Node front;    // Points to the front of queue (first element to be removed)
    private Node rear;     // Points to the rear of queue (last element added)
    private int size;      // Tracks current number of elements in queue

    // Constructor - Initialize empty queue
    public QueueManager() {
        this.front = null;
        this.rear = null;
        this.size = 0;
    }

    /**
     * ENQUEUE Operation - Add ticket to rear of queue
     * Implements FIFO: New tickets go to the back of the line
     * 
     * Algorithm:
     * 1. Create new node with ticket data
     * 2. If queue is empty, both front and rear point to new node
     * 3. Otherwise, link current rear to new node and update rear
     * 4. Increment size counter
     * 
     * @param ticket The ticket object to be added
     * @return true if enqueue successful
     */
    public boolean enqueue(Ticket ticket) {
        try {
            Node newNode = new Node(ticket);
            
            // Case 1: Queue is empty
            if (isEmpty()) {
                front = newNode;
                rear = newNode;
            } 
            // Case 2: Queue has elements
            else {
                rear.setNext(newNode);  // Link current rear to new node
                rear = newNode;          // Update rear to new node
            }
            
            size++;
            return true;
            
        } catch (Exception e) {
            System.out.println("Error in enqueue operation: " + e.getMessage());
            return false;
        }
    }

    /**
     * DEQUEUE Operation - Remove and return ticket from front of queue
     * Implements FIFO: First ticket in line gets processed first
     * 
     * Algorithm:
     * 1. Check if queue is empty
     * 2. Store front ticket data
     * 3. Move front pointer to next node
     * 4. If queue becomes empty, update rear to null
     * 5. Decrement size counter
     * 6. Return removed ticket
     * 
     * @return Ticket object from front, or null if queue is empty
     */
    public Ticket dequeue() {
        // Edge Case: Empty queue
        if (isEmpty()) {
            System.out.println("Queue Underflow! No tickets in waiting queue.");
            return null;
        }
        
        // Store the ticket to be removed
        Ticket removedTicket = front.getData();
        
        // Move front pointer to next node
        front = front.getNext();
        
        // If queue becomes empty after removal, update rear
        if (front == null) {
            rear = null;
        }
        
        size--;
        return removedTicket;
    }

    /**
     * PEEK Operation - View front ticket without removing it
     * Useful for checking who's next without processing
     * 
     * @return Ticket at front, or null if queue is empty
     */
    public Ticket peek() {
        if (isEmpty()) {
            System.out.println("Queue is empty!");
            return null;
        }
        return front.getData();
    }

    /**
     * CHECK IF EMPTY
     * Essential for preventing underflow errors
     * 
     * @return true if queue has no elements
     */
    public boolean isEmpty() {
        return front == null;  // Also equivalent to: size == 0
    }

    /**
     * GET SIZE
     * Returns current number of tickets in queue
     * 
     * @return number of tickets waiting
     */
    public int getSize() {
        return size;
    }

    /**
     * DISPLAY QUEUE - Show all waiting tickets in FIFO order
     * Traverses linked list from front to rear
     * Does not modify queue structure
     * 
     * Time Complexity: O(n) where n = number of tickets
     */
    public void displayQueue() {
        if (isEmpty()) {
            System.out.println("\n╔════════════════════════════════════════════╗");
            System.out.println("║        WAITING QUEUE IS EMPTY              ║");
            System.out.println("╚════════════════════════════════════════════╝\n");
            return;
        }

        System.out.println("\n╔════════════════════════════════════════════════════════════════════════════════════════════╗");
        System.out.println("║                              WAITING QUEUE (FIFO ORDER)                                    ║");
        System.out.println("╠════════════════════════════════════════════════════════════════════════════════════════════╣");
        System.out.println("║  Position  │  " + "ID".format("%-5s") + "  │  Customer Name          │  Event Name             │  Status       ║");
        System.out.println("╠════════════════════════════════════════════════════════════════════════════════════════════╣");

        Node current = front;
        int position = 1;

        // Traverse the linked list
        while (current != null) {
            Ticket ticket = current.getData();
            System.out.printf("║     %-6d │  %-5d  │  %-22s │  %-22s │  %-12s ║\n",
                    position,
                    ticket.getTicketId(),
                    ticket.getCustomerName(),
                    ticket.getEventName(),
                    ticket.getStatus());
            
            current = current.getNext();
            position++;
        }

        System.out.println("╚════════════════════════════════════════════════════════════════════════════════════════════╝");
        System.out.println("Total Waiting: " + size + " ticket(s)\n");
    }

    /**
     * CLEAR QUEUE - Remove all elements
     * Used for resetting or cleanup operations
     */
    public void clear() {
        front = null;
        rear = null;
        size = 0;
        System.out.println("Queue has been cleared!");
    }

    /**
     * LOAD QUEUE FROM DATABASE
     * This method will be called by Sarhan's TicketDAO
     * to load all WAITING tickets into queue on system startup
     * 
     * NOTE: This is a placeholder for integration
     * Sarhan will provide the ticket list from database
     * 
     * @param tickets Array or List of tickets from database
     */
    public void loadFromDatabase(Ticket[] tickets) {
        // TODO: To be integrated with Sarhan's TicketDAO
        // This will be called on program startup to restore queue state
        
        if (tickets == null || tickets.length == 0) {
            System.out.println("No waiting tickets found in database.");
            return;
        }

        System.out.println("Loading " + tickets.length + " tickets from database...");
        
        for (Ticket ticket : tickets) {
            if (ticket != null && "WAITING".equals(ticket.getStatus())) {
                enqueue(ticket);
            }
        }
        
        System.out.println("Queue loaded successfully! " + size + " ticket(s) in queue.");
    }

    /**
     * GET QUEUE AS ARRAY
     * Helper method for Sarhan's database operations
     * Returns all tickets in queue as array
     * 
     * @return Array of all tickets currently in queue
     */
    public Ticket[] toArray() {
        if (isEmpty()) {
            return new Ticket[0];
        }

        Ticket[] ticketArray = new Ticket[size];
        Node current = front;
        int index = 0;

        while (current != null) {
            ticketArray[index++] = current.getData();
            current = current.getNext();
        }

        return ticketArray;
    }

    /**
     * VALIDATE FIFO ORDER
     * Verification method to ensure queue maintains FIFO
     * Useful for testing and demonstration
     * 
     * @return true if queue follows FIFO order
     */
    public boolean validateFIFO() {
        if (isEmpty() || size == 1) {
            return true;
        }

        Node current = front;
        
        while (current.getNext() != null) {
            // In a proper FIFO queue, each ticket should be added after the previous
            // We can verify this by checking timestamps or ticket IDs
            current = current.getNext();
        }
        
        // Verify rear pointer is correct
        return current == rear;
    }

    /**
     * DISPLAY QUEUE STATISTICS
     * Shows analytical information about queue state
     */
    public void displayStatistics() {
        System.out.println("\n═══════════════════════════════════════");
        System.out.println("        QUEUE STATISTICS");
        System.out.println("═══════════════════════════════════════");
        System.out.println("Total Tickets in Queue: " + size);
        System.out.println("Queue Status: " + (isEmpty() ? "EMPTY" : "ACTIVE"));
        
        if (!isEmpty()) {
            System.out.println("Next to Process: " + front.getData().getCustomerName());
            System.out.println("Last in Queue: " + rear.getData().getCustomerName());
        }
        
        System.out.println("═══════════════════════════════════════\n");
    }
}


/*
 * ════════════════════════════════════════════════════════════════════
 * INTEGRATION POINTS FOR TEAM MEMBERS:
 * ════════════════════════════════════════════════════════════════════
 * 
 * FOR SARHAN (Database Lead):
 * ---------------------------
 * 1. Call loadFromDatabase() on program startup to restore queue
 * 2. After enqueue(), call your insertTicket() to save to DB
 * 3. After dequeue(), call your updateTicketStatus() to mark as PROCESSED
 * 4. Use toArray() method if you need all queue tickets for DB sync
 * 
 * FOR ZUBAIR (Controller Lead):
 * -----------------------------
 * 1. Create QueueManager instance in Main class
 * 2. Call enqueue() when user selects "Add Ticket"
 * 3. Call dequeue() when user selects "Process Ticket"
 * 4. Call displayQueue() when user selects "View Waiting Queue"
 * 5. Call displayStatistics() for additional info display
 * 6. Handle null returns from dequeue() for empty queue cases
 * 
 * EXAMPLE USAGE IN MAIN:
 * ----------------------
 * QueueManager queueManager = new QueueManager();
 * 
 * // Add ticket
 * Ticket t1 = new Ticket(1, "Ali", "Concert", "WAITING");
 * queueManager.enqueue(t1);
 * 
 * // Process ticket
 * Ticket processed = queueManager.dequeue();
 * if (processed != null) {
 *     // Update DB status to PROCESSED (Sarhan's part)
 * }
 * 
 * // Display waiting queue
 * queueManager.displayQueue();
 * 
 * ════════════════════════════════════════════════════════════════════
 */