import java.util.Scanner;

public class SafeInput {

    public static String getNonZeroLenString(Scanner pipe, String prompt) {
        String retString = "";
        do {
            System.out.print("\n" + prompt + ": ");
            retString = pipe.nextLine();
        } while (retString.length() == 0);

        return retString;
    }

    public static int getInt(Scanner pipe, String prompt) {
        int retVal = 0;
        boolean isValid = false;
        String trash = "";

        do {
            System.out.print("\n" + prompt + ": ");
            if (pipe.hasNextInt()) {
                retVal = pipe.nextInt();
                pipe.nextLine();
                isValid = true;
            } else {
                trash = pipe.nextLine();
                System.out.print("Error: You must enter a valid input. You entered: " + trash);
            }
        } while (!isValid);

        return retVal;
    }

    public static double getDouble(Scanner pipe, String prompt) {
        double retVal = 0;
        boolean isValid = false;
        String trash = "";

        do {
            System.out.print("\n" + prompt + ": ");
            if (pipe.hasNextDouble()) {
                retVal = pipe.nextDouble();
                pipe.nextLine();
                isValid = true;
            } else {
                trash = pipe.nextLine();
                System.out.print("Error: Must enter a valid double. You entered: " + trash);
            }
        } while (!isValid);

        return retVal;
    }

    public static int getRangedInt(Scanner pipe, String prompt, int low, int high) {
        int retVal = 0;
        boolean isValid = false;
        String trash = "";

        do {
            System.out.print("\n" + prompt + " [" + low + " - " + high + "]: ");
            if (pipe.hasNextInt()) {
                retVal = pipe.nextInt();
                pipe.nextLine();

                if (retVal >= low && retVal <= high) {
                    isValid = true;
                } else {
                    System.out.print("Error: Value is out of range [" + low + " - " + high + "]. You entered: " + retVal);
                }
            } else {
                trash = pipe.nextLine();
                System.out.println("Error: Must enter a valid integer. You entered: " + trash);
            }
        } while (!isValid);

        return retVal;
    }

    public static double getRangedDouble(Scanner pipe, String prompt, double low, double high) {
        double retVal = 0;
        boolean isValid = false;
        String trash = "";

        do {
            System.out.print("\n" + prompt + " [" + low + " - " + high + "]: ");
            if (pipe.hasNextDouble()) {
                retVal = pipe.nextDouble();
                pipe.nextLine();

                if (retVal >= low && retVal <= high) {
                    isValid = true;
                } else {
                    System.out.println("Error: Value is out of range [" + low + " - " + high + "]. You entered: " + retVal);
                }
            } else {
                trash = pipe.nextLine();
                System.out.println("Error: Must enter a valid double. You entered: " + trash);
            }
        } while (!isValid);

        return retVal;
    }

    public static boolean getYNConfirm(Scanner pipe, String prompt) {
        boolean retVal = false;
        boolean isValid = false;
        String response = "";

        do {
            System.out.print("\n" + prompt + " [Y/N]: ");
            response = pipe.nextLine();

            if (response.equalsIgnoreCase("Y")) {
                retVal = true;
                isValid = true;
            } else if (response.equalsIgnoreCase("N")) {
                retVal = false;
                isValid = true;
            } else {
                System.out.println("Error: Must enter [Y/N]. You entered: " + response);
            }
        } while (!isValid);

        return retVal;
    }

    public static String getRegExString(Scanner pipe, String prompt, String regEx) {
        String response = "";
        boolean isValid = false;

        do {
            System.out.print("\n" + prompt + ": ");
            response = pipe.nextLine();

            if (response.matches(regEx)) {
                isValid = true;
            } else {
                System.out.println("Error: Input does not match required pattern. You entered: " + response);
            }
        } while (!isValid);

        return response;
    }

    public static void prettyHeader(String msg) {
        int totalWidth = 60;
        int sideStars = 3;
        int availableSpace = totalWidth - (sideStars * 2); // 54 spaces left
        int msgLength = msg.length();
        int totalPadding = availableSpace - msgLength;
        int leftPadding = totalPadding / 2;
        int rightPadding = totalPadding - leftPadding;

        // Top line of 60 stars
        for (int i = 0; i < totalWidth; i++) {
            System.out.print("*");
        }
        System.out.println();

        // Middle line: *** + spaces + msg + spaces + ***
        System.out.print("***");
        for (int i = 0; i < leftPadding; i++) {
            System.out.print(" ");
        }
        System.out.print(msg);
        for (int i = 0; i < rightPadding; i++) {
            System.out.print(" ");
        }
        System.out.println("***");

        // Bottom line of 60 stars
        for (int i = 0; i < totalWidth; i++) {
            System.out.print("*");
        }
        System.out.println();
    }
}