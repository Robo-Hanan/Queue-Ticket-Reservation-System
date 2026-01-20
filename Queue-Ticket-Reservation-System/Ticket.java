/**
 * Ticket Model Class
 * Represents a ticket booking request in the system
 * 
 * @author Abdul Hanan (DSA & Core Logic Lead)
 */
public class Ticket {
    private int ticketId;
    private String customerName;
    private String eventName;
    private String status;
    private String createdAt;

    // Constructor
    public Ticket(int ticketId, String customerName, String eventName, String status) {
        this.ticketId = ticketId;
        this.customerName = customerName;
        this.eventName = eventName;
        this.status = status;
        this.createdAt = getCurrentTimestamp();
    }

    // Overloaded constructor for database retrieval
    public Ticket(int ticketId, String customerName, String eventName, String status, String createdAt) {
        this.ticketId = ticketId;
        this.customerName = customerName;
        this.eventName = eventName;
        this.status = status;
        this.createdAt = createdAt;
    }

    // Getters
    public int getTicketId() {
        return ticketId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getEventName() {
        return eventName;
    }

    public String getStatus() {
        return status;
    }

    public String getCreatedAt() {
        return createdAt;
    }

    // Setters
    public void setTicketId(int ticketId) {
        this.ticketId = ticketId;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    // Utility method to get current timestamp
    private String getCurrentTimestamp() {
        java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        return sdf.format(new java.util.Date());
    }

    // Display ticket information
    @Override
    public String toString() {
        return String.format("ID: %-5d | Customer: %-20s | Event: %-20s | Status: %-10s | Time: %s",
                ticketId, customerName, eventName, status, createdAt);
    }
}