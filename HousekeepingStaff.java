package Homework1;

public class HousekeepingStaff extends HotelStaff {

    public HousekeepingStaff(String staffId, String name) {
        super(staffId, name, "Housekeeping");
    }

    @Override
    public void performDuties() {
        System.out.println(getName() + " Making sure everything is clean");
    }
    public static int countRoomsNeedingCleaning(char[] statuses) {
        if (statuses == null) {
            return 0;
        }

        int count = 0;
        for (char status : statuses) {
            if (status == 'D' || status == 'd') {
                count++;
            }
        }
        return count;
    }

    @Override
    public String toString() {
        return "HousekeepingStaff: " + super.toString();
    }
}