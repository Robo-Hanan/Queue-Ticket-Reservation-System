public class Node {
    
}
/**
 * Node Class for Singly Linked List
 * Each node contains a Ticket object and reference to next node
 * 
 * @author Abdul Hanan (DSA & Core Logic Lead)
 */
public class Node {
    Ticket data;      // Ticket object stored in this node
    Node next;        // Reference to next node in the list

    // Constructor
    public Node(Ticket data) {
        this.data = data;
        this.next = null;
    }

    // Getter for data
    public Ticket getData() {
        return data;
    }

    // Getter for next
    public Node getNext() {
        return next;
    }

    // Setter for next
    public void setNext(Node next) {
        this.next = next;
    }
}