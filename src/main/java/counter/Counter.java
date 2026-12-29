package counter;

public class Counter {
    private static int totalCreated = 0;

    private int count;

    /**
     * Create a counter starting at 0 and record it in the class-wide creation count.
     */
    public Counter() {
        this.count = 0;
        totalCreated += 1;
    }

    /**
     * Return this counter's current count.
     *
     * @return current count
     */
    public int getCount() {
        return count;
    }

    /**
     * Return total number of Counter instances created so far.
     *
     * @return total counters created
     */
    public static int getTotalCreated() {
        return totalCreated;
    }

    /**
     * Increment only this counter by 1.
     */
    public void increment() {
        count += 1;
    }

    /**
     * Increment only this counter by the given amount.
     *
     * @param amount non-negative value to add; negative values leave count unchanged
     * @return true if incremented, false if amount is negative
     */
    public boolean incrementBy(int amount) {
        if (amount < 0) {
            return false;
        } else {
            count += amount;
            return true;
        }
    }

    /**
     * Return a summary of this counter's state.
     *
     * @return count and total created summary
     */
    public String status() {
        return "Count: " + count + ", Total Created: " + totalCreated;
    }
}
