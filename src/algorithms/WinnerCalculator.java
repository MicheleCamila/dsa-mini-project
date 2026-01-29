package algorithms;

import models.*;
import java.util.*;

/**
 * Calculates lottery winners by matching ticket numbers with drawn numbers.
 * Uses set intersection algorithm for O(n) matching complexity.
 */
public class WinnerCalculator {

    // Prize structure: matches -> prize amount
    private static final Map<Integer, Double> PRIZE_STRUCTURE = new HashMap<>();

    static {
        PRIZE_STRUCTURE.put(6, 1000000.00); // Jackpot - all 6 numbers match
        PRIZE_STRUCTURE.put(5, 10000.00);   // 5 numbers match
        PRIZE_STRUCTURE.put(4, 500.00);     // 4 numbers match
        PRIZE_STRUCTURE.put(3, 50.00);      // 3 numbers match
        PRIZE_STRUCTURE.put(2, 10.00);      // 2 numbers match
        PRIZE_STRUCTURE.put(1, 2.00);       // 1 number matches
        PRIZE_STRUCTURE.put(0, 0.00);       // No matches
    }

    /**
     * Calculates winners from all tickets given a draw. Uses sorting for
     * efficient output.
     */
    public List<Winner> calculateWinners(List<Ticket> tickets, Draw draw) {
        List<Winner> winners = new ArrayList<>();

        for (Ticket ticket : tickets) {
            int matchedCount = countMatches(ticket, draw);
            if (matchedCount > 0) {
                double prizeAmount = PRIZE_STRUCTURE.getOrDefault(matchedCount, 0.0);
                winners.add(new Winner(ticket, matchedCount, prizeAmount));
            }
        }

        // Sort winners by prize amount (highest first)
        Collections.sort(winners);
        return winners;
    }

    /**
     * Counts matching numbers between a ticket and draw. Uses set intersection
     * algorithm for O(min(ticket.size(), draw.size())) complexity.
     */
    private int countMatches(Ticket ticket, Draw draw) {
        Set<Integer> ticketNumbers = new HashSet<>(ticket.getNumbers());
        Set<Integer> drawnNumbers = draw.getDrawnNumbers();

        // Retain only numbers that exist in both sets (intersection)
        ticketNumbers.retainAll(drawnNumbers);
        return ticketNumbers.size();
    }

    /**
     * Generates a summary report of all winners.
     */
    public void printWinnersSummary(List<Winner> winners, Draw draw) {
        if (winners.isEmpty()) {
            System.out.println("No winners this draw!");
            return;
        }

        System.out.println("\n========== WINNERS REPORT ==========");
        System.out.println("Draw: " + draw);
        System.out.println("Drawn Numbers: " + new TreeSet<>(draw.getDrawnNumbers()));
        System.out.println("Total Winners: " + winners.size());
        System.out.println("-----------------------------------");

        double totalPayout = 0;
        for (Winner winner : winners) {
            System.out.println(winner);
            totalPayout += winner.getPrizeAmount();
        }

        System.out.println("-----------------------------------");
        System.out.printf("Total Payout: $%.2f%n", totalPayout);
        System.out.println("====================================\n");
    }

    /**
     * Returns the prize amount for a given number of matches.
     */
    public double getPrizeForMatches(int matchCount) {
        return PRIZE_STRUCTURE.getOrDefault(matchCount, 0.0);
    }

    /**
     * Returns the prize structure as an unmodifiable map.
     */
    public Map<Integer, Double> getPrizeStructure() {
        return Collections.unmodifiableMap(PRIZE_STRUCTURE);
    }
}
