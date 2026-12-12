package dio.budgeting.application;

import dio.budgeting.application.input.PersistTransactionInput;
import dio.budgeting.domain.Category;
import dio.budgeting.domain.InvalidTransactionException;
import dio.budgeting.domain.Transaction;
import dio.budgeting.domain.TransactionRepository;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class PersistTransactionUseCaseTest {

    private final Category category = Category.values()[0];
    private final TransactionRepository repository = mock(TransactionRepository.class);
    private final PersistTransactionUseCase useCase = new PersistTransactionUseCase(repository);

    @Test
    void shouldSaveValidTransaction() {
        when(repository.save(any(Transaction.class))).thenAnswer(call -> call.getArgument(0));

        useCase.execute(new PersistTransactionInput("Mercado", 15000, category));

        verify(repository).save(any(Transaction.class));
    }

    @Test
    void shouldNotSaveInvalidTransaction() {
        assertThrows(InvalidTransactionException.class,
                () -> useCase.execute(new PersistTransactionInput("Mercado", -1, category)));

        verify(repository, never()).save(any(Transaction.class));
    }
}