
package repository;

import model.Expense;
import java.time.LocalDate;
import java.sql.SQLException;

public class ExpenseRepositoryTest {

    public static void main(String[] args) {

        ExpenseRepository repository = new ExpenseRepository();

        Expense expense = new Expense(
            1001,
            "Lunch",
            150.00,
            "Food",
            LocalDate.now(),
            "Lunch expense"
        );

        try {
            repository.addExpense(expense);
        } catch (SQLException e) {
            System.out.println("Failed to save expense.");
            e.printStackTrace();
        }
    }
}
