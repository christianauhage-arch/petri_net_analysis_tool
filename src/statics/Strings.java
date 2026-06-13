package statics;

import java.util.ArrayList;

/**
 * Die meisten statischen Strings gehen über diese Klasse, wobei in getString() eine Auswahl zwischen deutsch und englisch getroffen werden kann.
 */
public class Strings {

	/**
	* "Choose language"
	*/
	public static final String CHOOSE_LANGUAGE = "Choose language";
	
	/**
	 * "German"
	 */
	public static final String DEUTSCH = "German";
	
	/**
	 * "English"
	 */
	public static final String ENGLISCH = "English";
	
	/**
	 * Zeilenumbruch.
	 */
	public static final String NEW_LINE = "\n";
	
	/**
	 * "ui.class"
	 */
	public static final String UI_CLASS = "ui.class";
	
	/**
	 * "ui.label"
	 */
	public static final String UI_LABEL = "ui.label";	
	
	/**
	 * Die Adresse des Beispielverzeichnisses.
	 */
	public static final String EXAMPLE_DIRECTORY = 	 "../ProPra-SS25-Basis/Beispiele"; //  "C:\\Users\\Christian\\informatik\\anderePnmls";
	
	/**
	 * "Info"
	 */
	public static final String INFO = "Info";

	// 0 steht für deutsch, 1 für englisch  
	private static int speech = 0;

	//Beim hinzufügen neuer Texte muss auch das Sprachenupdate berücksichtig werden.
	//Speichert alle Strings, die auf deutsch und englisch gebraucht werden.
	private static final String[][] germanEnglish = {
			{"Besonders wichtige System Properties","Very important system properties"}, //0
			{"Datei", "File"}, //1
			{"Öffnen...", "Open..."}, //2
			{"Neu Laden", "Reload"}, //3
			{"Analyse mehrerer Dateien", "Analysis of multiple files"}, //4
			{"Beenden", "Exit"}, //5
			{"Start-Markierung ändern / Kantengewichte ändern (Nur im Editor-Modus)", "Change start mark / change edge weight (Only editor mode)"}, //6
			{"Marken verringen", "Reduce mark"}, // 7
			{"Auf Start-Markierung zurücksetzen", "Reset marker to start"}, //8
			{"Beschränkheits-Analyse", "Analyze petri net"}, //9
			{"Analyse von ", "Analyze "}, //10
			{"beschränkt.", "limited."}, //11
			{"unbeschränkt.", "unlimited."}, //12
			{"Ergebnis: Das Petrinetz ist ", "Result: The petri net is "}, //13
			{"Neuer Tab", "New tab"}, // 14
			{"Fenster schließen", "close"}, // 15
			{"Vorige PNML-Datei", "Previous PNML file"}, //16
			{"Nächste PNML-Datei", "Next PNML file"}, //17
			{"Die Anfangsmarkierung wurde geändert.", "The initial marker has been changed."}, //18
			{"Textbereich löschen", "Delete textarea"}, //19
			{"Ergebnis", "Result"}, //20
			{"ist", "is"}, //21
			{" beschränkt", " limited   "}, //22 Die Leerzeichen vereinfachen die Formatierung
			{"ja", "yes"}, // 23
			{"nein", "no"}, // 24
			{"Dateiname", "Filename"}, // 25
			{" Knoten / Kanten bzw.", " Nodes / Edges or"}, // 26
			{" Pfadlänge:Pfad; m, m'", " Path length:Path; m, m'"}, // 27
			{"Lösche EG", "Delete reachability graph"}, // 28
			{"Alle System Properties", "All system properties"}, // 29
			{"Hilfe", "Help"}, // 30
			{"PNML-Datei fehlerhaft!", "PNML file error"}, // 31
			{"Fehler", "Error"}, // 32
			{"Einstellungen", "Settings"}, // 33
			{"Die ursprüngliche Startmarkierung wurde wiederhergestellt.", "The original initial marking has been restored."}, // 34
			{"Sofort-Analyse", "Analyze immediately"}, // 35
			{"Id-Duplikat", "Id duplicate"}, // 36
			{"Koordinaten-Duplikat", "Coordinates duplicate"}, // 37
			{"Fehlerhafte Kanten!", "Edge error!"}, // 38
			{"Neu", "New"}, // 39
			{"Speichern", "Save"}, //40
			{"Speichern unter...", "Save as..."}, //41
			{"Editor-Modus", "Editor mode"}, // 42
			{"Neue Stelle", "New Place"}, // 43
			{"Neue Tranistion", "New Transition"}, // 44
			{"Kante einfügen (Klicke auf Startknoten, dann auf Zielknoten)", "Insert edge (Click on start node, then on destination node)"}, // 45
			{"Markiertes Element löschen", "Delete marked element"}, // 46
			{"Startpunkt der Kante gesetzt auf ", "Start point of edge set to "}, // 47
			{"Stelle", "place"}, // 48
			{"Transition", "transition"}, // 49
			{"Kanten können nur von einer Transition zu einer Stelle führen oder umgekehrt.", "Edge error!"}, // 50
			{"Endpunkt der Kante gesetzt auf ", "End point of edge set to "}, // 51
			{"Start-Markierung der Kante aufgehoben.", "Start point of edge reseted."}, // 52
			{"Kante markieren (Klicke auf Startknoten, dann auf Zielknoten)", "Mark edge (Click on start node, then on destination node)"}, // 53
			{"Doppelte Kanten verboten!", "Double edges forbidden!"}, // 54
			{"Keine passende Kante gefunden!", "No matching edge found!"}, // 55
			{"Fehlerhafte Dateien:", "Bad files:"}, // 56
			{"Negative Markenanzahl!", "Negative token count!"}, // 57
			{"Diese Dateiname existiert schon. Datei überschreiben?","This file name already exists. Overwrite the file?"}, // 58
			{"Speichern erfolgreich!", "Save successfully!"}, // 59
			{"Anzahl der Knoten: ", "Number of Nodes: "}, //60
			{"Pfadlänge: ", "Path length: "}, //61
			{"Pfad: ", "Path: "},// 62
			{"Anzahl der Kanten: ", "Number of Edges: "}, // 63
			{"Neue Id eingeben und Enter-Taste drücken", "Enter new ID and press Enter"}, // 64
			{"Neuen Namen eingeben und Enter-Taste drücken", "Enter new name and press Enter"}, // 65
			{"(editiert)", "(edited)"} // 66
	};

	/**
	 * Auswahl der Strings, basierend auf der ausgewählten Sprache.<br>
	 * @param index
	 * @return String
	 */
	public static String getString(int index) {
		
		if(index >= germanEnglish.length || index < 0) {
			
			// vermeide null.
			return "";
		}
		return germanEnglish[index][speech];
	}

	/**
	 * Wechselt von einer Sprache in die andere.
	 */
	public static void toggleSpeech() {
		
		if(speech == 0) speech = 1;
		
		else speech = 0;
	}
	
	/**
	 * Erstellt einen String in eckigen Klammern.
	 * @param str
	 * @return String
	 * "[str]"
	 */
	public static String getSquareBracketsString(String str) {
		
		return "[" + str + "]";
	}
	
	/**
	 * Erstellt die Beschriftung einer Transition ohne Kantengewicht oder einer EG-Kante.
	 * @param id
	 * @param name
	 * @return String
	 * [&lt;id>] &lt;name>
	 */
	public static String getLettering(String id, String name) {
		
		if(name == null) name = "";
		
		return "[" + id + "] " + name;
	}
	
	/**
	 * Erstellt die Beschriftung einer Stelle oder Transition (mit Kantengewicht).
	 * @param id
	 * @param name
	 * @param marks
	 * bzw. Kantengewicht
	 * @return [&lt;id>] &lt;name> &lt;marks|Kantengewicht>
	 */
	public static String getLettering(String id, String name, int marks) {
		
		return getLettering(id,name) + " <" + marks + ">";
	}
	
	/**
	 * Sortiert ein String[] alphabetisch. Gibt dies zusätzlich zurück.
	 * @param unsorted
	 * Das zu sortierende Array.
	 * @return String[]
	 * Das sortierte Array
	 */
	public static String[] sort(String[] unsorted) {
		
		//Dient der Verkürzung der Suche.
		boolean allreadySorted = false;
		
		String temp;
		
		for(int i = 0; i < unsorted.length - 1; i++) {
		
			allreadySorted = true;
			
			for (int j = 0; j < unsorted.length - 1 - i; j++){
			
				if(unsorted[j + 1].compareTo(unsorted[j]) < 0){ // j + 1 vor j
				
					allreadySorted = false;
					
					temp = unsorted[j];
					
					unsorted[j] = unsorted[j + 1];
					
					unsorted[j + 1] = temp;
				}
			}
			if(allreadySorted) {

				return unsorted;
			}
		}
		return unsorted;
	}
	
	/**
	 * Setter-Funktion.
	 * @param language
	 */
	public static void setSpeech(int language) {
		
		speech = language;		
	}

	/**
	 * Getter-Funktion
	 * @return int
	 */
	public static int getSpeech() {
		
		return speech;
	}
}
