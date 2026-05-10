class Appointment {
private Customer customer;
private Staff staff;
private SalonService service;
private String appointmentDate;
private String status;

public Appointment(Customer customer, Staff staff, SalonService service, String appointmentDate, String status) {
this.customer = customer;
this.staff = staff;

this.service = service;
this.appointmentDate = appointmentDate;
this.status = status;
}

public void displayAppointment() {
System.out.println("Customer: " + customer.getName());
System.out.println("Staff: " + staff.getName());
System.out.println("Service: " + service.getServiceName());
System.out.println("Date: " + appointmentDate);
System.out.println("Status: " + status);
System.out.println("------------------------");
}
}