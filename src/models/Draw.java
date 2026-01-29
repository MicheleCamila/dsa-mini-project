package models;

import java.util.*;

/**
 * Represents a lottery draw with drawn numbers and timestamp. Uses TreeSet for
 * automatic sorting and efficient operations.
 */
public class Draw {

    private int drawId;
    private Set<Integer> drawnNumbers;
    private long drawTime;

    public Draw(int drawId, Set<Integer> drawnNumbers) {
        this.drawId = drawId;
        this.drawnNumbers = new TreeSet<>(drawnNumbers);
        this.drawTime = System.currentTimeMillis();
    }

    public int getDrawId() {
        return drawId;
    }

    public Set<Integer> getDrawnNumbers() {
        return Collections.unmodifiableSet(drawnNumbers);
    }

    public long getDrawTime() {
        return drawTime;
    }

    @Override
    public String toString() {
        return String.format("Draw #%d: %s (at %d)", drawId, drawnNumbers, drawTime);
    }
}
