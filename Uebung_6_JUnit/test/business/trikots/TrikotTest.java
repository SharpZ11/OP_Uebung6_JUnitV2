package business.trikots;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class TrikotTest {
	
	private Trikot trikot;

	@BeforeEach
	void setUp() throws Exception {
		this.trikot = new Trikot(11, 44, 99.99, 20250601);
	}

	@AfterEach
	void tearDown() throws Exception {
		this.trikot = null;
	}

	@Test
	void test() {
		// Testfall: Trikotnummer groesser als 0
		// assertTrue(BooleanSupplier booleanSupplier, String message)
		assertTrue(() -> this.trikot.getTrikotnummer() > 0,
				"Trikotnummer nicht richtig, kleiner als 0");
		
		// Testfall: Trikotgroesse groesser als 0
		// assertTrue(BooleanSupplier booleanSupplier, Supplier<String> message)
		assertTrue(() -> this.trikot.getGroesse() > 0,
				() -> "Trikotgroesse nicht richtig, kleiner als 0");
		
		// Testfall: Konstruktor wirft  IllegalArgument Exception, wenn Trikotnummer <= 0
		// <T> T assertThrows(Class<T> clazz, Executable executable)
		Throwable exc = assertThrows(IllegalArgumentException.class,
				() -> {new Trikot(-1, 44, 99.99, 20250601);});
		// mit void assertEquals(String expected, String actual)
		assertEquals("Die Trikotnummer darf nicht 0 oder negativ sein.", exc.getMessage());
	}

}
