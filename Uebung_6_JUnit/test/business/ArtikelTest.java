package business;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ArtikelTest {
	private Artikel artikel;

	@BeforeEach
	void setUp() throws Exception {
		this.artikel = new Artikel(3214,"Rasberry-Pi", 100); // Basispreis auf 100 setzen
	}

	@AfterEach
	void tearDown() throws Exception {
		this.artikel = null;
	}

	@Test
	void test() {
		
		double erg;
		
		try {
			this.artikel.berechnePreisJeArtikel(-1); // Negativer Preis -> weniger als 0 Artikelmenge
			fail("Artikelmenge kann nicht kleiner als 0");
		}catch(Exception exc) {
			// Kann leer stehen
		}
		
		try {
			this.artikel.berechnePreisJeArtikel(0); // Preis von 0 -> keine Artikelmenge
			fail("Artikelmenge kann nicht 0 sein.");
		}catch(Exception exc) {
			// Kann leer stehen
		}
		
		// Testfall: anzahlKaufArtikel ist 500 oder 1000
		erg = this.artikel.berechnePreisJeArtikel(500);
		assertEquals(75.0, erg, 0.001);
		erg = this.artikel.berechnePreisJeArtikel(1000);
		assertEquals(60.0, erg, 0.001);
		// Testfall: anzahlKaufArtikel zwischen x-Werten zweier Punkte
		erg = this.artikel.berechnePreisJeArtikel(600);
		assertEquals(72.0, erg, 0.001);
		// Testfall: anzahlKaufArtikel ist groesser als 1000
		erg = this.artikel.berechnePreisJeArtikel(1001);
		assertEquals(60.0, erg, 0.001);
		
	}
	
}