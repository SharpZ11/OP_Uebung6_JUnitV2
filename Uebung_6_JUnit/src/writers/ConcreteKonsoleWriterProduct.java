package writers;

import java.io.IOException;
import java.util.ArrayList;

import business.Artikel;

public class ConcreteKonsoleWriterProduct extends WriterProduct {

	@Override
	public void schreibeArtikel(ArrayList<Artikel> artikel) throws IOException {

		System.out.println("Anzahl vorhandener Artikel: " + artikel.size() + "\n");
		for (Artikel art : artikel) {
			System.out.println("Artikelnummer:"+"\t" + art.getArtikelnummer() +
					"\n" + "Artikelname:"+"\t" + art.getArtikelname() +
					"\n" + "Basispreis:"+"\t" + art.getBasispreis()+ "\n");

		}

	}

}
