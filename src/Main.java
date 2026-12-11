
import model.Expense;
import service.ExpenseService;

import java.util.Scanner;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

public class Main {
    public static int getInt(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = sc.nextLine();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid integer.");
            }
        }
    }
    public static double getDouble(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = sc.nextLine();
            try {
                return Double.parseDouble(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid number.");
            }
        }
    }
    public static LocalDate getDate(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = sc.nextLine();
            try {
                return LocalDate.parse(input);
            } catch (DateTimeParseException e) {
                System.out.println("Invalid date format. Please enter in YYYY-MM-DD format.");
            }
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ExpenseService service = new ExpenseService();

        boolean running = true;

        while (running) {

            System.out.println("\n================================");
            System.out.println("     PERSONAL EXPENSE TRACKER");
            System.out.println("================================");
            System.out.println("1. Add Expense");
            System.out.println("2. View All Expenses");
            System.out.println("3. Search Expense");
            System.out.println("4. Update Expense");
            System.out.println("5. Delete Expense");
            System.out.println("6. Calculate Total");
            System.out.println("7. Exit");
            System.out.println("================================");
            

            int choice=getInt(sc, "Enter your choice: "); // Use the getInt method to ensure valid input

            

            switch (choice) {

                // ADD EXPENSE
                case 1:
                    try {
                        
                        int id = getInt(sc, "Enter Expense ID: ");
                        

                        System.out.print("Enter Title: ");
                        String title = sc.nextLine();

                        
                        double amount= getDouble(sc, "Enter Amount: ");
                        

                        System.out.print("Enter Category: ");
                        String category = sc.nextLine();

                        
                        LocalDate date=getDate(sc, "Enter Date (YYYY-MM-DD): ");
                        

                        System.out.print("Enter Description: ");
                        String description = sc.nextLine();

                        Expense expense = new Expense(
                            id, title, amount, category, date, description
                        );

                        service.addExpense(expense);

                    } catch (IllegalArgumentException | DateTimeParseException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;

                // VIEW EXPENSES
                case 2:
                    service.viewExpenses();
                    break;

                // SEARCH EXPENSE
                case 3:
                    
                        int searchId = getInt(sc, "Enter Expense ID to search: ");
                        service.searchExpense(searchId);
                    break;

                // UPDATE EXPENSE
                case 4:
                    try {
                       
                        int updateId = getInt(sc, "Enter Expense ID to update: ");

                        System.out.print("Enter New Title: ");
                        String newTitle = sc.nextLine();

                        
                        double newAmount = getDouble(sc, "Enter New Amount: ");

                        System.out.print("Enter New Category: ");
                        String newCategory = sc.nextLine();

                       
                        LocalDate newDate = getDate(sc, "Enter New Date (YYYY-MM-DD): ");

                        System.out.print("Enter New Description: ");
                        String newDescription = sc.nextLine();

                        service.updateExpense(
                            updateId,
                            newTitle,
                            newAmount,
                            newCategory,
                            newDate,
                            newDescription
                        );

                    } catch (IllegalArgumentException  e) {
                        System.out.println("Update failed: " + e.getMessage());
                    }
                    break;

                // DELETE EXPENSE
                case 5:
                      int deleteId = getInt(sc, "Enter Expense ID to delete: ");
                        service.deleteExpense(deleteId);
                    break;

                // CALCULATE TOTAL
                case 6:
                    double total = service.calculateTotal();

                    System.out.println("Total Expenses: Rs. " + total);
                    break;

                // EXIT
                case 7:
                    running = false;
                    System.out.println("Thank you for using Personal Expense Tracker!");
                    break;

                default:
                    System.out.println("Invalid choice. Please select 1-7.");
            }
        }

        sc.close();
    }
}
