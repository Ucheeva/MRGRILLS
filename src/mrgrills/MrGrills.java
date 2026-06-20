package mrgrills;

import java.util.ArrayList;
import java.util.Scanner;

public class MrGrills {

    static final String[] MENU_ITEMS  = {"Noodles", "Bread and Egg", "Shawarma", "Suya", "Chips", "Drinks"};
    static final int[]    MENU_PRICES = {1500, 1000, 3500, 500, 2000, 500};

    static Scanner scanner      = new Scanner(System.in);
    static String  customerName = "";
    static int     walletBalance = 0;

    static ArrayList<int[]> cart = new ArrayList<>();

    public static void main(String[] args) {
        printBanner();
        welcomeScreen();
        walletVerification();

        boolean continueOrdering = true;
        while (continueOrdering) {
            cart.clear();
            boolean exited = buildOrder();

            if (exited) {
                // User chose Exit from the menu
                System.out.println("\n+------------------------------------------+");
                System.out.println("|  No order placed.                        |");
                System.out.println("|  Thank you for visiting MR GRILLS.       |");
                System.out.println("|  Have a wonderful day!                   |");
                System.out.println("+------------------------------------------+\n");
                scanner.close();
                return;
            }

            processPayment();
            confirmOrder();
            continueOrdering = askForAnotherOrder();
        }

        System.out.println("\n+------------------------------------------+");
        System.out.println("|  Thank you for choosing MR GRILLS.       |");
        System.out.println("|  Have a wonderful day!                   |");
        System.out.println("+------------------------------------------+\n");

        scanner.close();
    }

    // ── BANNER ────────────────────────────────────────────────────────────────
    static void printBanner() {
        System.out.println();
        System.out.println("+------------------------------------------+");
        System.out.println("|                                          |");
        System.out.println("|      *** WELCOME TO MR GRILLS ***       |");
        System.out.println("|                                          |");
        System.out.println("+------------------------------------------+");
        System.out.println();
    }

    // ── WELCOME ───────────────────────────────────────────────────────────────
    static void welcomeScreen() {
        System.out.print("Please enter your name: ");
        customerName = scanner.nextLine().trim();
        while (customerName.isEmpty()) {
            System.out.print("Name cannot be empty. Please enter your name: ");
            customerName = scanner.nextLine().trim();
        }
        System.out.println("\nWelcome, " + customerName + "! We're delighted to have you at MR GRILLS.\n");
    }

    // ── WALLET VERIFICATION ───────────────────────────────────────────────────
    static void walletVerification() {
        System.out.println("------------------------------------------");
        System.out.println(" WALLET");
        System.out.println("------------------------------------------");
        System.out.printf(" Current Wallet Balance: N%,d%n%n", walletBalance);

        if (walletBalance == 0) {
            System.out.println(" Your wallet balance is empty.");
            System.out.println(" Please fund your wallet to continue.\n");
            depositFunds();
        }
    }

    // ── DEPOSIT ───────────────────────────────────────────────────────────────
    static void depositFunds() {
        int amount = 0;
        while (amount <= 0) {
            System.out.print(" Enter the amount you would like to deposit: N");
            String input = scanner.nextLine().trim();
            try {
                amount = Integer.parseInt(input.replaceAll(",", ""));
                if (amount <= 0) System.out.println(" Amount must be greater than N0. Try again.\n");
            } catch (NumberFormatException e) {
                System.out.println(" Invalid amount. Please enter a valid number.\n");
                amount = 0;
            }
        }
        walletBalance += amount;
        System.out.println("\n [OK] Wallet funded successfully!");
        System.out.printf(" Current Wallet Balance: N%,d%n%n", walletBalance);
    }

    // ── PRINT MENU ────────────────────────────────────────────────────────────
    static void printMenu() {
        System.out.println("==========================================");
        System.out.println("                MENU                      ");
        System.out.println("==========================================");
        System.out.printf("  %-4s %-20s %s%n", "No.", "Item", "Price");
        System.out.println("  ----------------------------------------");
        for (int i = 0; i < MENU_ITEMS.length; i++) {
            System.out.printf("  %-4d %-20s N%,d%n", (i + 1), MENU_ITEMS[i], MENU_PRICES[i]);
        }
        System.out.println("  ----------------------------------------");
        System.out.println("  [Okay]  - Done adding, proceed to pay");
        System.out.println("  [Exit]  - Cancel and leave");
        System.out.println("==========================================");
        System.out.printf(" Wallet Balance: N%,d%n", walletBalance);
        System.out.println("==========================================\n");
    }

    // ── PRINT CART ────────────────────────────────────────────────────────────
    static void printCart() {
        if (cart.isEmpty()) return;
        System.out.println("  ---- Current Cart ----");
        int subtotal = 0;
        for (int[] entry : cart) {
            int cost = MENU_PRICES[entry[0]] * entry[1];
            subtotal += cost;
            System.out.printf("  %s x%d  =  N%,d%n", MENU_ITEMS[entry[0]], entry[1], cost);
        }
        System.out.printf("  Subtotal: N%,d%n", subtotal);
        System.out.println("  ----------------------\n");
    }

    // ── BUILD ORDER — returns true if user typed Exit ─────────────────────────
    static boolean buildOrder() {
        System.out.println(" What would you like to order today?");
        System.out.println(" Enter an item number, type 'Okay' when done, or 'Exit' to cancel.\n");

        while (true) {
            printMenu();
            if (!cart.isEmpty()) printCart();

            System.out.print(" Your choice: ");
            String input = scanner.nextLine().trim();

            // ── EXIT ──────────────────────────────────────────────────────────
            if (input.equalsIgnoreCase("exit")) {
                System.out.println("\n Order cancelled.");
                return true;   // signal: user exited
            }

            // ── OKAY ──────────────────────────────────────────────────────────
            if (input.equalsIgnoreCase("okay") || input.equalsIgnoreCase("ok")) {
                if (cart.isEmpty()) {
                    System.out.println("\n Your cart is empty! Add at least one item or type 'Exit' to leave.\n");
                    continue;
                }
                break;
            }

            // ── ITEM NUMBER ───────────────────────────────────────────────────
            int itemIndex;
            try {
                itemIndex = Integer.parseInt(input) - 1;
                if (itemIndex < 0 || itemIndex >= MENU_ITEMS.length) {
                    System.out.println(" Invalid choice. Enter a number 1-" + MENU_ITEMS.length + ", 'Okay', or 'Exit'.\n");
                    continue;
                }
            } catch (NumberFormatException e) {
                System.out.println(" Invalid input. Enter a number 1-" + MENU_ITEMS.length + ", 'Okay', or 'Exit'.\n");
                continue;
            }

            // ── QUANTITY ──────────────────────────────────────────────────────
            int quantity = 0;
            while (quantity <= 0) {
                System.out.printf(" How many '%s' would you like? ", MENU_ITEMS[itemIndex]);
                String qInput = scanner.nextLine().trim();
                try {
                    quantity = Integer.parseInt(qInput);
                    if (quantity <= 0) System.out.println(" Quantity must be at least 1.\n");
                } catch (NumberFormatException e) {
                    System.out.println(" Invalid input. Please enter a number.\n");
                    quantity = 0;
                }
            }

            cart.add(new int[]{itemIndex, quantity});
            System.out.printf("%n [Added] %s x%d (N%,d) added to your cart!%n%n",
                    MENU_ITEMS[itemIndex], quantity, MENU_PRICES[itemIndex] * quantity);
        }

        // ── ORDER SUMMARY ─────────────────────────────────────────────────────
        System.out.println("\n==========================================");
        System.out.println(" ORDER SUMMARY");
        System.out.println("==========================================");
        int grandTotal = 0;
        for (int[] entry : cart) {
            int cost = MENU_PRICES[entry[0]] * entry[1];
            grandTotal += cost;
            System.out.printf("  %-20s x%-3d  N%,d%n", MENU_ITEMS[entry[0]], entry[1], cost);
        }
        System.out.println("  ----------------------------------------");
        System.out.printf("  TOTAL:                      N%,d%n", grandTotal);
        System.out.println("==========================================\n");

        return false;  // normal flow
    }

    // ── PAYMENT ───────────────────────────────────────────────────────────────
    static void processPayment() {
        int orderTotal = 0;
        for (int[] entry : cart) orderTotal += MENU_PRICES[entry[0]] * entry[1];

        while (walletBalance < orderTotal) {
            System.out.println(" [!] Insufficient Wallet Balance.");
            System.out.printf(" Your order total is N%,d, but your wallet balance is N%,d.%n%n", orderTotal, walletBalance);
            System.out.print(" Please enter an amount to fund your wallet: N");
            String input = scanner.nextLine().trim();
            try {
                int deposit = Integer.parseInt(input.replaceAll(",", ""));
                if (deposit > 0) {
                    walletBalance += deposit;
                    System.out.println("\n [OK] Wallet funded successfully!");
                    System.out.printf(" Current Wallet Balance: N%,d%n%n", walletBalance);
                } else {
                    System.out.println(" Amount must be greater than N0.\n");
                }
            } catch (NumberFormatException e) {
                System.out.println(" Invalid amount. Try again.\n");
            }
        }

        walletBalance -= orderTotal;
        System.out.println("==========================================");
        System.out.println(" [OK] Payment Successful!");
        System.out.printf(" Order Total:              N%,d%n", orderTotal);
        System.out.printf(" Remaining Wallet Balance: N%,d%n", walletBalance);
        System.out.println("==========================================\n");
    }

    // ── ORDER CONFIRMATION ────────────────────────────────────────────────────
    static void confirmOrder() {
        System.out.println("+------------------------------------------+");
        System.out.printf("|  Thank you, %-28s|%n", customerName + "!");
        System.out.println("|  Your order is being prepared and will   |");
        System.out.println("|  be ready in a few minutes.              |");
        System.out.println("|  Thank you for patronizing MR GRILLS.   |");
        System.out.println("+------------------------------------------+\n");
    }

    // ── ANOTHER ORDER? ────────────────────────────────────────────────────────
    static boolean askForAnotherOrder() {
        while (true) {
            System.out.print(" Would you like to place another order? (Yes/No): ");
            String answer = scanner.nextLine().trim().toLowerCase();
            if (answer.equals("yes") || answer.equals("y")) { System.out.println(); return true; }
            else if (answer.equals("no") || answer.equals("n")) return false;
            else System.out.println(" Please enter Yes or No.\n");
        }
    }
}
