import org.springframework.http.client.JdkClientHttpRequestFactory; // Allows for client to work with Java based on its communication infrastructure (HTTP).
import am.ik.yfinance4j.YFinance; // Allows access to the yfinance4j library which is the main component that corresponds to live financial data from Yahoo Finance (4j is Java).
import am.ik.yfinance4j.Ticker; // Allows for ticker references to be understood and linked to the official yfinance4j library.
import am.ik.yfinance4j.quote.StockInfo; // Subsidary of the yfinance4k library that allows for more in-depth financial attributes to be referenced.
import org.springframework.web.client.RestClient; // Allows for a client to send reqests to API and read responses from said API.
import java.util.ArrayList; // Importing ArrayList to store ticker data without a constraint on size.
import java.util.List; // List library allows for indexing and accessing properties for Array Lists.
import java.util.Scanner; // Scanner library imported to allow for user input.
import java.math.BigDecimal; // Library imported as a failsafe to .currentPrice() invalid outputs (the aforementioned function outputs BigDecimals).

public class MarketRandomizer { // Main class that holds the financial output algorithm.
    public static void main(String[] args){ // Main method housing algorithm that outputs to terminal.
        RestClient restClient = RestClient.builder() // Client to request API information from yFinance (JSON parsed).
            .requestFactory(new JdkClientHttpRequestFactory()) // Switches client version to modern to prevent connectivity issues. 
            .defaultHeader("User-Agent", "Mozilla/5.0") // Client information sent to server for identification. 
            .build(); // Client object fully constructed for requesting API.

        ArrayList<String> initialTickers = new ArrayList<>(List.of("SARO", "AIR", "LOAR", "DRS", "AVAV", // Array List of randomized tickers that are referenced during Scanner later on.
        "FI", "BR", "VIAV", "LECO", "VMI", "CGNX", "WSO", "DAR", "URI", "GLDD", "ALH", "WLDN"));

        // Random number variables initialized for conditional checks and index referencing of aforementioned array list.
        
        int randomNumberOne = 0; 
        int randomNumberTwo = 0;
        int randomNumberThree = 0;

        Scanner reader = new Scanner(System.in); // Scanner object initialized for user input reference (yes or no, for example).
        
        // Formal UI syntax in terminal for the finance application. 
        
        System.out.println(""); 
        System.out.println("Welcome to Market Randomizer!");
        System.out.println("");
        System.out.println("Please note that this system loops until you prompt 'no' during the next iteration.");
        System.out.println("");
       
       

        while (true){ // While loop that keeps prompting for user input until they select 'no'.
            
            // Continuing terminal UI formality via instructions.
        
            System.out.println("To begin, would you like to see the randomized selection of assets constructed (yes/no)?");
            System.out.println("");
        
            String input = reader.nextLine(); // Waiting to see what the user types in the terminal, which is checked within conditionals later. 
            if (input.equals("no")){ // Conditional statement that checks if the user inputs 'no'.
                break; // Breaks the loop if aforementioned is true. 
            }else if (input.equals("yes")){ // Conditional statement that checks if the user inputs 'yes'.

                // Setting arbitrary index values to 0 (same value) to pass the first conditional below so that unique numbers are assigned. 
            
                randomNumberOne = 0; 
                randomNumberTwo = 0;
                randomNumberThree = 0;

                // Iterates (while true), noting that all aforementioned random numbers are equal to each other; this continues until unique numbers are assigned (prevent same stocks from showing up).

                while (randomNumberOne == randomNumberTwo || randomNumberTwo == randomNumberThree || randomNumberOne == randomNumberThree){
                    randomNumberOne = (int)(Math.random() * initialTickers.size());
                    randomNumberTwo = (int)(Math.random() * initialTickers.size());
                    randomNumberThree = (int)(Math.random() * initialTickers.size());
                }


                YFinance request = new YFinance(restClient); // YFinance object used to collaborate with client to request API information. 
               
                // Ticker objects related to YFinance object referenced to a ticker in the created array list based on random index value (this is later presented in terminal).
               
                Ticker firstStock = request.ticker(initialTickers.get(randomNumberOne));
                Ticker secondStock = request.ticker(initialTickers.get(randomNumberTwo));
                Ticker thirdStock = request.ticker(initialTickers.get(randomNumberThree));

                // This is a representation of formal UI and padded financial information outputted to terminal. 
                
                System.out.println("");
                System.out.println("Processing.");
                System.out.println("Processing..");
                System.out.println("Processing...");
                System.out.println("");

                // Left-aligned columns based on static variables and ticker.longName() lengths (data organized in this manner for clarity).

                System.out.printf("%-12s" + "%-" + firstStock.info().longName().orElse("N/A").length() + "s | %-" + secondStock.info().longName().orElse("N/A").length() + "s | %-" + thirdStock.info().longName().orElse("N/A").length() + "s%n", "Company:", firstStock.info().longName().orElse("N/A"), secondStock.info().longName().orElse("N/A"), thirdStock.info().longName().orElse("N/A"));
                System.out.printf("%-12s" + "%-" + firstStock.info().longName().orElse("N/A").length() + "s | %-" + secondStock.info().longName().orElse("N/A").length() + "s | %-" + thirdStock.info().longName().orElse("N/A").length() + "s%n", "Ticker:",firstStock.symbol(), secondStock.symbol(), thirdStock.symbol());
                System.out.printf("%-12s" + "%-" + firstStock.info().longName().orElse("N/A").length() + "s | %-" + secondStock.info().longName().orElse("N/A").length() + "s | %-" + thirdStock.info().longName().orElse("N/A").length() + "s%n", "Sector:", firstStock.info().sector().orElse("N/A"), secondStock.info().sector().orElse("N/A"), thirdStock.info().sector().orElse("N/A"));
                System.out.printf("%-12s" + "%-" + firstStock.info().longName().orElse("N/A").length() + "s | %-" + secondStock.info().longName().orElse("N/A").length() + "s | %-" + thirdStock.info().longName().orElse("N/A").length() + "s%n", "Industry:", firstStock.info().industry().orElse("N/A"), secondStock.info().industry().orElse("N/A"), thirdStock.info().industry().orElse("N/A"));
                System.out.printf("%-12s" + "%-" + firstStock.info().longName().orElse("N/A").length() + "s | %-" + secondStock.info().longName().orElse("N/A").length() + "s | %-" + thirdStock.info().longName().orElse("N/A").length() + "s%n", "Exchange:", firstStock.info().exchange().orElse("N/A"), secondStock.info().exchange().orElse("N/A"), thirdStock.info().exchange().orElse("N/A"));
                System.out.printf("%-12s" + "%-" + firstStock.info().longName().orElse("N/A").length() + "s | %-" + secondStock.info().longName().orElse("N/A").length() + "s | %-" + thirdStock.info().longName().orElse("N/A").length() + "s%n", "Price:", firstStock.info().currentPrice().orElse(null), secondStock.info().currentPrice().orElse(null), thirdStock.info().currentPrice().orElse(null));
                System.out.printf("%-12s" + "%-" + firstStock.info().longName().orElse("N/A").length() + "s | %-" + secondStock.info().longName().orElse("N/A").length() + "s | %-" + thirdStock.info().longName().orElse("N/A").length() + "s%n", "Cap:", firstStock.info().marketCap().orElse(null), secondStock.info().marketCap().orElse(null), thirdStock.info().marketCap().orElse(null));

                // (A CHART.JS graph accessible in a browser); Creating a bar chart with various configurations and parameters (like set type, fonts colors, titles, etc.); this information is based on selected tickers' current prices and symbols. 

                String comparativeChart = String.format("{type:'bar',data:{labels:['%s','%s','%s'],datasets:[{label:'Ticker Performance (relative to current price ($))',data:[%.2f,%.2f,%.2f], borderColor: ['rgb(0,0,0)','rgb(0,0,0)','rgb(0,0,0)'],borderWidth:3}]}, options: {title: {display: true, text: 'Market Randomizer: Current Price Comparison Graph', fontColor: 'rgb(0,0,0)'}, scales:{xAxes:[{scaleLabel:{display: true, labelString: 'Comparative Tickers', fontColor: 'rgb(0,0,0)'}}], yAxes: [{scaleLabel: {display: true, labelString: 'Current Price ($)', fontColor: 'rgb(0,0,0)'}}]}}}", firstStock.symbol(), secondStock.symbol(), thirdStock.symbol(), firstStock.info().currentPrice().orElse(BigDecimal.ZERO), secondStock.info().currentPrice().orElse(BigDecimal.ZERO), thirdStock.info().currentPrice().orElse(BigDecimal.ZERO));
                
                // Chart above encoded to UTF_8 format to be appended to a link for viability. 
                
                String chartConverted = java.net.URLEncoder.encode(comparativeChart, java.nio.charset.StandardCharsets.UTF_8);
                
                // Adding final graph-based UI, and printing out an appended web link that client pastes in browser to see comparative graph of current prices between arbitrary tickers. 
                
                System.out.println("");
                System.out.println("Generating Graph.");
                System.out.println("Generating Graph..");
                System.out.println("Generating Graph...");
                System.out.println("");
                System.out.println("Please search the link below in a browser to view a comparative chart!");
                System.out.println("");
                System.out.println("https://quickchart.io/chart?c=" + chartConverted);
                System.out.println("");

            }else{

                // UI elements in terminal to notify client of incorrect input. 

                System.out.println("");
                System.out.println("Sorry, that command wasn't recognized, please either input 'yes'/'no'."); // When the loop is broken, a final ending message is provided for clarity.
            }

        }

        // Final UI message printed to terminal to let the client know that the application has ended.

        System.out.println("");
        System.out.println("Thanks for using this application, have a great day!");
        System.out.println("");

        reader.close(); // Scanner object closed, indicating that user input is no long read. 

    }

}