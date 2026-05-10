import java.util.ArrayList;
import java.util.Scanner;

public class Main {
public static void main(String[] args) {
Scanner scanner = new Scanner(System.in);

ArrayList<Customer> customers = new ArrayList<>();
ArrayList<Staff> staffList = new ArrayList<>();
ArrayList<SalonService> services = new ArrayList<>();
ArrayList<Appointment> appointments = new ArrayList<>();


// Sample Staff
staffList.add(new Staff("Sara", "03001234567", "Hair Specialist"));
staffList.add(new Staff("Hina", "03111234567", "Makeup Artist"));

// Sample Services
services.add(new SalonService(1, "Haircut", 1500));
services.add(new SalonService(2, "Facial", 3000));
services.add(new SalonService(3, "Bridal Makeup", 25000));

int choice = 0;
while (choice != 7) {
System.out.println("\n===== AESTHETICS SALON SYSTEM =====");
System.out.println("1. Add Customer");
System.out.println("2. View Customers");
System.out.println("3. View Staff");
System.out.println("4. View Services");
System.out.println("5. Add Appointment");
System.out.println("6. View Appointments");
System.out.println("7. Exit");
System.out.print("Enter Choice: ");

try {
choice = scanner.nextInt();
scanner.nextLine();

switch (choice) {
case 1:
System.out.print("Enter Customer ID: ");
int id = scanner.nextInt();

scanner.nextLine();
System.out.print("Enter Customer Name: ");
String cname = scanner.nextLine();
System.out.print("Enter Phone Number: ");
String phone = scanner.nextLine();
Customer customer = new Customer(id, cname, phone);
customers.add(customer);
System.out.println("Customer Added Successfully!");
break;

case 2:
if (customers.isEmpty()) {
System.out.println("No Customers Found.");
}
else {
for (Customer c : customers) {
c.displayInfo();

}
}
break;

case 3:
for (Staff s : staffList) {
s.displayInfo();
}
break;

case 4:
for (SalonService s : services) {
s.displayService();
}
break;
case 5:

    if (customers.isEmpty()) {
        System.out.println("Please add customer first.");
        break;
    }

    // show customers
    System.out.println("Select Customer:");
    for (int i = 0; i < customers.size(); i++) {
        System.out.println(i + 1 + ". " + customers.get(i).getName());
    }

    int cIndex = scanner.nextInt() - 1;

    System.out.println("Select Staff:");
    for (int i = 0; i < staffList.size(); i++) {
        System.out.println(i + 1 + ". " + staffList.get(i).getName());
    }

    int sIndex = scanner.nextInt() - 1;

    System.out.println("Select Service:");
    for (int i = 0; i < services.size(); i++) {
        System.out.println(i + 1 + ". " + services.get(i).getServiceName());
    }

    int serIndex = scanner.nextInt() - 1;
    scanner.nextLine();

    System.out.print("Enter Appointment Date: ");
    String date = scanner.nextLine();

    Appointment appointment = new Appointment(
            customers.get(cIndex),
            staffList.get(sIndex),
            services.get(serIndex),
            date,
            "Pending"
    );

    appointments.add(appointment);

    System.out.println("Appointment Added Successfully!");
    break;




case 6:
if (appointments.isEmpty()) {
System.out.println("No Appointments Found.");
}
else {
for (Appointment a : appointments) {
a.displayAppointment();
}
}
break;
case 7:
System.out.println("Thank You For Using Salon System.");
break;
default:
System.out.println("Invalid Choice.");
}
}
catch (Exception e) {
System.out.println("Invalid Input Entered.");
scanner.nextLine();
      }
    }
  }
}

