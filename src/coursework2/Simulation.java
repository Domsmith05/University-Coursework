package coursework2;

import java.io.File;
import java.util.Scanner;


public class Simulation {

    public static Arcade initialiseArcade(String arcadeName , File gamesFile , File customerFile){
        Arcade arcade = new Arcade(arcadeName);
        try {
            // load all games
            Scanner gameScanner = new Scanner(gamesFile);
            while(gameScanner.hasNextLine()){
                String line = gameScanner.nextLine();
                if(line.trim().isEmpty()) continue;
                String[] parts = line.split("@");
                if(parts.length < 5) continue;
                String id = parts[0] ;
                String name = parts[1].replace("\"", "");
                String type = parts[2] ;
                try {
                    if(type.equalsIgnoreCase("cabinet")){
                        int price = Integer.parseInt(parts[3]);
                        int minAge = 0 ; 
                        arcade.addGame(new CabinetGame(id, name, minAge, price));
                    }
                    else if(type.equalsIgnoreCase("active")){
                        int price = Integer.parseInt(parts[3]);
                        int minAge = Integer.parseInt(parts[4]);
                        arcade.addGame(new ActiveGame(id, name, minAge, price, 2));
                    }
                    else if(type.equalsIgnoreCase("virtualReality")){
                        int price = Integer.parseInt(parts[3]);
                        int minAge = Integer.parseInt(parts[4]);
                        String vrType = parts[5].toLowerCase();
                        boolean headset = vrType.contains("headset");
                        boolean controller = vrType.contains("controller") || vrType.contains("fullbody");
                        arcade.addGame(new VirtualRealityGame(id, name, minAge, price, headset, controller));
                    }
                } catch (NumberFormatException e){
                    System.out.println("Skipping game due to format problem: " + line);
                }
            }
            gameScanner.close();

            // load all customers
            Scanner customerScanner = new Scanner(customerFile);
            while(customerScanner.hasNextLine()){
                String line = customerScanner.nextLine();
                if(line.trim().isEmpty()) continue;
                String[] parts = line.split("#");
                if(parts.length == 5){
                    String id = parts[0];
                    String name = parts[1];
                    int balance = Integer.parseInt(parts[2]);
                    int age = Integer.parseInt(parts[3]);
                    String discount = parts[4];
                    arcade.addCustomer(new Customer(id, name, age, discount, balance));     
                    System.out.println("customer " + name + id );
                }
                else if(parts.length == 4){
                    String id = parts[0];
                    String name = parts[1];
                    int balance = Integer.parseInt(parts[2]);
                    int age = Integer.parseInt(parts[3]);
                    arcade.addCustomer(new Customer(id, name, age, "NONE", balance));
                }
            }
            customerScanner.close();
            
            // show customers loaded
            System.out.println("Customers loaded:");
            for(Customer c : arcade.customers){
                System.out.println(c.getCustomerId() + " - " + c.getName());
            }
        } catch(Exception e){
            System.out.println("Error while loading files: " + e.getMessage());
        }
        return arcade;
    }

    // this method goes through the transactions file and carries out each command
    public static void simulateFun(Arcade arcade , File transactionFile){
        try {
            Scanner scanner = new Scanner(transactionFile);
            while(scanner.hasNextLine()){
                String line = scanner.nextLine();
                if(line.trim().isEmpty()) continue;
                String[] parts = line.split(",");
                String action = parts[0];
                if(action.equalsIgnoreCase("PLAY")){
                    String customerId = parts[1];
                    String gameId = parts[2];
                    boolean isPeak = parts[3].equalsIgnoreCase("PEAK");
                    arcade.processTransaction(customerId, gameId, isPeak);
                } else if(action.equalsIgnoreCase("ADD_FUNDS")){
                    String customerId = parts[1];
                    int amount = Integer.parseInt(parts[2]);
                    Customer c = arcade.getCustomer(customerId);
                    if(c != null){
                        c.addFunds(amount);
                        System.out.println("Added £" + (amount / 100.0) + " to " + c.getName());
                    } else {
                        System.out.println("ADD_FUNDS failed: customer " + customerId + " not found");
                    }
                } else if(action.equalsIgnoreCase("NEW_CUSTOMER")){
                    if(parts.length == 6){
                        String id = parts[1];
                        String name = parts[2];
                        String discount = parts[3];
                        int balance = Integer.parseInt(parts[4]);
                        int age = Integer.parseInt(parts[5]);
                        arcade.addCustomer(new Customer(id, name, age, discount, balance));
                        System.out.println("New customer added: " + name);
                    }
                    else if(parts.length == 5){
                        String id = parts[1];
                        String name = parts[2];
                        int balance = Integer.parseInt(parts[3]);
                        int age = Integer.parseInt(parts[4]);
                        arcade.addCustomer(new Customer(id, name, age, "NONE", balance));
                        System.out.println("New customer added: " + name);
                    }
                    else {
                        System.out.println("Invalid NEW_CUSTOMER line: " + line);
                    }
                }
            }

            scanner.close();
            System.out.println("\nSimulation complete");
            System.out.println(arcade);

        } catch(Exception e){
            System.out.println("Error during simulation: " + e.getMessage());
        }
    }

    //
    public static void main(String[] args){
        File games = new File("games.txt");
        File customers = new File("customers.txt");
        File transactions = new File("transactions.txt");

        Arcade arcade = initialiseArcade("FunZone", games, customers);
        simulateFun(arcade, transactions);
    }
}