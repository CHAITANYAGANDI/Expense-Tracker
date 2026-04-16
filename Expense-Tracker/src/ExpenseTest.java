import java.util.ArrayList;
import java.util.Scanner;

public class ExpenseTest {

    public static void menu(){

        System.out.println("!. Add Expense");
        System.out.println("2. View All Expenses");
        System.out.println("3. View Total Expenses");
        System.out.println("4. View Expense by Title");
        System.out.println("5. View Expenses by Category");
        System.out.println("6. Delete Expense by Title");
        System.out.println("7. Update Expense Amount by Title");
        System.out.println("8. Exit");

    }

    public static void addExpense(Scanner input, ArrayList<Expense> expenses){


        input.nextLine();

        System.out.println("Enter expense title: ");
        String expenseTitle = input.nextLine();

        System.out.println("Enter expense category: ");
        String expenseCategory = input.nextLine();

        System.out.println("Enter expense amount: ");
        double expenseAmount = input.nextDouble();

        Expense foundExpense = findExpenseByTitleAndCategory(expenses, expenseTitle, expenseCategory);

        if(foundExpense!=null){

            System.out.println("Expense already exists");
        }

        else{

            expenses.add(new Expense(expenseTitle, expenseCategory, expenseAmount));

            System.out.println("Expense created successfully");
        }

    }

    public static Expense findExpenseByTitle(ArrayList<Expense> expenses, String title){

        for(Expense ex:expenses){

            if(ex.getTitle().equalsIgnoreCase(title)){

                return ex;

            }
        }

        return null;
    }


    public static Expense findExpenseByTitleAndCategory(ArrayList<Expense> expenses, String title, String category) {

        for (Expense ex : expenses) {

            if (ex.getTitle().equalsIgnoreCase(title) && ex.getCategory().equalsIgnoreCase(category)) {

                return ex;
            }
        }

        return null;
    }

    public static void viewExpenseByTitle(Scanner input, ArrayList<Expense> expenses){

        input.nextLine();

        System.out.println("Enter expense title: ");
        String exTitle = input.nextLine();

        Expense foundExpense = findExpenseByTitle(expenses, exTitle);

        
        if(foundExpense!=null){

            foundExpense.displayExpenseInfo();
                
        }

        else{

            System.out.println("Expense not found");
        }
    }

    public static void viewExpenseByCategory(Scanner input, ArrayList<Expense> expenses){

        input.nextLine();

        System.out.println("Enter expense category: ");
        String exCat = input.nextLine();

        boolean found = false;

        for(Expense ex: expenses){

            if(ex.getCategory().equalsIgnoreCase(exCat)){

                ex.displayExpenseInfo();
                System.out.println();
                found=true;
            }
    
        }

        if(!found){

            System.out.println("No expenses found");
        }
    }

    public static void deleteExpense(Scanner input, ArrayList<Expense> expenses){

        input.nextLine();

        System.out.println("Enter expense title: ");
        String exTitleToDelete = input.nextLine();

        System.out.println("Enter expense category");
        String exCatToDelete = input.nextLine();


        Expense foundExpense = findExpenseByTitleAndCategory(expenses, exTitleToDelete, exCatToDelete);

        if(foundExpense!=null){

            expenses.remove(foundExpense);
            System.out.println("Expense deleted successfully");
        }

        else{

           System.out.println("Expense not found");
        }
    }


    public static void updateExpenseAmount(ArrayList<Expense> expenses, Scanner input){

        input.nextLine();

        System.out.println("Enter expense to update: ");

        String expToUpdate = input.nextLine();

        System.out.println("Enter expense category");
        String exCatToDelete = input.nextLine();


        Expense foundExpense = findExpenseByTitleAndCategory(expenses, expToUpdate, exCatToDelete);

        if(foundExpense!=null){

            System.out.println("Enter amount to update: ");

            double updatedAmount = input.nextDouble();

            if (updatedAmount >= 0.0) {

                foundExpense.setAmount(updatedAmount);
                System.out.println("Expense updated successfully");
            } 
            
            else {

                System.out.println("Invalid amount");
            }
        }

        else{

            System.out.println("Expense not found");
        }
    }

    public static double calculateTotalExpenses(ArrayList<Expense> expenses){

        double sumOfAllExpenses = 0.0;

        for(Expense ex: expenses){

            sumOfAllExpenses+=ex.getAmount();
        }

        return sumOfAllExpenses;
    }


    public static void viewAllExpenses(ArrayList<Expense> expenses){

        if (expenses.isEmpty()){

           System.out.println("No expenses found");
        }

        else{

            for(Expense ex: expenses){

                ex.displayExpenseInfo();
                System.out.println();

            }
        }

    }

    public static void main(String[] args) {

        ArrayList<Expense> expenses = new ArrayList<>();
        Scanner input = new Scanner(System.in);


        while(true){

            System.out.println();

            menu();

            int userInput = input.nextInt();

            if(userInput == 1){

                addExpense(input, expenses);
            }

            else if(userInput == 2){

                viewAllExpenses(expenses);
            }

            else if(userInput == 3){

                double totalAmount = calculateTotalExpenses(expenses);
                System.out.println("Total Expenses: "+totalAmount);

            }

            else if(userInput ==4) {

                viewExpenseByTitle(input, expenses);

            }

            else if(userInput == 5){

                viewExpenseByCategory(input, expenses);

            }

            else if(userInput == 6){

                deleteExpense(input, expenses);

            }

            else if(userInput == 7){

                updateExpenseAmount(expenses, input);
            }

            else if(userInput == 8){

                
                System.out.println("Exiting...");
                break;
            }

            else{

                System.out.println("Invalid Choice");
            }
        }

        input.close();

    }

}
