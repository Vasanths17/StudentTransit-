// MainApp.java
// ...implement main application logic here...
import java.util.*;
import java.util.stream.Collectors;

public class MainApp {
    private static final Scanner sc = new Scanner(System.in);
    private static final StudentDAO dao = new StudentDAO();

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n--- College Bus Boarding Finder ---");
            System.out.println("1) Add Student");
            System.out.println("2) Search by Boarding Point");
            System.out.println("3) List All Boarding Points");
            System.out.println("4) Exit");
            System.out.print("Choose: ");
            String ch = sc.nextLine().trim();

            switch (ch) {
                case "1": addStudentFlow(); break;
                case "2": searchFlow(); break;
                case "3": listPointsFlow(); break;
                case "4":
                    System.out.println("Bye!");
                    sc.close();
                    return;
                default: System.out.println("Invalid choice.");
            }
        }
    }

    private static void addStudentFlow() {
        System.out.print("Name: ");
        String name = sc.nextLine().trim();
        System.out.print("Boarding point (area): ");
        String point = sc.nextLine().trim();
        System.out.print("Route number: ");
        String route = sc.nextLine().trim();
        System.out.print("Bus timing (e.g., 07:30 AM or 07:30): ");
        String timing = sc.nextLine().trim();

        Student s = new Student(name, point, route, timing);
        dao.addStudent(s);
    }

    private static void searchFlow() {
        System.out.print("Enter boarding point to search: ");
        String point = sc.nextLine().trim();
        List<Student> students = dao.searchByBoardingPoint(point);

        if (students.isEmpty()) {
            System.out.println("No records found for: " + point);
            return;
        }

        // Group by route + timing
        Map<String, List<Student>> grouped = students.stream()
            .collect(Collectors.groupingBy(s -> s.getRouteNumber() + " | " + s.getBusTiming()));

        System.out.println("\nBoarding Point: " + point);
        for (String rt : grouped.keySet()) {
            System.out.println("Route & Timing: " + rt);
            System.out.println("Students:");
            grouped.get(rt).forEach(s -> System.out.println(" - " + s.getName() + " (ID: " + s.getStudentId() + ")"));
            System.out.println("--------------------");
        }
    }

    private static void listPointsFlow() {
        List<String> points = dao.getAllBoardingPoints();
        if (points.isEmpty()) {
            System.out.println("No boarding points yet.");
            return;
        }
        System.out.println("Boarding points:");
        points.forEach(p -> System.out.println(" - " + p));
    }
}
