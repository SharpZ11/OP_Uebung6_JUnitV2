package writers;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

import business.Artikel;

public class ConcreteTxtWriterProduct extends WriterProduct {

	@Override
	public void schreibeArtikel(ArrayList<Artikel> artikel) throws IOException {
		BufferedWriter aus = new BufferedWriter(new FileWriter("Artikel.txt"));
		//aus.write(anzahlArtikel + "");
		aus.newLine();
		for(Artikel art : artikel) {
			aus.write(art.getArtikelnummer() + "");
			aus.newLine();
			aus.write(art.getArtikelname());
			aus.newLine();
			aus.write(art.getBasispreis() + "");
			aus.newLine();
		}    
		aus.close();
		
	}

}
