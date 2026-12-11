package model;

import java.time.LocalDate;

public class Expense{
    private int expenseId;
    private String title;
    private double amount;
    private String category;
    private LocalDate date;
    private String description;
   public Expense(int expenseId, String title, double amount, String category, LocalDate date, String description) {
        setExpenseId(expenseId);
        setTitle(title);
        setAmount(amount);
        setCategory(category);
        setDate(date);
        setDescription(description);
    }

    public int getExpenseId() {
        return expenseId;
    }

    public void setExpenseId(int expenseId) {
        if (expenseId <= 0) {
            throw new IllegalArgumentException("Expense ID must be positive");
        }
        this.expenseId = expenseId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        if(title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Title cannot be null or empty");
        }
        this.title = title.trim();
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        if (amount <= 0 || !Double.isFinite(amount)) {
            throw new IllegalArgumentException("Amount must be positive and finite");
        }
        this.amount = amount;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        if(category == null || category.trim().isEmpty()) {
            throw new IllegalArgumentException("Category cannot be null or empty");
        }
        this.category = category.trim();
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        if (date == null || date.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("Invalid expense date");
        }
        this.date = date;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
    this.description = (description == null) ? "" : description.trim();
}
@Override 
    public String toString(){
        return "ExpenseId: " + expenseId + "\n Title: " + title + "\n Amount: " + amount + "\n Category: " + category + "\n Date: " + date + "\n Description: " + description;
    }
}