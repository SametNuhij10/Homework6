package Homework1;

import java.util.ArrayList;
import java.util.List;

public class HotelHM2 {
    private List<HotelService> services;
    private List<HotelStaff> staff;

    public HotelHM2() {
        this.services = new ArrayList<>();
        this.staff = new ArrayList<>();
    }

    public void addService(HotelService service) {
        services.add(service);
    }

    public void showAllServices() {
        System.out.println("All services:");
        for (HotelService s : services) {
            System.out.println(s);
        }
    }

    public List<HotelService> getServices() {
        return services;
    }

    public void addStaff(HotelStaff staffMember) {
        staff.add(staffMember);
    }

    public void showAllStaff() {
        System.out.println("All staff:");
        for (HotelStaff s : staff) {
            System.out.println(s);
        }
    }

    public List<HotelStaff> getStaffList() {
        return staff;
    }

    public double calculateTotalCharges() {
        double total = 0;
        for (HotelService service : services) {
            total += service.getCost();
        }
        return total;
    }
}
