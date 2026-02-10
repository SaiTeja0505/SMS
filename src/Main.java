import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        StudentService service = new StudentService();

        while (true) {
            System.out.println("\n--- Student Management System ---");
            System.out.println("1. Add Full-Time Student");
            System.out.println("2. Add Part-Time Student");
            System.out.println("3. Remove Student");
            System.out.println("4. View Student");
            System.out.println("5. View All Students");
            System.out.println("6. Sort by ID");
            System.out.println("7. Sort by First Name");
            System.out.println("8. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1 -> {
                    System.out.print("ID: ");
                    int id = sc.nextInt();
                    System.out.print("First Name: ");
                    String fn = sc.next();
                    System.out.print("Last Name: ");
                    String ln = sc.next();
                    System.out.print("Annual Fee: ");
                    double fee = sc.nextDouble();
                    service.addStudent(new FullTimeStudent(id, fn, ln, fee));
                }

                case 2 -> {
                    System.out.print("ID: ");
                    int id = sc.nextInt();
                    System.out.print("First Name: ");
                    String fn = sc.next();
                    System.out.print("Last Name: ");
                    String ln = sc.next();
                    System.out.print("Hours: ");
                    int hrs = sc.nextInt();
                    System.out.print("Rate per Hour: ");
                    double rate = sc.nextDouble();
                    service.addStudent(new PartTimeStudent(id, fn, ln, hrs, rate));
                }

                case 3 -> {
                    System.out.print("Enter ID: ");
                    service.removeStudent(sc.nextInt());
                }

                case 4 -> {
                    System.out.print("Enter ID: ");
                    service.viewStudent(sc.nextInt());
                }

                case 5 -> service.viewAllStudents();
                case 6 -> service.sortById();
                case 7 -> service.sortByFirstName();

                case 8 -> {
                    sc.close();
                    System.exit(0);
                }

                default -> System.out.println("Invalid Choice");
            }
        }
    }
}
