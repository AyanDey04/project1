import java.util.*;
interface utility{
    void get_details();
    void set_details();
}
class Hotel implements utility{
    String hotel_name;
    String hotel_address;
    String manager_name;
    int total_staff;
    public void get_details(){
        System.out.println("Hotel name: "+hotel_name);
        System.out.println("Hotel Address:"+hotel_address);
        System.out.println("Manager Name:"+manager_name);
        System.out.println("Total Staff:"+total_staff);
    }
   public void set_details(){
    Scanner sc = new Scanner(System.in);
    System.out.println("********* Enter Hotel Details *********");
    System.out.println();
    System.out.println("Enter Hotel Name:");
    hotel_name = sc.nextLine();
    System.out.println("Enter Hotel Address:");
    hotel_address = sc.nextLine();
    System.out.println("Enter Manager Name:");
    manager_name = sc.nextLine();
    System.out.println("Enter Total staff:");
    total_staff = sc.nextInt();      
    }
        
}
class Staff implements utility{
    String staff_name;
    String staff_address;
    int staff_age;
    String department;
    public void get_details(){
        System.out.println("Staff Name:"+staff_name);
        System.out.println("Staff Address:"+staff_address);
        System.out.println("Staff Age:"+staff_age);
        System.out.println("Department:"+department);
    }
    public void set_details(){
        Scanner sc = new Scanner(System.in);
        System.out.println("********* Enter Staff Details ********");
        System.out.println();
        System.out.println("Enter Staff Name:");
        staff_name = sc.nextLine();
        System.out.println("Enter Staff Address:");
        staff_address = sc.nextLine();
        System.out.println("Enter Department:");
        department = sc.nextLine();
        System.out.println("Enter Staff Age:");
        staff_age = sc.nextInt();
        
    }
}



public class Hotel_Management {
    static void menu(){
        System.out.println();
        System.out.println();
        System.out.println("*********** Welcome to Hotel Management System ***********");
        System.out.println();
        System.out.println();
        System.out.println("Enter Your Choice:");
        System.out.println();
        System.out.println("1.Add Hotel\t\t\t2.Add Staff");
        System.out.println();
        System.out.println("3.Get Hotels\t\t\t4.Get Staff");
        System.out.println();
        System.out.println("********* Enter 0 For Exit *********");
    }


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Hotel obj1[] = new Hotel[5];
        Staff obj2[] = new Staff[5];
        int obj1_counter=0;
        int obj2_counter=0;
        int choice=-1;
        while(choice!=0){
            menu();
            choice=sc.nextInt();
        while(choice!=6 && choice!=0){
            switch(choice){
                case 1:
                obj1[obj1_counter]= new Hotel();
                obj1[obj1_counter].set_details();
                System.out.println("1.Add New Hotels:");
                System.out.println("6.Go back to main menu");
                choice =sc.nextInt();
                obj1_counter++;
                break;
                case 2:
                obj2[obj2_counter]=new Staff();
                obj2[obj2_counter].set_details();
                System.out.println("2.Add New Staff");
                System.out.println("6.Go back to main menu");
                choice = sc.nextInt();
                obj2_counter++;
                break;
                case 3:
                for(int i=0;i<obj1_counter;i++){
                    obj1[i].get_details();
                    System.out.println();
                }
                System.out.println("6.Go back to main menu");
                System.out.println("Enter 0 for exit");
                choice = sc.nextInt();
                break;
                case 4:
                for(int i=0;i<obj2_counter;i++){
                    obj2[i].get_details();
                    System.out.println();
                }
                System.out.println("6.Go back to main menu");
                System.out.println("Enter 0 for exit");
                choice = sc.nextInt();
                break;


            }
        }
        
        }
    }
}