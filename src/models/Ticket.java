package models;

import java.util.*;

/**
 * Represents a lottery ticket with a unique ID and set of lottery numbers. Uses
 * HashSet for O(1) lookup performance.
 */
public class Ticket {

    private int ticketId;
    private Set<Integer> numbers;
    private long purchaseTime;

    public Ticket(int ticketId, Set<Integer> numbers) {
        this.ticketId = ticketId;
        this.numbers = new HashSet<>(numbers);
        this.purchaseTime = System.currentTimeMillis();
    }

    public int getTicketId() {
        return ticketId;
    }

    public Set<Integer> getNumbers() {
        return Collections.unmodifiableSet(numbers);
    }

    public long getPurchaseTime() {
        return purchaseTime;
    }

    @Override
    public String toString() {
        List<Integer> sortedNumbers = new ArrayList<>(numbers);
        Collections.sort(sortedNumbers);
        return String.format("Ticket #%d: %s", ticketId, sortedNumbers);
    }
}
