class Staff extends Person {
private String specialization;

public Staff(String name, String phone, String specialization) {
super(name, phone);
this.specialization = specialization;
}

public String getSpecialization() {
return specialization;
}

@Override
public void displayInfo() {
System.out.println("Staff Name: " + name);
System.out.println("Phone: " + phone);
System.out.println("Specialization: " + specialization);
System.out.println("------------------------");
}
}
