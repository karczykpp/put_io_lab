package put.io.testing.mocks;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.net.ConnectException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.mockito.invocation.InvocationOnMock;
import org.mockito.stubbing.Answer;
import put.io.students.fancylibrary.service.FancyService;

public class ExpenseManagerTest {
    @Test
    void calculateTotal() {
        IExpenseRepository mockRepository = mock(IExpenseRepository.class);
        FancyService mockService = mock(FancyService.class);

        Expense e1 = new Expense();
        e1.setAmount(10);

        Expense e2 = new Expense();
        e2.setAmount(20);

        Expense e3 = new Expense();
        e3.setAmount(30);

        List<Expense> expenses = new ArrayList<>();
        expenses.add(e1);
        expenses.add(e2);
        expenses.add(e3);

        when(mockRepository.getExpenses()).thenReturn(expenses);

        ExpenseManager expenseManager = new ExpenseManager(mockRepository, mockService);
        long total = expenseManager.calculateTotal();
        assertEquals(60, total);
    }

    @Test
    void calculateTotalForCategory() {
        IExpenseRepository mockRepository = mock(IExpenseRepository.class);
        FancyService mockService = mock(FancyService.class);

        Expense home1 = new Expense();
        home1.setAmount(10);

        Expense home2 = new Expense();
        home2.setAmount(20);

        List<Expense> expenses = new ArrayList<>();
        expenses.add(home1);
        expenses.add(home2);

        Expense car1 = new Expense();
        car1.setAmount(50);
        List<Expense> carExpenses = new ArrayList<>();
        carExpenses.add(car1);

        when(mockRepository.getExpensesByCategory(anyString())).thenReturn(Collections.emptyList());
        when(mockRepository.getExpensesByCategory("Home")).thenReturn(expenses);
        when(mockRepository.getExpensesByCategory("Car")).thenReturn(carExpenses);

        ExpenseManager expenseManager = new ExpenseManager(mockRepository, mockService);

        assertEquals(30, expenseManager.calculateTotalForCategory("Home"));
        assertEquals(50, expenseManager.calculateTotalForCategory("Car"));

        assertEquals(0, expenseManager.calculateTotalForCategory("Nic"));

    }

    @Test
    void calculateTotalInDollars() throws ConnectException {
        IExpenseRepository mockRepository = mock(IExpenseRepository.class);
        FancyService mockService = mock(FancyService.class);

        Expense e1 = new Expense();
        e1.setAmount(40);
        List<Expense> expenses = new ArrayList<>();
        expenses.add(e1);

        when(mockRepository.getExpenses()).thenReturn(expenses);

        when(mockService.convert(anyDouble(), eq("PLN"), eq("USD"))).thenReturn(10.0);

        ExpenseManager expenseManager = new ExpenseManager(mockRepository, mockService);

        assertEquals(10, expenseManager.calculateTotalInDollars());
    }

    @Test
    void calculateTotalInDollarsThrowsException() throws ConnectException {
        IExpenseRepository mockRepository = mock(IExpenseRepository.class);
        FancyService mockService = mock(FancyService.class);

        Expense e1 = new Expense(); e1.setAmount(100);
        when(mockRepository.getExpenses()).thenReturn(Collections.singletonList(e1));

        when(mockService.convert(anyDouble(), eq("PLN"), eq("USD")))
                .thenThrow(new ConnectException());

        ExpenseManager expenseManager = new ExpenseManager(mockRepository, mockService);

        assertEquals(-1, expenseManager.calculateTotalInDollars());
    }

    @Test
    void calculateTotalInDollarsDynamic() throws ConnectException {
        IExpenseRepository mockRepository = mock(IExpenseRepository.class);
        FancyService mockService = mock(FancyService.class);

        Expense e1 = new Expense(); e1.setAmount(40);
        Expense e2 = new Expense(); e2.setAmount(80);
        List<Expense> expenses = new ArrayList<>();
        expenses.add(e1);
        expenses.add(e2);
        when(mockRepository.getExpenses()).thenReturn(expenses);

        when(mockService.convert(anyDouble(), eq("PLN"), eq("USD"))).thenAnswer(
                new Answer<Double>() {
                    @Override
                    public Double answer(InvocationOnMock invocation) throws Throwable {
                        double amountInPLN = invocation.getArgument(0);
                        return amountInPLN / 4.0;
                    }
                }
        );

        ExpenseManager expenseManager = new ExpenseManager(mockRepository, mockService);
        assertEquals(30, expenseManager.calculateTotalInDollars());
    }
}
