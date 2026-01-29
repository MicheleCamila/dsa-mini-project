package models;

/**
 * Represents a winning ticket with number of matches and prize amount.
 */
public class Winner implements Comparable<Winner> {

    private Ticket ticket;
    private int matchedCount;
    private double prizeAmount;

    public Winner(Ticket ticket, int matchedCount, double prizeAmount) {
        this.ticket = ticket;
        this.matchedCount = matchedCount;
        this.prizeAmount = prizeAmount;
    }

    public Ticket getTicket() {
        return ticket;
    }

    public int getMatchedCount() {
        return matchedCount;
    }

    public double getPrizeAmount() {
        return prizeAmount;
    }

    @Override
    public int compareTo(Winner other) {
        // Sort by prize amount (descending), then by matched count
        if (this.prizeAmount != other.prizeAmount) {
            return Double.compare(other.prizeAmount, this.prizeAmount);
        }
        return Integer.compare(other.matchedCount, this.matchedCount);
    }

    @Override
    public String toString() {
        return String.format("Winner - Ticket #%d: %d matches, Prize: $%.2f",
                ticket.getTicketId(), matchedCount, prizeAmount);
    }
}
