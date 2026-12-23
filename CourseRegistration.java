import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class CourseRegistration {

    static Scanner sc = new Scanner(System.in);

    // ===== COURSE DATABASE: code, title, description, capacity, schedule =====
    static String[] codes = {"CS101", "CS102", "CS103", "CS104"};
    static String[] titles = {"Java Programming", "Data Structures", "Database Systems", "Web Development"};
    static String[] descriptions = {"Learn Java basics and OOP", "Lists, stacks and queues", "SQL and database design", "HTML, CSS and JavaScript"};
    static String[] schedules = {"Mon & Wed 10 AM", "Tue & Thu 11 AM", "Fri 2 PM", "Mon & Thu 3 PM"};
    static int[] capacity = {2, 3, 2, 3};
    static int[] enrolled = {0, 0, 0, 0};

    // ===== STUDENT DATABASE: ID, name, registered courses =====
    static HashMap<String, String> studentNames = new HashMap<>();
    static HashMap<String, ArrayList<String>> studentCourses = new HashMap<>();

    // Finds a course by its code (returns -1 if not found)
    static int findCourse(String code) {
        for (int i = 0; i < codes.length; i++) {
            if (codes[i].equalsIgnoreCase(code)) {
                return i;
            }
        }
        return -1;
    }

    // COURSE LISTING: details and available slots
    static void listCourses() {
        System.out.println("\n===== AVAILABLE COURSES =====");
        for (int i = 0; i < codes.length; i++) {
            System.out.println("Code        : " + codes[i]);
            System.out.println("Title       : " + titles[i]);
            System.out.println("Description : " + descriptions[i]);
            System.out.println("Schedule    : " + schedules[i]);
            System.out.println("Slots left  : " + (capacity[i] - enrolled[i]) + " of " + capacity[i]);
            System.out.println("-----------------------------");
        }
    }

    // STUDENT REGISTRATION
    static void registerCourse(String id) {
        System.out.print("Enter course code to register: ");
        int i = findCourse(sc.nextLine().trim());
        ArrayList<String> mine = studentCourses.get(id);

        if (i == -1) {
            System.out.println("Course not found.");
        } else if (mine.contains(codes[i])) {
            System.out.println("You are already registered for " + titles[i] + ".");
        } else if (enrolled[i] >= capacity[i]) {
            System.out.println("Sorry, " + titles[i] + " is full.");
        } else {
            mine.add(codes[i]);
            enrolled[i]++;
            System.out.println("Registered successfully for " + titles[i] + ".");
        }
    }

    // COURSE REMOVAL
    static void dropCourse(String id) {
        System.out.print("Enter course code to drop: ");
        int i = findCourse(sc.nextLine().trim());
        ArrayList<String> mine = studentCourses.get(id);

        if (i == -1) {
            System.out.println("Course not found.");
        } else if (!mine.contains(codes[i])) {
            System.out.println("You are not registered for " + titles[i] + ".");
        } else {
            mine.remove(codes[i]);
            enrolled[i]--;
            System.out.println("Dropped " + titles[i] + ".");
        }
    }

    static void showMyCourses(String id) {
        ArrayList<String> mine = studentCourses.get(id);
        System.out.println("\n--- " + studentNames.get(id) + " (ID: " + id + ") ---");
        if (mine.isEmpty()) {
            System.out.println("No courses registered yet.");
        }
        for (String code : mine) {
            int i = findCourse(code);
            System.out.println(codes[i] + " - " + titles[i] + " (" + schedules[i] + ")");
        }
    }

    // Student login: creates a new student if the ID is new
    static String login() {
        String id = "";
        while (id.isEmpty()) {
            System.out.print("\nEnter Student ID: ");
            id = sc.nextLine().trim();
        }
        if (!studentNames.containsKey(id)) {
            String name = "";
            while (name.isEmpty()) {
                System.out.print("New student. Enter your name: ");
                name = sc.nextLine().trim();
            }
            studentNames.put(id, name);
            studentCourses.put(id, new ArrayList<String>());
        }
        System.out.println("Welcome, " + studentNames.get(id) + "!");
        return id;
    }

    public static void main(String[] args) {
        System.out.println("===== STUDENT COURSE REGISTRATION SYSTEM =====");
        boolean running = true;

        while (running) {
            String id = login();
            String choice = "";

            while (!choice.equals("5") && !choice.equals("6")) {
                System.out.println("\n===== MENU =====");
                System.out.println("1. View Available Courses");
                System.out.println("2. Register for a Course");
                System.out.println("3. Drop a Course");
                System.out.println("4. View My Courses");
                System.out.println("5. Change Student");
                System.out.println("6. Exit");
                System.out.print("Choose: ");
                choice = sc.nextLine().trim();

                if (choice.equals("1")) {
                    listCourses();
                } else if (choice.equals("2")) {
                    registerCourse(id);
                } else if (choice.equals("3")) {
                    dropCourse(id);
                } else if (choice.equals("4")) {
                    showMyCourses(id);
                } else if (choice.equals("5")) {
                    System.out.println("Logging out...");
                } else if (choice.equals("6")) {
                    System.out.println("Thank you! Goodbye.");
                } else {
                    System.out.println("Wrong choice. Choose 1 to 6.");
                }
            }

            if (choice.equals("6")) {
                running = false;
            }
        }
    }
}