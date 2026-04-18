package com.veda.expense.controller;

import com.veda.expense.model.Expense;
import com.veda.expense.model.Person;
import com.veda.expense.model.Settlement;
import com.veda.expense.service.ExpenseService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class ExpenseController {

    private final ExpenseService service;

    public ExpenseController(ExpenseService service) {
        this.service = service;
    }

    // ── PEOPLE ──────────────────────────────────────────

    @GetMapping("/people")
    public ResponseEntity<Collection<Person>> getAllPeople() {
        return ResponseEntity.ok(service.getAllPeople());
    }

    @PostMapping("/people")
    public ResponseEntity<?> addPerson(@RequestBody Map<String, String> body) {
        try {
            String name = body.get("name");
            if (name == null || name.isBlank())
                return ResponseEntity.badRequest().body(Map.of("error", "Name is required."));
            Person p = service.addPerson(name.trim());
            return ResponseEntity.ok(p);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    @DeleteMapping("/people/{name}")
    public ResponseEntity<?> removePerson(@PathVariable String name) {
        boolean removed = service.removePerson(name);
        if (removed) return ResponseEntity.ok(Map.of("message", name + " removed."));
        return ResponseEntity.notFound().build();
    }

    // ── EXPENSES ─────────────────────────────────────────

    @GetMapping("/expenses")
    public ResponseEntity<List<Expense>> getAllExpenses() {
        return ResponseEntity.ok(service.getAllExpenses());
    }

    @PostMapping("/expenses")
    public ResponseEntity<?> addExpense(@RequestBody Map<String, Object> body) {
        try {
            String description = (String) body.get("description");
            double amount = Double.parseDouble(body.get("amount").toString());
            String paidBy = (String) body.get("paidBy");

            @SuppressWarnings("unchecked")
            List<String> splitAmong = (List<String>) body.get("splitAmong");

            if (description == null || paidBy == null || splitAmong == null || splitAmong.isEmpty())
                return ResponseEntity.badRequest().body(Map.of("error", "Missing required fields."));

            Expense expense = service.addExpense(description, amount, paidBy, splitAmong);
            return ResponseEntity.ok(expense);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    @GetMapping("/expenses/total")
    public ResponseEntity<Map<String, Double>> getTotal() {
        return ResponseEntity.ok(Map.of("total", service.getTotalExpenses()));
    }

    // ── SETTLEMENTS ──────────────────────────────────────

    @GetMapping("/settlements")
    public ResponseEntity<List<Settlement>> getSettlements() {
        return ResponseEntity.ok(service.calculateSettlements());
    }

    // ── RESET ────────────────────────────────────────────

    @DeleteMapping("/reset")
    public ResponseEntity<Map<String, String>> reset() {
        service.resetAll();
        return ResponseEntity.ok(Map.of("message", "All data cleared."));
    }
}
