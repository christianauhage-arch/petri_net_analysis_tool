package main;
import java.io.File;
import statics.Strings;

/**
 * Die Start-Klasse des Programms.
 */
public class Petrinets_4187199_Auhage_Christian {
	
	/**
	 * Die Main-Methode.
	 * @param args
	 * Ohne Bedeutung.
	 */
	public static void main(String[] args) {
		
		// System Property für die UI-Skalierung auf 1.0 (also 100 %) setzen,
		// um damit effektiv eine UI-Skalierung (seitens des Betriebssystems) zu verhindern
		// (da diese eine fehlerhafte Maus-Klick-Erkennung in GraphStream verursacht)
		System.setProperty("sun.java2d.uiScale", "1.0");

		// festlegen, dass der Swing Viewer verwendet werden soll 
		System.setProperty("org.graphstream.ui", "swing");
		
		System.out.println("java.version = " + System.getProperty("java.version"));
		
		System.out.println("user.dir     = " + System.getProperty("user.dir") + Strings.NEW_LINE);
		
		//Prüfen, ob das Beispiel-Verzeichnis gefunden wird
		File bsp = new File(Strings.EXAMPLE_DIRECTORY);
		
		System.out.println("Überprüfen des Beispiel-Verzeichnisses");
		
		System.out.println("--------------------------------------");
		
		System.out.println("Verzeichnis mit Beispielen: " + bsp);
		
		String exists;
		
		if(bsp.exists()) exists = "Verzeichnis existiert!";
		
		else exists = "Verzeichnis nicht gefunden!";	
		
		System.out.println(exists);
		
		//Starte das Programm in deutscher Sprache (0).
		new Controller(0);
	}
}
