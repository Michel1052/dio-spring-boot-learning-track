package dio.budgeting.domain;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

class TransactionTest {

    private final Category category = Category.values()[0];

    @Test
    void shouldCreateTransactionWithValidData() {
        var transaction = new Transaction("Mercado", 15000, category);

        assertNotNull(transaction.getId());
        assertEquals("Mercado", transaction.getDescription());
        assertEquals(15000, transaction.getAmount());
        assertEquals(category, transaction.getCategory());
    }

    @Test
    void shouldRejectBlankDescription() {
        assertThrows(InvalidTransactionException.class,
                () -> new Transaction("   ", 1000, category));
    }

    @Test
    void shouldRejectNullDescription() {
        assertThrows(InvalidTransactionException.class,
                () -> new Transaction(null, 1000, category));
    }

    @Test
    void shouldRejectZeroAmount() {
        assertThrows(InvalidTransactionException.class,
                () -> new Transaction("Mercado", 0, category));
    }

    @Test
    void shouldRejectNegativeAmount() {
        assertThrows(InvalidTransactionException.class,
                () -> new Transaction("Mercado", -500, category));
    }

    @Test
    void shouldRejectNullCategory() {
        assertThrows(InvalidTransactionException.class,
                () -> new Transaction("Mercado", 1000, null));
    }
}