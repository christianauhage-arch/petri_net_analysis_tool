package interfaces;

import java.util.ArrayList;
import petri_model.ErrorMessageObject;
import petri_model.ModelEdge;
import petri_model.Place;
import petri_model.Transition;

/**
 * Implementiert die Datenstrukur eines Petrinetzes.<br>
 * Arbeitet dafür mit Place (Stelle), Transition (Transition) und ModelEdge (Kante).
 */
public interface Petrinet{
	
	/**
	 * Klont das Petrinet-Objekt.
	 * @return Petrinet
	 */
	Petrinet copy();
	
	/**
	 * Vermerke die aktuelle Markierung als Startmarkierung des Petrinetzes.
	 */
	void rememberNewStartMarks(); //Aktuelle Markierung als Start-Markierung merken.
	
	/**
	 * Stellt die aktuelle Start-Markierung wieder her.
	 */
	void reset(); //Stellt aktuelle Start-Markierung wieder her
	
	/**
	 * Stellt die Verbindungen im Petrinetz her.
	 * Gibt bei Fehlern ein {@link petri_model.ErrorMessageObject} zurück, ansonsten null.
	 * @return
	 * {@link petri_model.ErrorMessageObject}
	 */
	ErrorMessageObject makeConnections();
	
	/**
	 * Gibt alle Place und Transition-Objecte sowie bei withEdges = true auch alle ModelEdges zurück.
	 * @param withEdges
	 * @return GraphItem[]
	 */
	GraphItem[] getAllItemsArray(boolean withEdges);
	
	/**
	 * Fügt dem Petrinetz ein Place-Object hinzu.
	 * @param place
	 */
	void appendPlace(Place place);
	
	/**
	 * Gibt ein ArrayList<Place> mit den Place-Objekten des Petrinetzes zurück.
	 * @return ArrayList<Place>
	 */
	ArrayList<Place> getPlaces();
	
	/**
	 * Fügt dem Petrinetz eine Transition hinzu.
	 * @param transition
	 */
	void appendTransition(Transition transition);
	
	/**
	 * Gibt ein ArrayList<Transition> mit den Transition-Objekten des Petrineztes zurück.
	 * @return ArrayList<Transition>
	 */
	ArrayList<Transition> getTransitions();
	
	/**
	 * Fügt dem Petrinetz eine ModelEdge hinzu.
	 * @param edge
	 */
	void appendEdge(ModelEdge edge);
	
	/**
	 * Gibt ein ArrayList<ModelEdge> mit den ModelEdge-Objekten des Petrinetzes zurück.
	 * @return ArrayList<ModelEdge>
	 */
	ArrayList<ModelEdge> getEdges();
	
	/**
	 * Gibt ein GraphItem, also ein Place, Transition oder ModelEdge-Objekt auf Grund der pnml-id zurück.
	 * @param id
	 * @return GraphItem
	 */
	GraphItem getItemById(String id);
	
	/**
	 * Setzt eine neue Markierung für das Petrinetz.
	 * @param marks
	 */
	void setMarks(int[] marks);
	
	/**
	 * Gibt die aktuelle Markierung des Petrinetzes zurück.
	 * @return
	 */
	int[] getAllMarks(); // Gibt die aktuelle Markierung zurück.
	
	/**
	 * Gibt true zurück, wenn die aktuelle Markierung der ursprünglichen geladenen entspricht.
	 * @return
	 */
	boolean originalMarks(); // Gibt an, ob sich die Markierung verändert hat gegenüber der ursprünglichen Markierung.
	
	/**
	 * Sortiert die Stellen alphabetisch nach ID und gibt sie an this.sortedPlaces (Ein new Place[]).
	 */
	void sortPlaces();
	
	/**
	 * Gibt ein Array mit nach Id sortierten Places zurück. Vorher muss sortPlaces() aufgerufen werden, sonst ist getSortedPlaces() = null.
	 * @return
	 */
	Place[] getSortedPlaces();
	
	/**
	 * Erstellt eine neue Id auf Grund eines Präfixes, prüft auf Duplikat und korrigiert gegebenenfalls.
	 * @param idPraefix
	 * @return
	 * Die neue Id.
	 */
	String getAutoId(String idPraefix);
	
	/**
	 * Gibt auf Grund einer pnml-id die entsprechende Stelle zurück.
	 * @param id
	 * @return
	 */
	Place getPlaceById(String id);
	
	/**
	 * Dient der Überprüfung einer eingegebenen Id auf Duplikat.
	 * @param id
	 * @return
	 */
	boolean containsId(String id);
	
	/**
	 * Erzeugt die BASE_ID, um eindeutig und unabhängig von der durch die pnml-Datei gegebenen Id GraphStream-Elemente zu erzeugen und mit dem Petrinetz zu assoziieren.
	 */
	String nodeId();
	
	/**
	 * Gibt ein GraphItem auf Grund seiner BASE_ID zurück.
	 * @param id
	 * Die BASE_ID
	 * @return GraphItem
	 */
	GraphItem getPetriItemByBaseId(String baseId);
	
	/**
	 * Ergänzt eine Kante im Graphen zu bereits existierenden Knoten.<br>
	 * Prüft auf Konsistenz.
	 * @param source
	 * GraphItem
	 * @param target
	 * GraphItem
	 */
	ModelEdge addEdge(GraphItem source, GraphItem target);
	
	/**
	 * Löscht ein Element aus dem Petri-Model mit allem, was dazugehört, also auch an Stellen und Transitionen anliegende Kanten.
	 * @param item
	 * GraphItem
	 */
	void deleteElement(GraphItem item);
	
	/**
	 * Nach Konsistenzfehlern im Petrinetz können Fehlermeldungen hier abgeholt werden.<br>
	 * Muss allerdings entsprechend implementiert werden.
	 * @return String
	 */
	String getMessageString();
	
	/**
	 * Prüft das Petrinetzes auf Duplikate von entweder Id's oder identische Koordinaten von Stellen und Transitionen.<br>
	 * Gibt beim ersten gefundenem Duplikat ein String-Array mit der Fehlerart und den beiden {@link interfaces.GraphItem}.ID's zurück.<br>
	 * Ansonsten null.<br>
	 * boolean idOrCo: Bei true werden die Id's verglichen, sonst die Koordinaten.
	 * 
	 * @param idOrCo
	 * @return DuplicateErrorMessage
	 */
	ErrorMessageObject checkForDuplicates(boolean idOrCo);
	
	/**
	 * Skaliert die Koordinaten aus GraphStream auf eine bestimmte Größe, um sie in pnml-Dateien als Integers sinnvoll speichern zu können.
	 */
	void getGreaterXY();
	
	/**
	 * Prüft die Stellen des Petrinetzes auf negative Markenanzahlen.
	 * @return {@link petri_model.ErrorMessageObject}
	 */
	ErrorMessageObject checkForNegativeMarks();
	
	/**
	 * Zeigt an, ob das Petrinetz editiert wurde.
	 * @return boolean
	 */
	boolean isEdited();
	
	/**
	 * Speichert, ob das Petrinetz substantiell editiert wurde.
	 * @param edited
	 */
	void setEdited(boolean edited);
}
