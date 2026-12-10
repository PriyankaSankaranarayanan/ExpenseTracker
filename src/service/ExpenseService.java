package service;
import model.Expense;
import java.util.ArrayList;
import java.time.LocalDate;
import java.util.List;
public class ExpenseService{
    private List<Expense> expenses = new ArrayList<>();
    public void addExpense(Expense expense){
        if(expense == null){
            throw new IllegalArgumentException("Expense cannot be null");
        }
        if(expenses.stream().anyMatch(e -> e.getExpenseId() == expense.getExpenseId())){
            throw new IllegalArgumentException("Expense with ID " + expense.getExpenseId() + " already exists");
        }
        expenses.add(expense);
    }
    public void viewExpenses(){
        if(expenses.isEmpty()){
            System.out.println("No expenses found.");
            return;
        }
        for(Expense expense: expenses){
            System.out.println(expense);
        }
    }
    public double calculateTotal(){
        double total=0;
        for(Expense expense: expenses){
            total += expense.getAmount();
        }
        return total;
    }
    public void deleteExpense(int expenseId){
        boolean deleted = expenses.removeIf(expense -> expense.getExpenseId() == expenseId);
        if(deleted){
            System.out.println("Expense with ID " + expenseId + " deleted");
        } else {
            System.out.println("Expense with ID " + expenseId + " not found.");
        }
    }
    public void searchExpense(int expenseId){
        for(Expense expense: expenses){
            if(expense.getExpenseId() == expenseId){
                System.out.println(expense);
                return;
            }
        }
        System.out.println("Expense with ID " + expenseId + " not found.");
    }
    public void updateExpense(int expenseId,String title,double amount,String category,LocalDate date,String description){
        for(Expense expense: expenses){
            if(expense.getExpenseId() == expenseId){
                Expense temp = new Expense(
                expenseId, title, amount, category, date, description
            );
                expense.setTitle(temp.getTitle());
                expense.setAmount(temp.getAmount());
                expense.setCategory(temp.getCategory());
                expense.setDate(temp.getDate());
                expense.setDescription(temp.getDescription());
                System.out.println("Expense with ID " + expenseId + " updated");
                return;
            }
        }
        System.out.println("Expense with ID " + expenseId + " not found.");
    }
    
}
