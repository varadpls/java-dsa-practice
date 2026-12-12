package corejava.oop;
public class BankDemo{
    public static void main(String[] args){
        BankAccount acc1 = new BankAccount("106","Varad",1000);
        BankAccount acc2 = new BankAccount("95","Ayush",1500);
        acc1.deposit(2000);
        acc1.withdraw(1000);
        acc2.deposit(10000);
        acc2.withdraw(5000);
        acc2.transferTo(acc1,1000);
        System.out.println(acc1);
        System.out.println(acc2);
        try{
            acc1.withdraw(100000);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: "+ e.getMessage());
        }
        try{
            acc1.transferTo(null,1000);
        }catch (IllegalArgumentException e) {
            System.out.println("Error: "+ e.getMessage());
        }
        try{
            acc1.deposit(-500);
        }catch (IllegalArgumentException e) {
            System.out.println("Error: "+ e.getMessage());
        }
    }
}