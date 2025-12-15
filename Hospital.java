/*Program-1
Create classes Doctor, Nurse, and Technician that implement the Staff interface
Each class should print different work duties.
In main(), store all staff members in an array of Staff and call performDuties() polymorphically */

interface Staff {
    void performDuties();
}

class Doctor implements Staff {
    public void performDuties() {
        System.out.println(" Doctors diagnosis patient and perform treatments ");
    }
}

class Nurse implements Staff {
    public void performDuties() {
        System.out.println(" Nurse assists doctors and take care of patients ");
    }
}

class Technician implements Staff {
    public void performDuties() {
        System.out.println(" Technician operates medical equipments ");
    }
}

public class Hospital {
    public static void main(String[] args) {
        Staff[] StaffMembers ={
            new Doctor(),
            new Nurse(),
            new Technician(),
        };
        for (Staff staff : StaffMembers) {
            staff.performDuties();
        }

    }
}