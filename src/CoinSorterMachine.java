import java.io.File;
import java.text.DecimalFormat;
import java.util.*;

/**
 * Coin Sorter Machine, counts coins from a txt file and prints a deposit summary
 * @author Kayla Cao
 * @version 04.01.2026
 */
public class CoinSorterMachine {
    private HashMap<Integer, Coin> coinTypes;
    private HashMap<Coin, Integer> coinCounts;

    /**
     * Initializes coinTypes and coinCounts HashMaps
     */
    public CoinSorterMachine() {
        coinTypes = new HashMap<>();
        coinTypes.put(1, new Penny());
        coinTypes.put(5, new Nickel());
        coinTypes.put(10, new Dime());
        coinTypes.put(25, new Quarter());
        coinTypes.put(50, new HalfDollar());
        coinTypes.put(100, new Dollar());

        coinCounts = new HashMap<>();
        for (Coin c : coinTypes.values())
            coinCounts.put(c, 0);
    }

    /**
     * Uses two Scanner objects and prompts the user for a file name
     * and imports data from that file. Handles bad inputs and data. Calls printDepositSummary
     */
    public void depositCoins() {
        Scanner fileIn;
        Scanner in;
        int coin;
        while (true) {
            try {
                System.out.print("Enter the name of the data file for coin deposit or 0 to quit: ");
                fileIn = new Scanner(System.in);
                String fileName = fileIn.nextLine();

                if (fileName.equals("0")) {
                    System.out.println("Goodbye!");
                    fileIn.close();
                    break;
                }
                for (Coin c : coinTypes.values())
                    coinCounts.replace(c, 0);

                in = new Scanner(new File(fileName));
                System.out.println("Depositing coins...");
                while (in.hasNextLine()) {
                    coin = in.nextInt();
                    if (coinTypes.get(coin) != null)
                        coinCounts.merge(coinTypes.get(coin), 1, Integer::sum); //increases coin count of that type by 1
                    else
                        System.out.println("Coin value " + coin + " not recognized");
                }
                in.close();
                printDepositSummary();

            } catch (Exception e) {
                System.out.println("There was an error: " + e);
            }
        }
    }

        /**
         * Prints deposit summary with the number of each type of coin, the total
         * value of each type of coin, and the total deposit amount using DecimalFormat
         */
        public void printDepositSummary () {
            System.out.println("Summary of deposit: ");
            DecimalFormat df = new DecimalFormat("$0.00");
            double totalValue = 0;
            ArrayList<Coin> coins = new ArrayList<>(coinCounts.keySet());
            Collections.sort(coins);

            for (Coin c : coins) {
                System.out.print(coinCounts.get(c) + " ");
                System.out.print(c.getPluralName() + " ");
                System.out.println(df.format(coinCounts.get(c)*c.getValue()));
                totalValue += coinCounts.get(c)*c.getValue();
            }
            System.out.println("TOTAL DEPOSIT: " + df.format(totalValue));
        }

    /**
     * main method for CoinSorterMachine
     * @param args command line arguments, if needed
     */
    public static void main (String[]args){
            CoinSorterMachine app = new CoinSorterMachine();
            app.depositCoins();
        }
}
