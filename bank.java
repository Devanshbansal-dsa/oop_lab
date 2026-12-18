class Account { 
    int accountNum; 
    String name; 
} 

class SavingAcc extends Account { 
    int interestRate = 10; 
} 

class CurrentAcc extends Account { 
    int overdraftLimit = 5; 
} 

public class bank { 
    public static void main(String args[]) { 
        Account myAccount; 
        
        myAccount = new SavingAcc(); 
        myAccount.accountNum = 101;
        myAccount.name = "Rahul";
        System.out.println(myAccount.name + " opened a Savings Account.");
        System.out.println("Account Number: " + myAccount.accountNum);
        System.out.println("Interest Rate: " + ((SavingAcc) myAccount).interestRate + "%");
        System.out.println();
        
        myAccount = new CurrentAcc(); 
        myAccount.accountNum = 102;
        myAccount.name = "Rohan";
        System.out.println(myAccount.name + " switched to a Current Account.");
        System.out.println("Account Number: " + myAccount.accountNum);
        System.out.println("Overdraft Limit: " + ((CurrentAcc) myAccount).overdraftLimit);
    }
}
