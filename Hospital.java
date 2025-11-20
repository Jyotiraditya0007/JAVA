import java.util.Scanner;
public class PatientBill {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter patient name: ");
        String name = scanner.nextLine();

        System.out.print("Enter patient age: ");
        int age = scanner.nextInt();

        System.out.print("Enter number of days admitted: ");
        int daysAdmitted = scanner.nextInt();

        System.out.print("Enter daily room charge: ");
        double dailyRoomCharge = scanner.nextDouble();

        System.out.print("Enter medication chages: ");
        double medicationCharges = scanner.nextDouble();

        System.out.print("Enter doctor fees: ");
        double doctorFees = scanner.nextDouble();

        double totalBill = (daysAdmitted * dailyRoomCharge) + medicationCharges + doctorFees;

        System.out.priintln("\n---Patient Bill---");
        System.out.priintln("Name: " + name);
        System.out.priintln("\n---Patient Bill---");
        System.out.priintln("\n---Patient Bill---");
        System.out.priintln("\n---Patient Bill---");
        System.out.priintln("\n---Patient Bill---");
        System.out.priintln("\n---Patient Bill---");
        System.out.priintln("\n---Patient Bill---");
        ;






    }
}