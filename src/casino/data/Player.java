package casino.data;

public class Player {

	private String name;
	private double balance;
	
	public Player(String name, double balance) {
		if (name == null || name.isEmpty()) {
			throw new IllegalArgumentException("Invalid name");
		}
		if (balance < 0) {
			throw new IllegalArgumentException("Invalid balance");
		}
		this.name = name;
		this.balance = balance;
	}
	
    /** @return the player's name */
    public String getName() {
        return name;
    }

    /** @return the player's current balance */
    public double getBalance() {
        return balance;
    }
    
    /**
     * Adds money to the users current balance
     * @param currency money to be added
     */
    public void addBalance(double currency) {
    	if (currency < 0) {
    		balance += 0;
    	}
    	else {
        	balance += currency;
    	}
    }
    
    public boolean placeBet(double currency) {
    	if (currency <= 0) {
    		System.out.println("Bet amount must be positive. Balance: " + balance);
    		return false;
    	}
    	if (currency > balance) {
    		System.out.println("Bet amount must be less or equal to balance. Current Balance" + balance);
    	}
    	balance = balance - currency;
    	return true;
    }
    
    @Override
    public String toString() {
        return name + " ($" + String.format("%.2f", balance) + ")";
    }
}
