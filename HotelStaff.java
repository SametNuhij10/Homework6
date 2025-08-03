package Homework1;

public abstract class HotelStaff {
    private String staffId;
    private String name;
    private String department;
    private int tasksCompleted = 0;

    public HotelStaff(String staffId, String name, String department) {
        this.staffId = staffId;
        this.name = name;
        this.department = department;
    }
    public void completeTask() {
        tasksCompleted++;
    }

    public int getTasksCompleted() {
        return tasksCompleted;
    }
    public String getStaffId() {
        return staffId;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    public void setStaffId(String staffId) {
        this.staffId = staffId;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public abstract void performDuties();

    public void greet() {
        System.out.println("Hello, I am " + name + ", from " + department + ".");
    }

    public void greet(String guestName) {
        System.out.println("Hello, " + guestName + "! I am " + name + ", here to assist you.");
    }
    public int getHighestPriorityTaskIndex(int[] priorities) {
        if (priorities == null || priorities.length == 0) {
            throw new IllegalArgumentException("Everyone must have a prior priority.");
        }

        int minPriority = priorities[0];
        int minIndex = 0;

        for (int i = 1; i < priorities.length; i++) {
            if (priorities[i] < minPriority) {
                minPriority = priorities[i];
                minIndex = i;
            }
        }

        return minIndex;
    }
    @Override
    public String toString() {
        return "Staff ID: " + staffId + ", Name: " + name + ", Department: " + department;
    }
}
