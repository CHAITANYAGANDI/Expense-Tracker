public class Expense {
   
    private String title;
    private String category;
    private double amount;


    public Expense(String title, String category, double amount){

        setTitle(title);
        setCategory(category);
        setAmount(amount);
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        if(category!=null && !(category.trim().isEmpty())){

            this.category = category;
        }

        else{

            System.out.println("category is invalid");
        } 
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {

        if(amount>=0.0){

            this.amount = amount;

        }

        else{

            System.out.println("Invalid amount");
        }
    }



    public void setTitle(String title){

        if(title!=null && !(title.trim().isEmpty())){

            this.title = title;
        }

        else{

            System.out.println("title is invalid");
        }   
    }

    public String getTitle(){

        return title;
    }

    public String getExpenseType(){

        if(amount>=1000){

            return "Major Expense";
        }

        else{

            return "Minor Expense";
        }
    }


    public void displayExpenseInfo(){

        System.out.println("Title: "+getTitle());
        System.out.println("Category :"+getCategory());
        System.out.println("Amount: "+getAmount());
        System.out.println("Expense Type: "+getExpenseType());
    }


}
