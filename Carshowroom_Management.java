import java.util.Scanner;
interface utility{
    void get_details();
    void set_details();
}
class Showroom implements utility{
    String showroom_name;
    String showroom_address;
    String Manager_name;
    int total_employee;
    int total_cars=0;

     public void get_details(){
        System.out.println("Showroom Name:"+showroom_name);
        System.out.println("Showroom Address:"+showroom_address);
        System.out.println("Manager Name:"+Manager_name);
        System.out.println("Total Employee:"+total_employee);
        System.out.println("Total Cars:"+total_cars);

     }
     public void set_details(){
        Scanner sc = new Scanner(System.in);
        System.out.println("************Enter Showroom Details************");
        System.out.println();
        System.out.println();
        System.out.println("Enter Showroom Name:");
        showroom_name = sc.nextLine();
        System.out.println("Enter Showroom Address:");
        showroom_address = sc.nextLine();
        System.out.println("Enter Manager Name:");
        Manager_name = sc.nextLine();
        System.out.println("Enter Total Employee:");
        total_employee = sc.nextInt();
        System.out.println("Enter Total Cars:");
        total_cars = sc.nextInt();

        
     }

}
 class Employee extends Showroom implements utility{
    
    String Name_employee;
    String employee_department;
    int employee_id;
    int employee_age;
    
    public void get_details(){
        System.out.println("Employee ID:"+employee_id);
        System.out.println("Employee Name:"+Name_employee);
        System.out.println("Employee Age:"+employee_age);
        System.out.println("Employee Department:"+employee_department);
    }
    public void set_details(){
        Scanner sc = new Scanner(System.in);
        System.out.println("**********Enter Employee Details**********");
        System.out.println();
        System.out.println();
        System.out.println("Enter Employee Name:");
        Name_employee = sc.nextLine();
        System.out.println("Enter Employee Department:");
        employee_department = sc.nextLine();
        System.out.println("Enter Employee ID:");
        employee_id = sc.nextInt();
        System.out.println("Enter Employee Age:");
        employee_age = sc.nextInt();
    }

}
 class Car extends Showroom implements utility{
    String car_name;
    String car_brand;
    String car_color;
    String car_fuel_type;
    int car_price;
    public void get_details(){
        System.out.println("Car Name:"+car_name);
        System.out.println("Car Brand:"+car_brand);
        System.out.println("Car Color:"+car_color);
        System.out.println("Car Fuel Type:"+car_fuel_type);
        System.out.println("Car Price:"+car_price);
    }
    public void set_details(){
        Scanner sc = new Scanner(System.in);
        System.out.println("**********Enter Car Details*********");
        System.out.println();
        System.out.println();
        System.out.println("Enter Car Name:");
        car_name = sc.nextLine();
        System.out.println("Enter Car Brand:");
        car_brand = sc.nextLine();
        System.out.println("Enter Car Color:");
        car_color = sc.next();
        System.out.println("Enter Car Price:");
        car_price = sc.nextInt();
        System.out.println("Enter Fuel Type:");
        car_fuel_type = sc.nextLine();
        
        
    }

}

public class Carshowroom_Management {
    static void menu(){
        System.out.println("************ Welcome to Car Showroom Management System ************");
        System.out.println();
        System.out.println();
        System.out.println("**** Enter Your Choice *****");
        System.out.println();
        System.out.println("1.Add Showroom\t\t\t2.Add Employee\t\t\t3.Add Cars");
        System.out.println();
        System.out.println("4.Get Showroom\t\t\t5.Get Employee\t\t\t6.Get Cars");
        System.out.println();
        System.out.println();
        System.out.println("*************Enter 0 For Exit************");
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Showroom sh[] = new Showroom[5];
        Employee em[] = new Employee[10];
        Car car[] = new Car[10];
        int sh_counter = 0;
        int em_counter = 0;
        int car_counter = 0;
        int choice = -1;
        while(choice!=0){
            menu();
            choice = sc.nextInt();
            while(choice!=7 && choice!=0){
                switch(choice){
                    case 1:
                    sh[sh_counter] = new Showroom();
                    sh[sh_counter].set_details();
                    sh_counter++;
                    System.out.println("1.Add New Showroom");
                    System.out.println("7.Go Back To Main Menu");
                    choice = sc.nextInt();
                    break;
                    case 2:
                    em[em_counter] = new Employee();
                    em[em_counter].set_details();
                    em_counter++;
                    System.out.println("2.Add New Employee");
                    System.out.println("7.Go Back To Main Menu");
                    choice = sc.nextInt();
                    break;
                    case 3:
                    car[car_counter] = new Car();
                    car[car_counter].set_details();
                    car_counter++;
                    System.out.println("3.Add New Car");
                    System.out.println("7.Go Back To Main Menu");
                    choice = sc.nextInt();
                    break;
                    case 4:
                    for(int i=0;i<sh_counter;i++){
                        sh[i].get_details();
                        System.out.println();
                        System.out.println();
                    }
                    
                    System.out.println("7.Go Back To Main Menu");
                    System.out.println("0.Exit");
                    choice = sc.nextInt();
                    break;
                    case 5:
                    for(int i=0;i<em_counter;i++){
                         em[i].get_details();
                         System.out.println();
                         System.out.println();
                    }
                
                    
                    System.out.println("7.Go Back To Main Menu");
                    System.out.println("0.Exit");
                    choice = sc.nextInt();
                    break;
                    case 6:
                    for(int i=0;i<car_counter;i++){
                        car[car_counter].get_details();
                        System.out.println();
                        System.out.println();

                    }
                    
                    System.out.println("7.Go Back To Main Menu");
                    System.out.println("0.Exit");
                    choice = sc.nextInt();
                    break;


                }
            }

        }
    }
}
