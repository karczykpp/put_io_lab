package put.io.testing.mocks;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.Collections;

import org.junit.jupiter.api.Test;
import org.mockito.InOrder;

import put.io.students.fancylibrary.database.FancyDatabase;
import put.io.students.fancylibrary.database.IFancyDatabase;

public class ExpenseRepositoryTest {

    @Test
    void loadExpenses() {
        MyDatabase fakeDatabase = new MyDatabase();
        ExpenseRepository expenseRepository = new ExpenseRepository(fakeDatabase);
        expenseRepository.loadExpenses();

        assertTrue(expenseRepository.getExpenses().isEmpty());
    }

    @Test
    void testSaveExpenses() {
        IFancyDatabase mockDatabase = mock(IFancyDatabase.class);
        when(mockDatabase.queryAll()).thenReturn(Collections.emptyList());

        ExpenseRepository expenseRepository = new ExpenseRepository(mockDatabase);

        for (int i = 0; i < 5; i++) {
            expenseRepository.addExpense(new Expense());
        }

        expenseRepository.saveExpenses();
        verify(mockDatabase, times(5)).persist(any(Expense.class));
    }
}
