import java.util.Scanner;
class atm{
    float balance = 5000;
    int PIN=9382;
    void checkpin(){
        System.out.println("enter your pin:");
        Scanner sc= new Scanner(System.in);
        int enteredpin = sc.nextInt();
        if(enteredpin==PIN){
            menu();
        }
        else{
            System.out.println("enter a valid pin");
            checkpin();
        }
    }    
         void menu(){
            System.out.println("enter your choice:");
            System.out.println("enter 1 for check balance:");
            System.out.println("enter 2 for withdraw money:");
            System.out.println("enter 3 for deposit money:");
            System.out.println("enter 4 for exit:");
            Scanner sc=new Scanner(System.in);
            int opt=sc.nextInt();
            if(opt==1){
                checkbalance();
            }
            else if(opt==2){
                withdrawmoney();
            }
            else if(opt==3){
                depositmoney();
            }
            else if(opt==4){
                return;
            }
            else{
                System.out.println("enter a valid option");
                menu();
            }
        }    
             void checkbalance(){
                System.out.println("your balance is:"+balance);
                menu();
            }
            public void withdrawmoney(){
                System.out.println("enter the amount:");
                Scanner sc=new Scanner(System.in);
                int amount=sc.nextInt();
                if(amount>balance){
                    System.out.println("Insufficient balance");
                }
                else{
                    balance=balance - amount;
                    System.out.println("withdrawl successful");
                    menu();
                }
            }
             void depositmoney(){
                System.out.println("enter the amount:");
                Scanner sc = new Scanner(System.in);
                int money=sc.nextInt();
                balance=balance + money;
                menu();
            }
}


public class atmmachine {
    public static void main(String[] args) {
     atm obj=new atm();
     obj.checkpin();   
    }
}
