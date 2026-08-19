import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

class Stock {
    String symbol;
    double price;

    public Stock(String symbol, double price) {
        this.symbol = symbol;
        this.price = price;
    }
}

class Portfolio {
    private double cashBalance;
    private Map<String, Integer> holdings = new HashMap<>();

    public Portfolio(double initialBalance) {
        this.cashBalance = initialBalance;
    }

    public void buyStock(Stock stock, int quantity) {
        double cost = stock.price * quantity;
        if (cashBalance >= cost) {
            cashBalance -= cost;
            holdings.put(stock.symbol, holdings.getOrDefault(stock.symbol, 0) + quantity);
            System.out.println("Successfully bought " + quantity + " shares of " + stock.symbol);
        } else {
            System.out.println("Insufficient cash balance!");
        }
    }

    public void sellStock(Stock stock, int quantity) {
        int currentHoldings = holdings.getOrDefault(stock.symbol, 0);
        if (currentHoldings >= quantity) {
            cashBalance += stock.price * quantity;
            holdings.put(stock.symbol, currentHoldings - quantity);
            System.out.println("Successfully sold " + quantity + " shares of " + stock.symbol);
        } else {
            System.out.println("You do not own enough shares to sell!");
        }
    }

    public void displayPortfolio(Map<String, Stock> market) {
        System.out.println("\n--- PORTFOLIO SUMMARY ---");
        System.out.printf("Available Cash: $%.2f\n", cashBalance);
        System.out.println("Holdings:");
        double totalValue = cashBalance;
        for (Map.Entry<String, Integer> entry : holdings.entrySet()) {
            if (entry.getValue() > 0) {
                Stock stock = market.get(entry.getKey());
                double value = entry.getValue() * stock.price;
                totalValue += value;
                System.out.printf("- %s: %d shares | Current Value: $%.2f\n", entry.getKey(), entry.getValue(), value);
            }
        }
        System.out.printf("Total Portfolio Net Worth: $%.2f\n", totalValue);
    }
}

public class StockTradingPlatform {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Map<String, Stock> market = new HashMap<>();
        market.put("AAPL", new Stock("AAPL", 180.0));
        market.put("GOOGL", new Stock("GOOGL", 140.0));
        market.put("TSLA", new Stock("TSLA", 210.0));

        Portfolio portfolio = new Portfolio(10000.0); // Initial Virtual Cash $10,000

        while (true) {
            System.out.println("\n=== STOCK TRADING PLATFORM ===");
            System.out.println("1. View Market Data");
            System.out.println("2. Buy Stock");
            System.out.println("3. Sell Stock");
            System.out.println("4. View Portfolio");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");

            int choice = scanner.nextInt();
            if (choice == 5) break;

            switch (choice) {
                case 1:
                    System.out.println("\n--- MARKET DATA ---");
                    for (Stock s : market.values()) {
                        System.out.printf("Ticker: %-5s | Current Price: $%.2f\n", s.symbol, s.price);
                    }
                    break;
                case 2:
                    System.out.print("Enter Stock Ticker (AAPL/GOOGL/TSLA): ");
                    String buyTicker = scanner.next().toUpperCase();
                    if (market.containsKey(buyTicker)) {
                        System.out.print("Enter Quantity: ");
                        int qty = scanner.nextInt();
                        portfolio.buyStock(market.get(buyTicker), qty);
                    } else {
                        System.out.println("Invalid Stock Ticker!");
                    }
                    break;
                case 3:
                    System.out.print("Enter Stock Ticker (AAPL/GOOGL/TSLA): ");
                    String sellTicker = scanner.next().toUpperCase();
                    if (market.containsKey(sellTicker)) {
                        System.out.print("Enter Quantity: ");
                        int qty = scanner.nextInt();
                        portfolio.sellStock(market.get(sellTicker), qty);
                    } else {
                        System.out.println("Invalid Stock Ticker!");
                    }
                    break;
                case 4:
                    portfolio.displayPortfolio(market);
                    break;
                default:
                    System.out.println("Invalid Option! Choose between 1 and 5.");
            }
        }
        System.out.println("Exiting Stock Trading Platform. Goodbye!");
        scanner.close();
    }
}