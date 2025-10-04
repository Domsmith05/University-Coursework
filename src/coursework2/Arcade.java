package coursework2;

import java.util.ArrayList;


public class Arcade {

    private String name;
    private int revenue; 
    public ArrayList<Customer> customers; 
    private ArrayList<Object> games; 

    // constructor to set the name of the arcade
    public Arcade(String name){
        this.name = name;
        this.revenue = 0;
        customers = new ArrayList<>();
        games = new ArrayList<>();
    }
    // return arcade name
    public String getName(){
        return name;
    }

    // return total revenue collected
    public int getRevenue( ){
        return revenue;
    }

    // add a new customer to the arcade
    public void addCustomer(Customer c){
        customers.add(c);
    }

    // add a game 
    public void addGame(Object game){
        games.add(game);
    }

    // find a customer by id
    public Customer getCustomer(String customerId){
        for(Customer c : customers){
            if(c.getCustomerId().trim().equalsIgnoreCase(customerId.trim())){
                return c;
            }
        }
        return null; 
    }

    // find a game by id
    public Object getGame(String gameId){
        for(Object g : games){
            if(g instanceof CabinetGame && ((CabinetGame) g).getGameId().equalsIgnoreCase(gameId)){
                return g;
            }
            if(g instanceof ActiveGame && ((ActiveGame) g).getGameId().equalsIgnoreCase(gameId)){
                return g;
            }
            if(g instanceof VirtualRealityGame && ((VirtualRealityGame) g).getGameId().equalsIgnoreCase(gameId)){
                return g;
            }
        }
        return null;
    }
    // handle a transaction from a customer playing a game
    public boolean processTransaction(String customerId , String gameId , boolean peak){
        Customer customer = getCustomer(customerId);
        Object game = getGame(gameId);
        if(customer == null){
            System.out.println("Transaction failed: Customer not found");
            return false;
        }
        if(game == null){
            System.out.println("Transaction failed: Game not found");
            return false;
        }   
        System.out.println("charge " + customer.getName() + " for game " + gameId);
        int chargedAmount = customer.chargeAccount(game , peak);

        if(chargedAmount == -1){
            System.out.println("Transaction failed: Could not charge customer");
            return false;
        }
        revenue += chargedAmount;
        System.out.println("Transaction successful: Customer charged £" + (chargedAmount / 100.0));
        return true;
    }
   
    public String toString(){
        return "Arcade Name: " + name + ", Total Revenue: £" + (revenue / 100.0);
    }
}