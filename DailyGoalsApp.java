import java.util.*;
import java.time.*;

public class DailyGoalsApp {
    private static Scanner sc = new Scanner(System.in);
    private static ArrayList<String> goals = new ArrayList<>();
    private static ArrayList<Boolean> goalStatus = new ArrayList<>();

    public static void main(String[] args) {
        showWelcomeMessage();
        boolean running = true;

        while (running) {
            showMenu();
            int choice = sc.nextInt();
            sc.nextLine(); 

            switch (choice) {
                case 1: addGoal(); break;
                case 2: showGoals(); break;
                case 3: markGoalCompleted(); break;
                case 4: running = false; System.out.println("Goodbye!"); break;
                default: System.out.println("Invalid choice, try again.");
            }
        }
    }

    private static void showWelcomeMessage() {
        LocalDate today = LocalDate.now();
        LocalTime time = LocalTime.now();
        System.out.println("==================================");
        System.out.println(" Welcome to Daily Goals App ");
        System.out.println(" Date: " + today + " | Time: " + time);
        System.out.println("==================================");
    }

    private static void showMenu() {
        System.out.println("\nChoose an option:");
        System.out.println("1. Add a new goal");
        System.out.println("2. View today’s goals");
        System.out.println("3. Mark a goal as completed");
        System.out.println("4. Exit");
        System.out.print("Enter choice: ");
    }

    private static void addGoal() {
        System.out.print("Enter your goal: ");
        String goal = sc.nextLine();
        goals.add(goal);
        goalStatus.add(false); 
        System.out.println("Goal added!");
    }

    private static void showGoals() {
        if (goals.isEmpty()) {
            System.out.println("No goals set for today.");
            return;
        }
        System.out.println("\nToday's Goals:");
        for (int i = 0; i < goals.size(); i++) {
            String status = goalStatus.get(i) ? "✓ Completed" : "Pending";
            System.out.println((i+1) + ". " + goals.get(i) + " [" + status + "]");
        }
    }

    private static void markGoalCompleted() {
        showGoals();
        if (goals.isEmpty()) return;
        
        System.out.print("Enter goal number to mark as completed: ");
        int num = sc.nextInt();
        sc.nextLine();
        
        if (num > 0 && num <= goals.size()) {
            goalStatus.set(num - 1, true);
            System.out.println("Goal marked as completed!");
        } else {
            System.out.println("Invalid goal number.");
        }
    }
}
