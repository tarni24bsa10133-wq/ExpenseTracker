
import java.util.*;

public class ExpenseTracker {
    
 
    static class Expense {
    
        public String whatFor;      
        public double cost;         
        public String type;         
        public String when;        
        
        
        public Expense(String whatFor, double cost, String type, String when) {
            this.whatFor = whatFor;
            this.cost = cost;
            this.type = type;
            this.when = when;
        }
        
       
        public void showExpense() {
            System.out.println(when + " | $" + cost + " | " + type + " | " + whatFor);
        }
    }
    
 
    static class ExpenseManager {
       
        private ArrayList<Expense> allExpenses;
        
       
        private String[] categories = {"Food", "Transport", "Fun", "Shopping", "Bills", "Other"};
        
        public ExpenseManager() {
            allExpenses = new ArrayList<>();  
        }
        
      
        public boolean addNewExpense(String whatFor, double cost, String type, String when) {
           
            if (cost <= 0) {
                System.out.println("Hmm... cost should be more than zero!");
                return false;
            }
            
          
            boolean validCategory = false;
            for (String cat : categories) {
                if (cat.equalsIgnoreCase(type)) {
                    validCategory = true;
                    break;
                }
            }
            
            if (!validCategory) {
                System.out.println("Oops! I don't have that category. Try: Food, Transport, etc.");
                return false;
            }
            
            
            Expense newExpense = new Expense(whatFor, cost, type, when);
            allExpenses.add(newExpense);
            System.out.println("Great! Added your expense.");
            return true;
        }
        
       
        public void showAllExpenses() {
            if (allExpenses.isEmpty()) {
                System.out.println("No expenses yet - start adding some!");
                return;
            }
            
            System.out.println("\n=== Here are all your expenses ===");
            for (int i = 0; i < allExpenses.size(); i++) {
                System.out.print((i + 1) + ". ");
                allExpenses.get(i).showExpense();
            }
        }
        
       
        public void showCategorySpending(String category) {
            System.out.println("\n=== Looking at " + category + " spending ===");
            double total = 0;
            boolean foundAny = false;
            
            for (Expense exp : allExpenses) {
                if (exp.type.equalsIgnoreCase(category)) {
                    exp.showExpense();
                    total += exp.cost;
                    foundAny = true;
                }
            }
            
            if (!foundAny) {
                System.out.println("No " + category + " expenses found.");
            } else {
                System.out.println("Total spent on " + category + ": $" + total);
            }
        }
        
       
        public void showSpendingSummary() {
            if (allExpenses.isEmpty()) {
                System.out.println("Nothing to summarize yet!");
                return;
            }
            
            System.out.println("\n=== Your Spending Overview ===");
            
            
            HashMap<String, Double> categoryTotals = new HashMap<>();
            double grandTotal = 0;
            
           
            for (Expense exp : allExpenses) {
                String cat = exp.type;
                double amount = exp.cost;
                
                
                if (categoryTotals.containsKey(cat)) {
                    categoryTotals.put(cat, categoryTotals.get(cat) + amount);
                } else {
                    categoryTotals.put(cat, amount);
                }
                grandTotal += amount;
            }
            
            
            for (String cat : categoryTotals.keySet()) {
                double catTotal = categoryTotals.get(cat);
                double percentage = (catTotal / grandTotal) * 100;
                System.out.printf("%s: $%.2f (%.1f%%)\n", cat, catTotal, percentage);
            }
            System.out.printf("TOTAL SPENT: $%.2f\n", grandTotal);
        }
        
        
        public String[] getCategories() {
            return categories;
        }
    }
    
    
    public static void main(String[] args) {
        ExpenseManager myTracker = new ExpenseManager();
        Scanner input = new Scanner(System.in);
        
        System.out.println("💰 Welcome to My Personal Expense Tracker! 💰");
        System.out.println("Let's keep track of where your money goes!");
        
        boolean keepRunning = true;
        
        while (keepRunning) {
            showMainMenu();
            int userChoice = getNumberInput(input, "What would you like to do? ");
            
            switch (userChoice) {
                case 1:
                    addExpenseFlow(input, myTracker);
                    break;
                case 2:
                    myTracker.showAllExpenses();
                    break;
                case 3:
                    viewByCategoryFlow(input, myTracker);
                    break;
                case 4:
                    myTracker.showSpendingSummary();
                    break;
                case 5:
                    System.out.println("Thanks for using the Expense Tracker! See you next time! 👋");
                    keepRunning = false;
                    break;
                default:
                    System.out.println("That option doesn't exist. Try 1-5!");
            }
        }
        input.close();
    }
    
   
    
    private static void showMainMenu() {
        System.out.println("\n------------- MAIN MENU -------------");
        System.out.println("1. ➕ Add a New Expense");
        System.out.println("2. 📋 View All Expenses"); 
        System.out.println("3. 🎯 View by Category");
        System.out.println("4. 📊 Spending Summary");
        System.out.println("5. ❌ Exit");
        System.out.println("-------------------------------------");
    }
    
    private static void addExpenseFlow(Scanner input, ExpenseManager tracker) {
        System.out.println("\n>>> Let's add a new expense!");
        
        System.out.print("What did you spend on? ");
        String description = input.nextLine();
        
        double amount = getNumberInput(input, "How much did it cost? $");
        
        System.out.println("Available categories: Food, Transport, Fun, Shopping, Bills, Other");
        System.out.print("Which category? ");
        String category = input.nextLine();
        
        System.out.print("When was this? (e.g., Nov 25, Today, Yesterday): ");
        String date = input.nextLine();
        
        tracker.addNewExpense(description, amount, category, date);
    }
    
    private static void viewByCategoryFlow(Scanner input, ExpenseManager tracker) {
        String[] availableCats = tracker.getCategories();
        System.out.println("\nAvailable categories:");
        for (String cat : availableCats) {
            System.out.println("- " + cat);
        }
        System.out.print("Which category do you want to see? ");
        String chosenCategory = input.nextLine();
        tracker.showCategorySpending(chosenCategory);
    }
    

    private static double getNumberInput(Scanner input, String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Double.parseDouble(input.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number! (e.g., 15.50)");
            }
        }
    }
}