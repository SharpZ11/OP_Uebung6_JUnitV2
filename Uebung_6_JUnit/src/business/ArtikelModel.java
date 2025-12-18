package business;

import java.io.*;
import java.util.ArrayList;

import readers.ConcreteCsvReaderCreator;
import readers.ReaderCreator;
import readers.ReaderProduct;
import writers.ConcreteWriterCreator;
import writers.WriterCreator;
import writers.WriterProduct;

public class ArtikelModel {

	//private Artikel[] artikel = new Artikel[100];
	
	private ArrayList<Artikel> artikel = new ArrayList<>();
	
	//private int anzahlArtikel;

	/*public int getAnzahlArtikel() {
		return anzahlArtikel;
	}*/

	/*public void setAnzahlArtikel(int anzahlArtikel) {
		this.anzahlArtikel = anzahlArtikel;
	}*/

	public void leseArtikelAusCsvDatei() throws IOException {
		ReaderCreator readerCreator = new ConcreteCsvReaderCreator();
		ReaderProduct reader = readerCreator.factoryMethod();
		//this.setAnzahlArtikel(reader.leseAnzahlArtikel());
		this.artikel = reader.leseArtikel();
	}

	public void schreibeArtikelInTxtDatei() throws IOException {

		WriterCreator writerCreator = new ConcreteWriterCreator(); // Muss erstellt werden, damit Product erstellt werden kann
		WriterProduct writer = writerCreator.factoryMethod("txt"); // ConcreteTxtWriterProduct erstellen, um Artikel in Txt zu schreiben
		writer.schreibeArtikel(/*this.anzahlArtikel ,*/ this.artikel); // Aufruf der Methode zum Schreiben in Txt

	}

	public void schreibeArtikelInKonsole() throws IOException {

		WriterCreator konsoleWriterCreator = new ConcreteWriterCreator();
		WriterProduct konsoleWriter = konsoleWriterCreator.factoryMethod("konsole");
		konsoleWriter.schreibeArtikel(/*this.anzahlArtikel, */ this.artikel);

	}

}
