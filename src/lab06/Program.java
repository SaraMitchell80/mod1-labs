package lab06;

import java.util.ArrayList;
import java.util.Collections;

public class Program {

	public static void main(String[] args) {
		ArrayList<Account> accounts = new ArrayList<>( );
		accounts.add(new Account(100,1000, "Bob"));
		accounts.add(new Account(500, 3000, "Alice"));
		accounts.add(new Account(300, 2000, "Billy"));
		Collections.sort(accounts);	
		for (Account acc : accounts) {
			System.out.println(acc.getDetails());
		}


		
		//try {
           // acc.withdraw(50);
           // System.out.println(acc.getDetails());

            //acc.withdraw(60.0);
           // System.out.println(acc.getDetails());
        //} catch (IllegalArgumentException e) {
            //System.out.println("Error: " + e.getMessage());
       // } finally {
            //acc.close();
        //}
    }
}