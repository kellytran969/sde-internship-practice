public class BankAccount {
    private String owner;
    private int balanceCents;
    private boolean frozen;

    public BankAccount(String owner, int balanceCents) {
        this.owner = owner;
        this.balanceCents = balanceCents;

        if (balanceCents < 0) {
            this.balanceCents = 0;
        }

        frozen = false;
    }

    /**
     * Deposit money into this account.
     *
     * @param cents amount of money to deposit, in cents
     * @return true if deposit successfully; false if account is frozen or cents is
     *         negative
     */
    public boolean deposit(int cents) {
        if (frozen || cents <= 0) {
            return false;
        } else {
            balanceCents += cents;
            return true;
        }
    }

    /**
     * Withdraw money from this account.
     *
     * @param cents amount of money to withdraw, in cents
     * @return true if withdraw successfully; false if account is frozen or cents is
     *         negative, or cents
     *         is greater than balance
     */
    public boolean withdraw(int cents) {
        if (frozen || cents <= 0 || cents > balanceCents) {
            return false;
        } else {
            balanceCents -= cents;
            return true;
        }
    }

    /** Freezes this account */
    public void freeze() {
        frozen = true;
    }

    /** Unfreezes this account */
    public void unfreeze() {
        frozen = false;
    }

    /**
     * Return current balance.
     * 
     * @return current balance, in cents
     */
    public int balanceCents() {
        return balanceCents;
    }

    /**
     * Return account owner .
     * 
     * @return account's owner
     */
    public String owner() {
        return owner;
    }

    /**
     * Returns whether this account is frozen.
     * 
     * @return true if account is frozen, false if account is not frozen
     */
    public boolean isFrozen() {
        return frozen;
    }

    /**
     * Transfer cents from this account to other account.
     * 
     * @param other bank account that deposit transferred cents
     * @param cents amount of money to transfer, in cents
     * @return true if can withdrawn money from this account and deposit money to
     *         other account; false
     *         if other account is frozen or cannot withdrawn money from this
     *         account or cannot deposit money to other account
     */
    public boolean transferTo(BankAccount other, int cents) { // acountsA.transferTo(accountB, 500)
        if (other.isFrozen()) {
            return false;
        }

        return this.withdraw(cents) && other.deposit(cents);
    }

}
