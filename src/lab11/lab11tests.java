package lab11;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class lab11tests {

	@Test
	public void testValidLogin() {
		Security security = new Security();
		boolean actual = security.login("validUser1", "Freddy99");
		assertTrue(actual);
	}

	@Test
	public void testLoginEmptyUserId() {
		Security security = new Security();
		boolean actual = security.login("", "Freddy99");
		assertFalse(actual);
	}

	@Test
	public void testLoginNullUserId() {
		Security security = new Security();
		boolean actual = security.login(null, "Freddy99");
		assertFalse(actual);
	}

	@Test
	public void testLoginEmptyPassword() {
		Security security = new Security();
		boolean actual = security.login("validUser1", "");
		assertFalse(actual);
	}

	@Test
	public void testLoginPasswordTooShort() {
		Security security = new Security();
		boolean actual = security.login("validUser1", "Fred9");
		assertFalse(actual);
	}

	@Test
	public void testLoginPasswordNoUppercase() {
		Security security = new Security();
		boolean actual = security.login("validUser1", "freddy99");
		assertFalse(actual);
	}

	@Test
	public void testLoginPasswordNoDigit() {
		Security security = new Security();
		boolean actual = security.login("validUser1", "Freddyyy");
		assertFalse(actual);
	}
	@Test
	public void testShortLoginName() {
		Security security = new Security();
		boolean actual = security.login("bob", "Freddy99");
		assertFalse(actual);
	}
	
}