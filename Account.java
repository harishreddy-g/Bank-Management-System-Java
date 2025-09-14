public class Account {
    private String name;
    private String accnumber;
    private double balance ;
    private String password;
     Account(String name, String accnumber , String password, double balance){
        this.name = name ;
        this.accnumber= accnumber;
        this. password=password;
        this.balance =balance;
     }
     public String getName(){
        return name;
     }
     public String getAccnumber(){
        return accnumber;
     }
     public boolean login(String password ){
        return this.password.equals(password);
        
     }
     // balance setters and getters!
     public double getbalance(){
        return balance;
     }
     public void setbalance(double balance){
        this.balance = balance;
     } 
}
