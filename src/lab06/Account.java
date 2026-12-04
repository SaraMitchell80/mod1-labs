package lab06;

public class Account implements Comparable<Account> {
	int id;
	double balance;
	String owner;
	
	public Account(int id, double balance, String owner) {
		this.id = id;
		this.balance = balance;
		this.owner = owner;
	}
	public void withdraw(double amount) {
        if (balance - amount < 0) {
            throw new IllegalArgumentException("Insufficient funds: cannot withdraw £" + amount + " from £" + balance);
        }
        balance -= amount;
    }

    public void deposit(double amount) {
        balance += amount;
    }

    public void close() {
        System.out.println("Account " + id + " is closed");
    }

    public String getDetails() {
        return "ID: " + id + " | Owner: " + owner + " | Balance: £" + balance;
    }
	@Override
	public int compareTo(Account other) {
		// TODO Auto-generated method stub
		return this.owner.compareTo(other.owner);
	}
}