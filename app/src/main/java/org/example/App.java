package org.example;
import java.util.ArrayList;
import java.util.Scanner;

public class App {
    private static ArrayList<String> tasks = new ArrayList<>();

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean exit = false;
        while (!exit) {
            System.out.println("1 - Add task to complete");
            System.out.println("2 - View incomplete tasks");
            System.out.println("3 - Remove completed task");
            System.out.println("4 - Quit");
            System.out.print("Select an option with a number:");
            System.out.print(" ");
            int pick = scanner.nextInt();
            scanner.nextLine(); 

            switch (pick) {
                case 1:
                    addTask(scanner);
                    break;
                case 2:
                    viewTasks();
                    break;
                case 3:
                    removeTask(scanner);
                    break;
                case 4:
                    exit = true;
                    removeTask(scanner);
                    break;
                default:
                    System.out.println("Enter Valid Number.");
            }
        }
    }

    public static void addTask(Scanner scanner) {
        System.out.print("Enter task to complete: ");
        String task = scanner.nextLine();
        tasks.add(task);
        System.out.println("Task to be complete added.");
    }

    public static void viewTasks() {
        if (tasks.isEmpty()) {
            System.out.println("No tasks to complete on list...");
        } else {
            System.out.println("Current incomplete tasks:");
            for (int i = 0; i < tasks.size(); i++) {
                System.out.println((i + 1) + " " + tasks.get(i));
            }
            System.out.println(" ");
        }
    }

    public static void removeTask(Scanner scanner) {
        if (tasks.isEmpty()) {
            System.out.println("No available task to do!");
        } else {
            viewTasks();
            System.out.print("Enter the number of the task you completed: ");
            int index = scanner.nextInt();
            if (index > 0 && index <= tasks.size()) {
                System.out.println(tasks.remove(index - 1) + " " + "completed task!");
            } else {
                System.out.println("Enter Valid Number");
            }
        }
    }
}
