package lab06;

public class Program {

	public static void main(String[] args) {
		Account acc = new Account(123, 100, "Sara");
		
		try {
            acc.withdraw(50);
            System.out.println(acc.getDetails());

            acc.withdraw(60.0);
            System.out.println(acc.getDetails());
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            acc.close();
        }
    }
}