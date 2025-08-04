public class StaffHiring extends Staff {

    public StaffHiring(int staffNumber, String staffLocation) {
        super(staffNumber, staffLocation);
    }

    @Override
    public String getHiringProcess() {
        if (staffNumber < 20) {
            return "Yes";
        } else {
            return "No";
        }
    }
        public String printStaffHiring() {
            System.out.println("STAFF HIRING REPORT\n");
            System.out.println("*********************");

            System.out.println("Staff Number: " + getStaffNumber());
            System.out.println("Staff Location: " + getStaffLocation());
            System.out.println("Hire Staff: " + getHiringProcess());
            getHiringProcess();
            return getStaffNumber() + getStaffLocation() +getHiringProcess();
        }

}
