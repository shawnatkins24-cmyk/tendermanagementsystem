

package work2.tendermanagementsystem;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

class Bidder {
    private String name;
    private double bidAmount;
    
    public Bidder(String name, double bidAmount){
        this.name = name;
        this.bidAmount = bidAmount;
    }
    public String getName(){return name; }
    public double getBidAmount(){return bidAmount;}
}
class Project {
    private String tenderRef;
    private double contractValue;
    private double outstandingBalance;
    private Bidder winningBidder;
    private double totalPaymentReceived;
    private double totalExpensesIncurred;
    
    public Project(String tenderRef, double contractValue, double outstandingBalance, Bidder winningBidder){
        this.tenderRef =tenderRef;
        this.contractValue =contractValue;
        this.outstandingBalance =outstandingBalance;
        this.winningBidder =winningBidder;
    }
    public void addPayment(double amount){
        if(amount>0){
            totalPaymentReceived +=amount;
            outstandingBalance -=amount;
            if(outstandingBalance<0)outstandingBalance =0;
        }
    } 
    public void addExpense(double amount){
        if (amount > 0) totalExpensesIncurred +=amount;
    }
    public boolean isOutstandingCleared(){
        return outstandingBalance <=0;
    }
    public double getOutstandingBalance(){
        return outstandingBalance;
    }
    public double getProfitOrLoss(){
        return totalPaymentReceived - totalExpensesIncurred;
    }
    public void displayProjectDetails(){
        System.out.println("\nPROJECT DETAILS");
        System.out.println("Tender Reference" + tenderRef);
        System.out.println("Contract Value" + contractValue);
        System.out.println("Outstanding Balance" + outstandingBalance);
        System.out.println("Winning Bidder" + winningBidder.getName() + "Bid" + winningBidder.getBidAmount() +")");
        System.out.println("Total Payment Received" + totalPaymentReceived);
        System.out.println("Total Expenses Incurred" + totalExpensesIncurred);
        System.out.printf("Profit / Loss:%.2f\n", getProfitOrLoss());
    }
}
public class TenderManagementSystem {
    private static final Scanner s = new Scanner(System.in);

    public static void main(String[] args) {
        
        ArrayList<Bidder> bidders = new ArrayList<>();
        System.out.println("SUB-CONTRACT TENDER BIDDING");
        
        for (int i=1;i<=4;i++){
            System.out.println("\nBidder " + i + ":");
            String name = getValidString("Enter bidder name");
            double bid = getValidPositiveBid("Enter bid amount");
            bidders.add(new Bidder(name, bid));
        }
        Bidder winner = bidders.get(0);
        for (Bidder b : bidders) {
            if (b.getBidAmount() < winner.getBidAmount()){
                winner = b;
            }
        }
        System.out.println("\nWINNER:" + winner.getName() +
                " with bid " + winner.getBidAmount());
        
        System.out.println("\nPROJECT MONITORING");
        String tenderRef = getValidString("Enter Tender Reference Number");
        double contractValue = getValidPositiveDouble("Enter Agreed Contract Value");
        double outstanding = getValidPositiveDouble("Enter Outstanding Balance");
        
        Project project = new Project(tenderRef, contractValue, outstanding, winner);
        
        while(project.isOutstandingCleared()){
            System.out.println("\nOutstanding Balance"
                    + project.getOutstandingBalance()+ "--");
            
            int choice = getMenuChoice();
            
            if(choice==1){
                double payment = getValidPositiveDouble("Enter payment received");
                project.addPayment(payment);
                System.out.println("Payment recorded");
            }else{
                double expense = getValidPositiveDouble("Enter expense incurred");
                project.addExpense(expense);
                System.out.println("Expense recorded");
            }
        }
        project.displayProjectDetails();
    }
    
    private static String getValidString(String prompt){
        String input;
        do{
            System.out.print(prompt);
            input=s.nextLine().trim();
            if(input.isEmpty()){
                System.out.println("Input cannot be empty. Try again");
            }
        }while(input.isEmpty());
        return input;
    }
    
    private static double getValidPositiveBid(String prompt){
        while(true){
            try{
                System.out.print(prompt);
                double value =s.nextDouble();
                if (value>0)return value;
                System.out.println("Bid must be positive");
            } catch (InputMismatchException e){
                System.out.println("Invalid input. Enter a number.");
                s.next();
            }
        }
    }
    private static double getValidPositiveDouble(String prompt){
        double value;
        while (true){
            System.out.print(prompt);
            try {
                value =Double.parseDouble(s.nextLine());
                if (value >=0) return value;
                System.out.println("Value cannot be negative ");
            } catch (InputMismatchException e){
                System.out.println("Invalid input. Enter a number");
                s.next();
            }
        }
    }
    private static int getMenuChoice(){
        while (true){
            try {
                System.out.println("\n.Record Client Payment");
                System.out.println("2. Record Expense");
                System.out.print("Choice");
                int choice =s.nextInt();
                if (choice==1 || choice==2)return choice;
                System.out.println("Enter 1 or 2");
            } catch (InputMismatchException e){
                System.out.println("Invalid input. Enter 1 or 2");
                s.next();
            } 
        }
    }
}
