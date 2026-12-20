import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class StockTradingPlatform {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Simulated market prices (not real-time stock prices).
        Map<String, Double> market = new HashMap<>();
        market.put("ABC", 120.0);
        market.put("XYZ", 250.0);
        market.put("PQR", 80.0);

        Map<String, Integer> portfolio = new HashMap<>();
        double cash = 10000.0;

        while (true) {
            System.out.println("\n=== STOCK TRADING PLATFORM (SIMULATION) ===");
            System.out.printf("Available cash: Rs. %.2f%n", cash);
            System.out.println("1. View market");
            System.out.println("2. Buy shares");
            System.out.println("3. Sell shares");
            System.out.println("4. View portfolio");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");

            int choice;
            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a number from 1 to 5.");
                continue;
            }

            if (choice == 1) {
                System.out.println("\n--- MARKET PRICES ---");
                for (Map.Entry<String, Double> item : market.entrySet()) {
                    System.out.printf("%s : Rs. %.2f per share%n", item.getKey(), item.getValue());
                }
            } else if (choice == 2 || choice == 3) {
                System.out.print("Enter stock symbol (ABC, XYZ, or PQR): ");
                String symbol = sc.nextLine().trim().toUpperCase();

                if (!market.containsKey(symbol)) {
                    System.out.println("Stock symbol not found.");
                    continue;
                }

                System.out.print("Enter number of shares: ");
                int quantity;
                try {
                    quantity = Integer.parseInt(sc.nextLine());
                    if (quantity <= 0) {
                        System.out.println("Quantity must be greater than zero.");
                        continue;
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Please enter a valid whole number.");
                    continue;
                }

                double price = market.get(symbol);
                double amount = price * quantity;
                int owned = portfolio.getOrDefault(symbol, 0);

                if (choice == 2) {
                    if (amount > cash) {
                        System.out.println("Not enough cash for this purchase.");
                    } else {
                        cash -= amount;
                        portfolio.put(symbol, owned + quantity);
                        System.out.printf("Bought %d shares of %s for Rs. %.2f%n", quantity, symbol, amount);
                    }
                } else {
                    if (quantity > owned) {
                        System.out.println("You do not own enough shares to sell.");
                    } else {
                        cash += amount;
                        int remaining = owned - quantity;
                        if (remaining == 0) portfolio.remove(symbol);
                        else portfolio.put(symbol, remaining);
                        System.out.printf("Sold %d shares of %s for Rs. %.2f%n", quantity, symbol, amount);
                    }
                }
            } else if (choice == 4) {
                System.out.println("\n--- YOUR PORTFOLIO ---");
                if (portfolio.isEmpty()) {
                    System.out.println("You do not own any shares yet.");
                } else {
                    double portfolioValue = 0;
                    for (Map.Entry<String, Integer> item : portfolio.entrySet()) {
                        double value = market.get(item.getKey()) * item.getValue();
                        portfolioValue += value;
                        System.out.printf("%s | Shares: %d | Current value: Rs. %.2f%n",
                                item.getKey(), item.getValue(), value);
                    }
                    System.out.printf("Total stock value: Rs. %.2f%n", portfolioValue);
                }
                System.out.printf("Available cash: Rs. %.2f%n", cash);
            } else if (choice == 5) {
                System.out.println("Thank you for using the simulated trading platform.");
                break;
            } else {
                System.out.println("Invalid option. Please choose from 1 to 5.");
            }
        }
        sc.close();
    }
}
