import java.util.*;  

public class Bank {
 
    private static Scanner sc = new Scanner(System.in);
    private static Map<String, Account> accounts = new HashMap<>();
     private static String generateAccountNumber() {
        return "ACC" + (1000 + new Random().nextInt(9000)); 
    }
    public static void createaccount(){
        System.out.println("Enter the name:");
        String name = sc.nextLine();
        System.out.println("Enter the password :");
        String password = sc.nextLine();
        System.out.println("Enter the Initial Deposite:");
        double balance= sc.nextDouble();
        sc.nextLine();

        String accnumber = generateAccountNumber();
        Account newacc = new Account(name, accnumber, password, balance);
        accounts.put(accnumber,newacc);

        System.out.println("Your account is successfully created.");
        System.out.println("Your account number :"+ accnumber);
    }
    public static void loginaccount(){
        System.out.println("Enter the Account number:");
        String accNum = sc.nextLine();
        System.out.println("Enter the password:");
        String pass = sc.nextLine();
        Account acc = accounts.get(accNum);
        if(acc!= null&&acc.login(pass)){
            System.out.println("You have logged in Successfully . !Welcome " +acc.getName());
            accountMenu(acc);
            
        }else {
            System.out.println("Entered username or password is incorrect!");
        }
    }
    public static void accountMenu(Account acc){
        while(true){
            System.out.println("Welcome to account menu:");
            System.out.println("1. Withdraw ");
            System.out.println("2. deposite");
            System.out.println("3.Check balance ");
            System.out.println("4. Logout ");
            int choice;
            System.out.println("Please enter your option :");
            choice=sc.nextInt();

            switch(choice){
                case 1 ->{
                    System.out.println("Please enter the amount :");
                    double amt = sc.nextDouble();
                    Transaction.withdraw(acc,amt);
                }
                case 2 ->{
                    System.out.println("Enter the amount :");
                    double amt = sc.nextDouble();
                    Transaction.deposite(acc,amt);
                }
                case 3 ->{
                    Transaction.checkbalance(acc);
                }
                case 4 ->{
                    System.out.println("Logging out...!");
                    sc.nextLine();
                    return;
                }
                default ->{
                    System.out.println("Invalid option! Try again.");
                }
            }
        }
    }

    public static void main(String[] args) {
      while(true){
        System.out.println("____BANK MANAGEMENT MENU____");
        System.out.println("1.CREATE ACCOUNT ");
        System.out.println("2.LOGIN ACCOUNT ");
        System.out.println("3.EXIT ");
        System.out.println("Enter your chioce:");
        int choice = sc.nextInt();
        sc.nextLine();
        switch(choice){
            case 1 -> createaccount();
            case 2-> loginaccount();
            case 3-> {
                System.out.println("Thanks for using our bank system ");
                System.exit(0);
            }
            default ->{
                System.out.println("Invalid option! Please select correct option.");
            }
        }
      }
    }
}
