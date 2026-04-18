package com.veda.expense.service;

import com.veda.expense.model.Expense;
import com.veda.expense.model.Person;
import com.veda.expense.model.Settlement;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class ExpenseService {

    private final Map<String, Person> people = new LinkedHashMap<>();
    private final List<Expense> expenses = new ArrayList<>();

    // --- People ---

    public Person addPerson(String name) {
        String key = name.toLowerCase();
        if (people.containsKey(key))
            throw new IllegalArgumentException("Person '" + name + "' already exists.");
        Person p = new Person(name);
        people.put(key, p);
        return p;
    }

    public Collection<Person> getAllPeople() {
        return people.values();
    }

    public Person getPerson(String name) {
        Person p = people.get(name.toLowerCase());
        if (p == null)
            throw new IllegalArgumentException("Person '" + name + "' not found.");
        return p;
    }

    public boolean removePerson(String name) {
        return people.remove(name.toLowerCase()) != null;
    }

    // --- Expenses ---

    public Expense addExpense(String description, double amount,
                              String paidByName, List<String> splitAmongNames) {
        if (amount <= 0)
            throw new IllegalArgumentException("Amount must be positive.");

        Person paidBy = getPerson(paidByName);
        List<Person> splitAmong = splitAmongNames.stream()
                .map(this::getPerson).toList();

        double share = amount / splitAmong.size();
        paidBy.addPaid(amount);
        splitAmong.forEach(p -> p.addShare(share));

        Expense expense = new Expense(description, amount, paidByName, splitAmongNames);
        expenses.add(expense);
        return expense;
    }

    public List<Expense> getAllExpenses() {
        return Collections.unmodifiableList(expenses);
    }

    public double getTotalExpenses() {
        return expenses.stream().mapToDouble(Expense::getAmount).sum();
    }

    // --- Settlements (Greedy Algorithm) ---

    public List<Settlement> calculateSettlements() {
        PriorityQueue<Map.Entry<String, Double>> creditors = new PriorityQueue<>(
                (a, b) -> Double.compare(b.getValue(), a.getValue()));
        PriorityQueue<Map.Entry<String, Double>> debtors = new PriorityQueue<>(
                (a, b) -> Double.compare(a.getValue(), b.getValue()));

        for (Person p : people.values()) {
            double bal = Math.round(p.getBalance() * 100.0) / 100.0;
            if (bal > 0.001) creditors.add(Map.entry(p.getName(), bal));
            else if (bal < -0.001) debtors.add(Map.entry(p.getName(), bal));
        }

        List<Settlement> settlements = new ArrayList<>();

        while (!creditors.isEmpty() && !debtors.isEmpty()) {
            var creditor = creditors.poll();
            var debtor = debtors.poll();

            double amount = Math.min(creditor.getValue(), -debtor.getValue());
            amount = Math.round(amount * 100.0) / 100.0;

            settlements.add(new Settlement(debtor.getKey(), creditor.getKey(), amount));

            double newCred = Math.round((creditor.getValue() - amount) * 100.0) / 100.0;
            double newDeb  = Math.round((debtor.getValue() + amount) * 100.0) / 100.0;

            if (newCred > 0.001) creditors.add(Map.entry(creditor.getKey(), newCred));
            if (newDeb < -0.001) debtors.add(Map.entry(debtor.getKey(), newDeb));
        }

        return settlements;
    }

    public void resetAll() {
        people.clear();
        expenses.clear();
    }
}
