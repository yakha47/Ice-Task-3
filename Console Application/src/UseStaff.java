import java.util.Scanner;

public class UseStaff {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        //attributes
        int staffNumber;
        String staffLocation;

        System.out.println("Enter your staff number: ");
        staffNumber = scanner.nextInt();

        System.out.println("Enter your location: ");
        staffLocation = scanner.nextLine();

        System.out.println();

        //Create an Object and print report
        StaffHiring staffHiring = new StaffHiring(staffNumber, staffLocation);
        staffHiring.printStaffHiring();

    }
}