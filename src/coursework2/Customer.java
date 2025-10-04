package coursework2;


public class Customer {
    
    private String customerId;
    private String name;
    private int age;
    private String discountType; 
    private int balance; 

    // constructor with no balance 
    public Customer(String id , String name , int age , String discountType){
        this.customerId = id;
        this.name = name;
        this.age = age;
        this.discountType = discountType;
        this.balance = 0;
    }

    // constructor that includes balance
    public Customer(String id , String name , int age , String discountType , int balance){
        this.customerId = id;
        this.name = name;
        this.age = age;
        this.discountType = discountType;
        // check balance rules
        if(balance < 0 && !discountType.equalsIgnoreCase("STUDENT")){
            System.out.println("Error: Only students can start with a negative balance");
            this.balance = 0;
        }
        else if(balance < -500){
            System.out.println("Error: Students cannot go below -500");
            this.balance = -500;
        } else {
            this.balance = balance;
        }
    }

    // getters for each field
    public String getCustomerId( ){
        return customerId;
    }

    public String getName(){
        return name;
    }

    public int getAge(){
        return age;
    }

    public String getDiscountType(){
        return discountType;
    }

    public int getBalance( ){
        return balance;
    }

    // adds money to customers account
    public void addFunds(int amount){
        if(amount > 0){
            balance += amount;
        }
    }

    // tries to charge the customer for a game
    public int chargeAccount(Object game , boolean isPeakTime){
        int finalPrice = 0;
        int basePrice = 0;
        int minAge = 0;

        // handle different game types
        if(game instanceof CabinetGame){
            CabinetGame g = (CabinetGame) game;
            basePrice = g.getBasePrice();
            minAge = g.getMinAge();
            finalPrice = basePrice;
        } 
        else if(game instanceof ActiveGame){
            ActiveGame g = (ActiveGame) game;
            basePrice = g.getBasePrice();
            minAge = g.getMinAge();   
            if(!isPeakTime){
                finalPrice = (int)(basePrice * 0.8);
            } else {
                finalPrice = basePrice;
            }
        }
        else if(game instanceof VirtualRealityGame){
            VirtualRealityGame g = (VirtualRealityGame) game;
            basePrice = g.getBasePrice();
            minAge = g.getMinAge();
            // off-peak discounts for vr
            if(!g.isRequiresController() && g.isRequiresHeadset() && !isPeakTime){
                finalPrice = (int)(basePrice * 0.9);
            }
            else if(g.isRequiresController() && g.isRequiresHeadset() && !isPeakTime){
                finalPrice = (int)(basePrice * 0.95);
            }
            else{
                finalPrice = basePrice;
            }
        }
        // apply extra discount based on customer type
        if(discountType.equalsIgnoreCase("CMP")){
            finalPrice = (int)(finalPrice * 0.9); 
        }
        else if(discountType.equalsIgnoreCase("STUDENT")){
            finalPrice = (int)(finalPrice * 0.95); 
        }
        System.out.println("debug" + name + " is" + (finalPrice / 100.0));

        // check age
        if(age < minAge){
            System.out.println("Error: Customer is too young to play this game");
            return -1;
        }
        // check balance
        if(discountType.equalsIgnoreCase("STUDENT")){
            if(balance - finalPrice < -500){
                System.out.println("Error: Student cannot go below -500");
                return -1;
            }
        }
        else{
            if(balance - finalPrice < 0){
                System.out.println("Error: Not enough balance");
                return -1;
            }
        }
        balance -= finalPrice;
        return finalPrice;
    }

    public String toString( ){
        return "Customer ID: " + customerId + ", Name: " + name + ", Age: " + age +
               ", Discount: " + discountType + ", Balance: £" + (balance / 100.0);
    }
}