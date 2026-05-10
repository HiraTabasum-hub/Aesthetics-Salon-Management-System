class SalonService {

private int serviceId; 

private String serviceName;
private double price;

public SalonService(int serviceId, String serviceName, double price) {
this.serviceId = serviceId;
this.serviceName = serviceName;
this.price = price;
}

public int getServiceId() {
return serviceId;
}

public String getServiceName() {
return serviceName;
}

public double getPrice() {
return price;
}


public void displayService() {
System.out.println("Service ID: " + serviceId);
System.out.println("Service Name: " + serviceName);
System.out.println("Price: " + price);
System.out.println("------------------------");
}
}
