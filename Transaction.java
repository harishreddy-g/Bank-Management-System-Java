public class Transaction {
    public static void deposite(Account acc, double amount){
         if(amount<= 0){
            System.out.println("enter the valid amount !!");
            return;
        }else{
            acc.setbalance(acc.getbalance()+amount);
            System.out.println("deposited :"+ amount+ "  new balance:"+ acc.getbalance());
        }
       
    }
    public static void withdraw(Account acc, double amount){
       if(amount>acc.getbalance()){
        System.out.println("Insufficient balance");
       }else if(amount<0){
        System.out.println("enter valid amount !");
       }else{
        acc.setbalance(acc.getbalance()-amount);
        System.out.println("Amount withdrawn :"+ amount + "  New balance :" + acc.getbalance());
       }
       
    }
    public static void checkbalance(Account acc){
        System.out.println("your current balance :"+ acc.getbalance());
    }
}
