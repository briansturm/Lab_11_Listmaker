import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    private static ArrayList<String> list = new ArrayList<>();
    private static Scanner in = new Scanner(System.in);

    public static void main(String[] args) {
        boolean done = false;
        String cmd = "";

        do {
            displayList();
            cmd = SafeInput.getRegExString(in,
                    "Menu: [A]dd  [D]elete  [I]nsert  [P]rint  [Q]uit",
                    "[AaDdIiPpQq]");

            switch (cmd.toUpperCase()) {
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
                    printList();
                    break;
                case "Q":
                    done = SafeInput.getYNConfirm(in, "Are you sure you want to quit?");
                    break;
            }
        } while (!done);
    }

    // ==================== YOUR SECTION (DONE) ====================

    private static void displayList() {
        System.out.println("\n++++++++++++++++++++++++++++++++++++++++++++++++");
        if (list.isEmpty()) {
            System.out.println("List is currently empty.");
        } else {
            for (int i = 0; i < list.size(); i++) {
                System.out.printf("%3d: %s%n", i + 1, list.get(i));
            }
        }
        System.out.println("++++++++++++++++++++++++++++++++++++++++++++++++");
    }

    private static void addItem() {
        String item = SafeInput.getNonZeroLenString(in, "Enter item to add");
        list.add(item);
    }

    // ================= PARTNER'S SECTION (TO DO) =================

    private static void deleteItem() {
        // Partner writes code here
    }

    private static void insertItem() {
        // Partner writes code here
    }

    private static void printList() {
        // Partner writes code here
    }
}