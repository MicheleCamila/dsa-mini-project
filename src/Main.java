
import services.LotteryService;
import algorithms.WinnerCalculator;
import models.*;
import java.util.*;

/**
 * Main demonstration of the lottery system. Shows ticket generation, draw
 * simulation, and winner calculation.
 */
public class Main {

    public static void main(String[] args) {
        System.out.println("===== LOTTERY TICKET SYSTEM DEMO =====\n");

        // Initialize services
        LotteryService lotteryService = new LotteryService();
        WinnerCalculator winnerCalculator = new WinnerCalculator();

        // === STEP 1: Generate lottery tickets ===
        System.out.println("Step 1: Generating 10 lottery tickets...\n");
        for (int i = 1; i <= 10; i++) {
            Ticket ticket = lotteryService.generateTicket(i);
            System.out.println(ticket);
        }

        // === STEP 2: Simulate lottery draws ===
        System.out.println("\n\nStep 2: Simulating 2 lottery draws...\n");
        Draw draw1 = lotteryService.simulateDraw(1);
        System.out.println(draw1);

        Draw draw2 = lotteryService.simulateDraw(2);
        System.out.println(draw2);

        // === STEP 3: Calculate winners for each draw ===
        System.out.println("\n\nStep 3: Calculating winners...");

        List<Ticket> allTickets = lotteryService.getAllTickets();
        List<Winner> winners1 = winnerCalculator.calculateWinners(allTickets, draw1);
        List<Winner> winners2 = winnerCalculator.calculateWinners(allTickets, draw2);

        // Print results
        winnerCalculator.printWinnersSummary(winners1, draw1);
        winnerCalculator.printWinnersSummary(winners2, draw2);

        // === STEP 4: Display statistics ===
        System.out.println("\n===== STATISTICS =====");
        System.out.println("Total Tickets: " + lotteryService.getTicketCount());
        System.out.println("Total Draws: " + lotteryService.getDrawCount());
        System.out.println("Draw 1 Winners: " + winners1.size());
        System.out.println("Draw 2 Winners: " + winners2.size());

        // === STEP 5: Prize structure ===
        System.out.println("\n===== PRIZE STRUCTURE =====");
        Map<Integer, Double> prizeStructure = winnerCalculator.getPrizeStructure();
        for (int matches = 6; matches >= 0; matches--) {
            System.out.printf("%d matches: $%.2f%n", matches, prizeStructure.get(matches));
        }

        // === STEP 6: Query specific ticket ===
        System.out.println("\n===== QUERY SPECIFIC TICKET =====");
        Ticket ticket5 = lotteryService.getTicketById(5);
        if (ticket5 != null) {
            System.out.println("Retrieved: " + ticket5);

            // Check matches against draw 1
            Set<Integer> intersection = new HashSet<>(ticket5.getNumbers());
            intersection.retainAll(draw1.getDrawnNumbers());
            System.out.println("Matches with Draw 1: " + intersection);
        }

        System.out.println("\n===== END OF DEMO =====\n");
    }
}
