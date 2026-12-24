import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

class BankAccountTest {
    private BankAccount daniel;
    private BankAccount jerry;

    private static final Logger log = LoggerFactory.getLogger(BankAccountTest.class);

    @BeforeEach
    void setUp() {
        daniel = new BankAccount("Daniel", 10000);
        jerry = new BankAccount("Jerry", 4000);
    }

    @Test
    void depositIncreasesBalance() {
        assertTrue(daniel.deposit(500));
        log.info("good now");
        assertEquals(10500, daniel.balanceCents());
    }

    @Test
    void withdrawDecreasesBalance() {
        assertTrue(daniel.withdraw(4000));
        assertEquals(6000, daniel.balanceCents());
    }

    @Test
    void frozenCannotWithdraw() {
        jerry.freeze();

        assertTrue(jerry.isFrozen());
        assertFalse(jerry.withdraw(2000));
        assertEquals(4000, jerry.balanceCents());
    }

    @Test
    void NegativeDeposit() {
        assertFalse(daniel.deposit(-1000));
        assertEquals(10000, daniel.balanceCents());
    }

    @Test
    void withdrawMoreThanBalance() {
        assertFalse(jerry.withdraw(5000));
        assertEquals(4000, jerry.balanceCents());
    }

    @Test
    void transferMoney() {
        assertTrue(daniel.transferTo(jerry, 3000));
        assertEquals(7000, daniel.balanceCents());
        assertEquals(7000, jerry.balanceCents());
    }

    @Test
    void transferToFrozenAccount() {
        jerry.freeze();

        assertFalse(daniel.transferTo(jerry, 3000));
        assertEquals(10000, daniel.balanceCents());
        assertEquals(4000, jerry.balanceCents());
    }
}