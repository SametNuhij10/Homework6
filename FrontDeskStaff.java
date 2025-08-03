package Homework1;

public class FrontDeskStaff extends HotelStaff {

    public FrontDeskStaff(String staffId, String name) {
        super(staffId, name, "Front Desk");
    }

    @Override
    public void performDuties() {
        System.out.println(getName() + "Welcoming guest to the Front Desk and taking care of them");
    }
    public void handleComplaints(String[] complaints) {
        if (complaints == null || complaints.length == 0) {
            System.out.println("No complaints received.");
            return;
        }

        for (String complaint : complaints) {
            if (complaint == null) continue;

            switch (complaint.toLowerCase()) {
                case "wifi":
                    System.out.println("We apologize for the wifi issues. We are working to improve connectivity.");
                    break;
                case "cleanliness":
                    System.out.println("Sorry for the cleanliness problem. We will notify housekeeping immediately.");
                    break;
                case "noise":
                    System.out.println("We understand the noise disturbance. We will address it promptly.");
                    break;
                case "billing":
                    System.out.println("Let me help you with any billing concerns you have.");
                    break;
                case "service":
                    System.out.println("We appreciate your feedback on service and will strive to improve.");
                    break;
                default:
                    System.out.println("Thank you for your feedback about '" + complaint + "'. We will look into it.");
                    break;
            }
        }
    }


    @Override
    public String toString() {
        return "FrontDeskStaff: " + super.toString();
    }

}

