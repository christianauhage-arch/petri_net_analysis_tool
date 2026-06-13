package petri_model;

import java.util.ArrayList;
import interfaces.GraphItem;

/**
 * Implementiert die Transition eines Petrinetzes modellhaft.<br>
 * Erbt von {@link interfaces.GraphItem}.
 */
public class Transition extends GraphItem{

	// Stellen im Vorbereich.
	private final ArrayList<Place> placesBefore = new ArrayList<>();
	
	// Stellen im Nachbereich
	private final ArrayList<Place> placesAfter = new ArrayList<>();
	
	// Stellen und die dazugehörigen Kanten werden immer gemeinsam hinzugefügt bzw. gelöscht.
	
	// Kanten im Vorbereich.
	private final ArrayList<ModelEdge> edgesBefore = new ArrayList<>();
	
	// Kanten im Nachbereich.
	private final ArrayList<ModelEdge> edgesAfter = new ArrayList<>();

	/**
	 * Der Konstruktor der Klasse.
	 * @param id
	 * @param nodeId
	 */
	public Transition(String id, String nodeId) {
		
		super(id, nodeId);
	}
	
	/**
	 * Klont das this-Objekt. Wichtig für das Klonen von {@link interfaces.Petrinet},<br>
	 * um unabhängig vom Original die Analyse durchführen zu können.
	 * @return
	 */
	public Transition copy() {
		
		Transition transitionCopy = new Transition(this.id, this.BASE_ID);
		
		transitionCopy.name = this.name;
		
		transitionCopy.setPosition(this.getX(), this.getY());
		
		// Die Edges werden mit Petrinet.makeConnections() hergestellt
		return transitionCopy;
	}

	/**
	 * Sagt aus, ob die Transition aktiviert ist. Gibt in diesem Fall true zurück, sonst false.
	 * @return boolean
	 */
	public boolean transitable() {
		
		Place place;
		
		ModelEdge edge;
		
		// Durchlaufe die Stellen im Vorbereich.
		for(int i = 0; i < this.placesBefore.size(); i++) {
			
			place = this.placesBefore.get(i);
			
			// Die dazugehörige Kante
			edge = this.edgesBefore.get(i);
			
			// Prüfe, ob die Stelle dem Kantengewicht entsprechend viele Marken hat.
			// Falls nicht, bricht die Schleife ab und es wird false zurückgegeben.
			if(!place.decrementable(edge.getWeight())) {
				
				return false;
			}
		}
		return true;
	}
	
	/**
	 * Schaltet die Transition, nachdem die Aktiviertheit durch {@link #transitable()} positiv geprüft wurde.
	 */
	public void transit() {

		Place place;
		
		ModelEdge edge;
		
		int i;
		
		// Nimmt die Marken der Stellen des Vorbereichs weg.
		for(i = 0; i < this.placesBefore.size(); i++) {
			
			place = this.placesBefore.get(i);
			
			edge = this.edgesBefore.get(i);
			
			place.decrementMarks(edge.getWeight());
		}
		// Fügt die Marken den Stellen des Nachbereichs hinzu.
		for(i = 0; i < this.placesAfter.size(); i++) {
			
			place = this.placesAfter.get(i);
			
			edge = this.edgesAfter.get(i);
			
			place.incrementMarks(edge.getWeight());
		}
	}

	/**
	 * Gibt die Stellen des Nachbereichs zurück.
	 * @return ArrayList&lt;Place>
	 */
	public ArrayList<Place> getAfter() {
		
		return this.placesAfter;
	}

	/**
	 * Gibt die Stellen des Vorbereichs zurück.
	 * @return ArrayList&lt;Place>
	 */
	public ArrayList<Place> getBefore() {
		
		return this.placesBefore;
	}
	
	/**
	 * Gibt die Kanten des Nachbereichs zurück.
	 * @return ArrayList&lt;ModelEdge>
	 */
	public ArrayList<ModelEdge> getEdgesAfter(){
		
		return this.edgesAfter;
	}
	
	/**
	 * Gibt die Kanten des Vorbereichs zurück.
	 * @return ArrayList&lt;ModelEdge>
	 */
	public ArrayList<ModelEdge> getEdgesBefore(){
		
		return this.edgesBefore;
	}

	@Override
	public GraphItem copyWithNewId(String newId) {
		
		return new Transition(newId, this.BASE_ID);
	}
	
	/**
	 * Fügt eine Stelle mit der dazugehörigen Kante im Nachbereich hinzu.
	 * @param place
	 * @param edge
	 */
	public void addAfter(Place place, ModelEdge edge) {
		
		this.placesAfter.add(place);
		
		this.edgesAfter.add(edge);
	}
	
	/**
	 * Fügt eine Stelle mit der dazugehörigen Kante im Vorbereich hinzu.
	 * @param place
	 * @param edge
	 */
	public void addBefore(Place place, ModelEdge edge) {
		
		this.placesBefore.add(place);
		
		this.edgesBefore.add(edge);
	}
	
	/**
	 * Gibt die Stellen und Kanten aus Nach- und Vorbereich mit ihrer Id als einen String zurück.
	 * @return String
	 */
	public String getAfterAndBefore() {
		
		String str = "Places before: ";
		
		for(Place place : this.placesBefore) {
		
			str += place.getId() + ", ";
		}
		str += "Edges before: ";
		
		for(ModelEdge edge : this.edgesBefore) {
		
			str += edge.getId() + ", ";
		}
		str += "Places after: ";
		
		for(Place place : this.placesAfter) {
		
			str += place.getId() + ", ";
		}
		str += "Edges after: ";
		
		for(ModelEdge edge : this.edgesAfter) {
		
			str += edge.getId() + ", ";
		}
		return str;
	}
}
