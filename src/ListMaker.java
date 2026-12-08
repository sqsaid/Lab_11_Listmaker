import java.util.ArrayList;
import java.util.Scanner;

public class ListMaker {

    private static ArrayList<String> list = new ArrayList<>();
    private static Scanner console = new Scanner(System.in);

    public static void main(String[] args) {
        String choice;
        boolean done = false;

        do {
            displayList();
            printMenu();

            choice = SafeInput.getRegExString(console,
                    "Enter choice [A, D, I, P, Q]: ",
                    "[AaDdIiPpQq]");
            choice = choice.toUpperCase();

            switch (choice) {
                case "A":
                    addItem();
                    break;
                case "D":
                    deleteItem();
                    break;
                case "I":
                    insertItem();
                    break;
                case "P":
                    displayNumberedList();
                    break;
                case "Q":
                    if (SafeInput.getYNConfirm(console,
                            "Are you sure you want to quit?")) {
                        done = true;
                    }
                    break;
            }
        } while (!done);

        System.out.println("\nGoodbye!");
    }

    private static void printMenu() {
        System.out.println("\n--- Menu Options ---");
        System.out.println("A - Add an item to the list");
        System.out.println("D - Delete an item from the list");
        System.out.println("I - Insert an item into the list");
        System.out.println("P - Print the list");
        System.out.println("Q - Quit the program");
    }

    private static void displayList() {
        System.out.println("\n===== Current List =====");
        if (list.isEmpty()) {
            System.out.println("[List is empty]");
        } else {
            for (String item : list) {
                System.out.println(item);
            }
        }
        System.out.println("========================");
    }

    private static void displayNumberedList() {
        System.out.println("\n===== Numbered List =====");
        if (list.isEmpty()) {
            System.out.println("[List is empty]");
        } else {
            for (int i = 0; i < list.size(); i++) {
                System.out.println(i + " : " + list.get(i));
            }
        }
        System.out.println("==========================");
    }

    private static void addItem() {
        String item = SafeInput.getNonZeroLenString(console,
                "Enter the item to add");
        list.add(item);
        System.out.println("Item added successfully!");
    }

    private static void deleteItem() {
        if (list.isEmpty()) {
            System.out.println("\nList is empty. Nothing to delete.");
            return;
        }

        displayNumberedList();

        int index = SafeInput.getRangedInt(console,
                "Enter the number of the item to delete",
                0, list.size() - 1);

        String removed = list.remove(index);
        System.out.println("Removed: " + removed);
    }

    private static void insertItem() {
        String item = SafeInput.getNonZeroLenString(console,
                "Enter the item to insert");

        int index;
        if (list.isEmpty()) {
            index = 0;
        } else {
            displayNumberedList();
            index = SafeInput.getRangedInt(console,
                    "Enter the position to insert at",
                    0, list.size());
        }

        list.add(index, item);
        System.out.println("Item inserted successfully!");
    }
}