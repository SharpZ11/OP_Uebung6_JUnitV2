package business.baelle;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

import business.SportartikelListe;
import ownUtil.Observable;
import ownUtil.Observer;

public class BaelleModel extends Observable {
	
	// ------------------ Singleton Pattern anfang ------------------ 
	
	// Statisches Attribut zum speichern der Instanz von BaelleModel
	private static BaelleModel baelleModel = null;
	
	// Privater Konstruktor verhindert externe Instanziierung.
	private BaelleModel() {
	}
	
	// getInstance() Methode,
	// Gibt einzige Instanz von BaelleModel wieder.
	// Falls noch keine existiert, soll diese
	// erstellt werden (static, da aufruf ohne Objekt)
	public static BaelleModel getInstance() {
		if(baelleModel == null) {
			// Beim ersten Aufruf Objekt erstellen
			baelleModel = new BaelleModel();
		}
		return baelleModel;
	}
	
	// ------------------ Singleton Pattern ende ------------------ 
 		
	//private Ball[] baelle = new Ball[100];
	
	private SportartikelListe<Ball> baelle = new SportartikelListe<>();
	
	// private int anzahlBaelle;
	
	/*public int getAnzahlBaelle() {
		return anzahlBaelle;
	}*/

	/*public void setAnzahlBaelle(int anzahlBaelle) {
		this.anzahlBaelle = anzahlBaelle;
	}*/
	
	/*public Ball[] holeBaelle() {
		Ball[] result = new Ball[this.getAnzahlBaelle()];
		for(int i = 0; i < result.length; i++) {
			result[i] = this.baelle[i];
		}
		return result;
	}*/
	
	public SportartikelListe<Ball> getBaelle() {
		return this.baelle;
	}
	
	public Ball gibBall(String einkaufsdatum) {
		Ball ball = null;
		int i = 0;
		while (ball == null && i < this.baelle.getAnzahlSportartikel()) {
			if(Integer.parseInt(einkaufsdatum) == this.getBaelle().getSportartikel(i).getEinkaufsdatum()){
				ball = this.baelle.getSportartikel(i);
			}
			i++;
		}
		return ball;
	}

	// Die Fabrik-Methode wurde zum Lesen aus der CsvDatei nicht angewendet
	public void leseBaelleAusDatei()
	    throws Exception{
	    BufferedReader ein = new BufferedReader(new FileReader("Baelle.csv"));
	    
	   	int anzahlBaelle = Integer.parseInt(ein.readLine());
	   	String[] zeile;
	   	
	   	this.baelle.removeAllSportartikel(); // Falls schon mal gelesen wurde vor dem nächsten Lesen alles entfernen
	   	
	   	for(int i = 0; i < anzahlBaelle; i++) {
	   		zeile = ein.readLine().split(";");
	   		this.baelle.addSportartikel(new Ball(
	   			Integer.parseInt(zeile[0]), 
	   			zeile[1], zeile[2], zeile[3], zeile[4], 
	   			Double.parseDouble(zeile[5])));
	   	}
	    ein.close();
	    
	    //notifyObservers();
	    
	    setChanged();
	    notifyObservers(this);
 	}
	
	/* Variante mit 2 Interfaces!
	
	// Liste in der alle Observer gespeichert werden
	private List<Observer> observers = new ArrayList<Observer>();

	// Observer wird hinzugefuegt, falls dieser
	// noch nicht existiert
	@Override
	public void addObserver(Observer obs) {
        if (obs == null) return;
        if (!observers.contains(obs)) {
            observers.add(obs);
        }
    }

	// Entfernt Observer, falls dieser in der 
	// Liste vorhanden ist
	@Override
	public void removeObserver(Observer obs) {
        observers.remove(obs);
    }

	// Benachrichtigt die Beobachter
	@Override
	public void notifyObservers() {
		for (Observer obs : observers) {
			obs.update();
		}
		
	}*/

}