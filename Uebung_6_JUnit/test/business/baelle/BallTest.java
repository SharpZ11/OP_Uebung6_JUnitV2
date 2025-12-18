package business.baelle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class BallTest {
	
	// Deklariere Ball
	private Ball ball;

	@BeforeEach
	void setUp() throws Exception {
		// Erstelle Instanz von Ball
		this.ball = new Ball(20250601, "Leder", null,
				"Spiel", "in Gebrauch", -20.99);
	}

	@AfterEach
	void tearDown() throws Exception {
		// Setze Instanz von Ball auf null
		this.ball = null;
	}

	@Test
	void test() {
		// Testfall: Sportart ist null
		// assertTrue(boolean condition, String message)
		assertTrue(this.ball.ueberpruefeSportart() == false, "Die Sportart ist null!");
		// Testfall: Sportart ist nicht null
		// assertTrue(boolean condition, Supplier<String> messageSupplier)
		ball.setSportart("Volleyball");
		assertTrue(this.ball.ueberpruefeSportart() == true, 
				(() -> "Die Sportart ist nicht null"));
	}
}
