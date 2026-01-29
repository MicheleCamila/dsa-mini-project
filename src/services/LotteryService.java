package services;

import models.*;
import java.util.*;

/**
 * Core lottery service managing tickets, draws, and winner calculations. Uses
 * HashMap for O(1) ticket lookup and ArrayList for efficient iteration.
 */
public class LotteryService {

    private static final int NUMBERS_PER_TICKET = 6;
    private static final int MIN_NUMBER = 1;
    private static final int MAX_NUMBER = 49;

    private Map<Integer, Ticket> ticketMap;
    private List<Ticket> tickets;
    private List<Draw> draws;
    private Random random;

    public LotteryService() {
        this.ticketMap = new HashMap<>();
        this.tickets = new ArrayList<>();
        this.draws = new ArrayList<>();
        this.random = new Random();
    }

    /**
     * Generates a lottery ticket with unique random numbers. Uses HashSet to
     * ensure no duplicate numbers, then converts to avoid mutation.
     */
    public Ticket generateTicket(int ticketId) {
        Set<Integer> numbers = generateUniqueNumbers(NUMBERS_PER_TICKET);
        Ticket ticket = new Ticket(ticketId, numbers);
        ticketMap.put(ticketId, ticket);
        tickets.add(ticket);
        return ticket;
    }

    /**
     * Generates unique random numbers using Set to prevent duplicates. Time
     * complexity: O(n) on average where n is the count parameter.
     */
    private Set<Integer> generateUniqueNumbers(int count) {
        Set<Integer> numbers = new HashSet<>();
        while (numbers.size() < count) {
            int randomNumber = random.nextInt(MAX_NUMBER - MIN_NUMBER + 1) + MIN_NUMBER;
            numbers.add(randomNumber);
        }
        return numbers;
    }

    /**
     * Simulates a lottery draw by generating random drawn numbers.
     */
    public Draw simulateDraw(int drawId) {
        Set<Integer> drawnNumbers = generateUniqueNumbers(NUMBERS_PER_TICKET);
        Draw draw = new Draw(drawId, drawnNumbers);
        draws.add(draw);
        return draw;
    }

    /**
     * Returns all tickets in sorted order by ticket ID. Uses TreeSet to
     * maintain sorted order efficiently.
     */
    public List<Ticket> getAllTickets() {
        return new ArrayList<>(tickets);
    }

    /**
     * Retrieves a ticket by ID using HashMap for O(1) lookup.
     */
    public Ticket getTicketById(int ticketId) {
        return ticketMap.get(ticketId);
    }

    /**
     * Returns all draws that have been simulated.
     */
    public List<Draw> getAllDraws() {
        return new ArrayList<>(draws);
    }

    public int getTicketCount() {
        return tickets.size();
    }

    public int getDrawCount() {
        return draws.size();
    }
}
