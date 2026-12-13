
package repository;

import model.Expense;
import db.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Date;

import java.util.ArrayList;
import java.util.List;

public class ExpenseRepository {

    // 1. ADD EXPENSE
    public void addExpense(Expense expense) throws SQLException {

        String sql = "INSERT INTO expenses " +
                     "(expense_id, title, amount, category, expense_date, description) " +
                     "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, expense.getExpenseId());
            statement.setString(2, expense.getTitle());
            statement.setDouble(3, expense.getAmount());
            statement.setString(4, expense.getCategory());
            statement.setDate(5, Date.valueOf(expense.getDate()));
            statement.setString(6, expense.getDescription());

            statement.executeUpdate();
        }
    }


    // 2. VIEW ALL EXPENSES
    public List<Expense> viewAllExpenses() throws SQLException {

        List<Expense> expenses = new ArrayList<>();

        String sql = "SELECT * FROM expenses";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {

                Expense expense = new Expense(
                    resultSet.getInt("expense_id"),
                    resultSet.getString("title"),
                    resultSet.getDouble("amount"),
                    resultSet.getString("category"),
                    resultSet.getDate("expense_date").toLocalDate(),
                    resultSet.getString("description")
                );

                expenses.add(expense);
            }
        }

        return expenses;
    }


    // 3. SEARCH EXPENSE BY ID
    public Expense searchExpense(int expenseId) throws SQLException {

        String sql = "SELECT * FROM expenses WHERE expense_id = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, expenseId);

            try (ResultSet resultSet = statement.executeQuery()) {

                if (resultSet.next()) {

                    return new Expense(
                        resultSet.getInt("expense_id"),
                        resultSet.getString("title"),
                        resultSet.getDouble("amount"),
                        resultSet.getString("category"),
                        resultSet.getDate("expense_date").toLocalDate(),
                        resultSet.getString("description")
                    );
                }
            }
        }

        return null;
    }


    // 4. UPDATE EXPENSE
    public boolean updateExpense(Expense expense) throws SQLException {

        String sql = "UPDATE expenses SET " +
                     "title = ?, amount = ?, category = ?, " +
                     "expense_date = ?, description = ? " +
                     "WHERE expense_id = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, expense.getTitle());
            statement.setDouble(2, expense.getAmount());
            statement.setString(3, expense.getCategory());
            statement.setDate(4, Date.valueOf(expense.getDate()));
            statement.setString(5, expense.getDescription());
            statement.setInt(6, expense.getExpenseId());

            return statement.executeUpdate() > 0;
        }
    }


    // 5. DELETE EXPENSE
    public boolean deleteExpense(int expenseId) throws SQLException {

        String sql = "DELETE FROM expenses WHERE expense_id = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, expenseId);

            return statement.executeUpdate() > 0;
        }
    }
}
