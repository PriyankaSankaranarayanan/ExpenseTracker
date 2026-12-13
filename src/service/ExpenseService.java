
package service;

import model.Expense;
import repository.ExpenseRepository;

import java.time.LocalDate;
import java.sql.SQLException;
import java.util.List;

public class ExpenseService {

    private final ExpenseRepository repository = new ExpenseRepository();

    // 1. ADD EXPENSE
    public void addExpense(Expense expense) throws SQLException {

        if (expense == null) {
            throw new IllegalArgumentException("Expense cannot be null");
        }

        Expense existing = repository.searchExpense(expense.getExpenseId());

        if (existing != null) {
            throw new IllegalArgumentException(
                "Expense with ID " + expense.getExpenseId() + " already exists"
            );
        }

        repository.addExpense(expense);

        System.out.println("Expense added successfully!");
    }


    // 2. VIEW ALL EXPENSES
    public void viewExpenses() throws SQLException {

        List<Expense> expenses = repository.viewAllExpenses();

        if (expenses.isEmpty()) {
            System.out.println("No expenses found.");
            return;
        }

        for (Expense expense : expenses) {
            System.out.println(expense);
            System.out.println("-------------------------");
        }
    }


    // 3. CALCULATE TOTAL
    public double calculateTotal() throws SQLException {

        double total = 0;

        List<Expense> expenses = repository.viewAllExpenses();

        for (Expense expense : expenses) {
            total += expense.getAmount();
        }

        return total;
    }


    // 4. DELETE EXPENSE
    public void deleteExpense(int expenseId) throws SQLException {

        boolean deleted = repository.deleteExpense(expenseId);

        if (deleted) {
            System.out.println("Expense with ID " + expenseId + " deleted.");
        } else {
            System.out.println("Expense with ID " + expenseId + " not found.");
        }
    }


    // 5. SEARCH EXPENSE
    public void searchExpense(int expenseId) throws SQLException {

        Expense expense = repository.searchExpense(expenseId);

        if (expense != null) {
            System.out.println(expense);
        } else {
            System.out.println("Expense with ID " + expenseId + " not found.");
        }
    }


    // 6. UPDATE EXPENSE
    public void updateExpense(
            int expenseId,
            String title,
            double amount,
            String category,
            LocalDate date,
            String description) throws SQLException {

        // Create a temporary object to validate the new values
        Expense updatedExpense = new Expense(
            expenseId,
            title,
            amount,
            category,
            date,
            description
        );

        boolean updated = repository.updateExpense(updatedExpense);

        if (updated) {
            System.out.println("Expense with ID " + expenseId + " updated.");
        } else {
            System.out.println("Expense with ID " + expenseId + " not found.");
        }
    }
}
