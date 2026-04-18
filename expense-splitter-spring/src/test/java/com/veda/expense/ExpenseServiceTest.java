package com.veda.expense;

import com.veda.expense.model.Settlement;
import com.veda.expense.service.ExpenseService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ExpenseServiceTest {

    private ExpenseService service;

    @BeforeEach
    void setUp() {
        service = new ExpenseService();
        service.addPerson("Alice");
        service.addPerson("Bob");
        service.addPerson("Charlie");
    }

    @Test
    void testAddPersonDuplicateThrows() {
        assertThrows(IllegalArgumentException.class, () -> service.addPerson("Alice"));
    }

    @Test
    void testEqualSplit() {
        service.addExpense("Dinner", 300.0, "Alice", List.of("Alice", "Bob", "Charlie"));
        assertEquals(200.0, service.getPerson("Alice").getBalance(), 0.01);
        assertEquals(-100.0, service.getPerson("Bob").getBalance(), 0.01);
    }

    @Test
    void testSettlements() {
        service.addExpense("Hotel", 900.0, "Alice", List.of("Alice", "Bob", "Charlie"));
        List<Settlement> s = service.calculateSettlements();
        assertFalse(s.isEmpty());
        double total = s.stream().mapToDouble(Settlement::getAmount).sum();
        assertEquals(600.0, total, 0.01);
    }

    @Test
    void testNoSettlementsWhenEven() {
        service.addExpense("A", 300.0, "Alice", List.of("Alice", "Bob", "Charlie"));
        service.addExpense("B", 300.0, "Bob",   List.of("Alice", "Bob", "Charlie"));
        service.addExpense("C", 300.0, "Charlie", List.of("Alice", "Bob", "Charlie"));
        assertTrue(service.calculateSettlements().isEmpty());
    }

    @Test
    void testTotalExpenses() {
        service.addExpense("Lunch", 200.0, "Alice", List.of("Alice", "Bob"));
        service.addExpense("Cab",   100.0, "Bob",   List.of("Bob", "Charlie"));
        assertEquals(300.0, service.getTotalExpenses(), 0.01);
    }

    @Test
    void testNegativeAmountThrows() {
        assertThrows(IllegalArgumentException.class, () ->
                service.addExpense("Bad", -50.0, "Alice", List.of("Alice", "Bob")));
    }

    @Test
    void testReset() {
        service.addExpense("Trip", 500.0, "Alice", List.of("Alice", "Bob"));
        service.resetAll();
        assertEquals(0, service.getAllExpenses().size());
    }
}
