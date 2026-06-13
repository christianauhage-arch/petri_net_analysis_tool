package petri_model;

import java.util.ArrayList;
import statics.Strings;
import interfaces.GraphItem;
import interfaces.Petrinet;

/**
 * Implementiert die Datenstrukur eines Petrinetzes.<br>
 * Arbeitet dafür mit Place (Stelle), Transition (Transition) und ModelEdge (Kante).<br>
 * Implementiert das Interface Petrinet.
 */
public class PetrinetImpl implements Petrinet {

	// Speichert die Transitionen.
	private final ArrayList<Transition> transitions = new ArrayList<>();
	
	// Speichert die Stellen.
	private final ArrayList<Place> places = new ArrayList<>();
	
	// Speichert die Kanten.	
	private final ArrayList<ModelEdge> edges = new ArrayList<>();
	
	// Speichert die sortierten Stellen im Array.
	private Place[] sortedPlaces;
	
	// Wird zur Erzeugung der BASE_ID genutzt.
	private int idInt = 0;
	
	private String messageString;
	
	private boolean edited = false;

	@Override
	public void deleteElement(GraphItem item) {
		
		if(item instanceof Place) {
		
			// Anliegende Kanten entfernen.
			removePlaceEdges((Place) item);
			
			this.places.remove(item);
			
			// Alphabetische Sortierung ändern.
			sortPlaces();
		
		}else if(item instanceof Transition) {
		
			removeTransitionEdges((Transition) item);
			
			this.transitions.remove(item);
		
		}else if(item instanceof ModelEdge) {
		
			ModelEdge edge = (ModelEdge) item;
			
			Transition transition;
			
			Place place;
			
			if(edge.source instanceof Transition) {
			
				transition = (Transition) edge.source;
				
				place = (Place) edge.target;
				
				transition.getAfter().remove(place);
				
				transition.getEdgesAfter().remove(edge);
			
			}else {
			
				transition = (Transition) edge.target;
				
				place = (Place) edge.source;
				
				transition.getBefore().remove(place);
				
				transition.getEdgesBefore().remove(edge);
			}
			this.edges.remove(edge);
		}
	}
	
	private void removeTransitionEdges(Transition transition) {
		
		// Hier müssen nur die anliegenden Kanten gelöscht werden. Stellen sind nicht betroffen, das sie die anliegenden Kanten nicht speichern.
		for(ModelEdge edge : transition.getEdgesAfter()) {
			
			this.edges.remove(edge);
		}
		for(ModelEdge edge : transition.getEdgesBefore()) {
			
			this.edges.remove(edge);
		}
	}
	
	private void removePlaceEdges(Place place) {
		// Gehe Transitionen durch: Welche haben als Gegenüber diese Stelle. Auch die entsprechenden Kanten müssen gelöscht werden.
		// Würde auch doppelte Kanten löschen.
		int index = 0;
		
		ModelEdge edge;
		
		// Behälter für Stellen zunächst im Nachbereich, später im Vorbereich.
		Object[] copy;
		
		for(Transition transition : this.transitions) {
			
			index = 0;
			
			copy = transition.getAfter().toArray();
			
			for(Object pl : copy) {
				
				// Stelle gefunden.
				if(pl == place) {
					
					transition.getAfter().remove(index);
					
					edge = transition.getEdgesAfter().remove(index);
					
					this.edges.remove(edge);
				}
				index++;
			}
			index = 0;
			
			copy = transition.getBefore().toArray();
			
			for(Object pl : copy) {
				
				if(pl == place) {
					
					transition.getBefore().remove(index);
					
					edge = transition.getEdgesBefore().remove(index);
					
					this.edges.remove(edge);
				}
				index++;
			}
		}
	}

	@Override
	public Petrinet copy() {
		
		PetrinetImpl petrinetCopy = new PetrinetImpl();
		
		for(Transition transition : this.transitions) {
			
			petrinetCopy.appendTransition(transition.copy());
		}
		for(Place place : this.places) {
			
			petrinetCopy.appendPlace(place.copy());
		}
		petrinetCopy.sortPlaces();
		
		for(ModelEdge edge : this.edges) {
			
			// Hier müssen die Transitionen von petrinetCopy herausgesucht werden.			
			petrinetCopy.appendEdge(
				new ModelEdge(
					edge.getId(), 
					edge.BASE_ID, 
					petrinetCopy.getPetriItemByBaseId(edge.source.BASE_ID), 
					petrinetCopy.getPetriItemByBaseId(edge.target.BASE_ID), 
					edge.getWeight())
				);
		}
		petrinetCopy.makeConnections();
		
		return petrinetCopy;
	}
	
	@Override
	public void rememberNewStartMarks() {
		
		for(Place place : this.sortedPlaces) {
			
			place.setStartMarks(place.getMarks());
		}
	}
	
	@Override
	public int[] getAllMarks() {
		
		int[] marks = new int[this.sortedPlaces.length];
		
		int i = 0;
		
		for(Place place : this.sortedPlaces) {
			
			marks[i++] = place.getMarks();
		}
		return marks;
	}

	@Override
	public void reset() {
		
		for(Place place : this.places) {
			
			place.setMarks(place.getStartMarks());
		}
	}
	
	@Override
	public ErrorMessageObject checkForNegativeMarks() {
		
		for(Place place : this.sortedPlaces) {
			
			if(place.getOriginalStartMarks() < 0) {
				
				return new ErrorMessageObject(Strings.getString(57), place.getId(), place.getOriginalStartMarks() + "");
			}
		}
		return null;
	}
	
	@Override
	public ErrorMessageObject makeConnections() {
		
		for(ModelEdge edge : this.edges) {
			
			Transition transition;
			
			Place place;
			
			// Kante von Transition aus.
			if(edge.source instanceof Transition) { 
				
				transition = (Transition)(edge.source);
				
				// Prüfe, ob die Stelle auch vorhanden ist.
				if(edge.target instanceof Place) {
					
					place = (Place) (edge.target);
					
					transition.addAfter(place, edge);
				//	System.out.println(transition.getAfterAndBefore());
				}
				else { // Falsche Kante.
					
					return new ErrorMessageObject(Strings.getString(38), edge.getId(), "?");
				}
				
				 // Kante von Stelle aus.
			}else if(edge.target instanceof Transition){ 
				
				transition = (Transition)( edge.target);
				
				// Prüfe, ob die Stelle auch vorhanden ist.
				if(edge.source instanceof Place) {
					
					place = (Place) (edge.source);
					
					transition.addBefore(place, edge);
					
					//System.out.println(transition.getAfterAndBefore());
				}
				else { // Falsche Kante.
					
					return new ErrorMessageObject(Strings.getString(38), edge.getId(), "?");
				}
				
			}else {
				// Fehler
				return new ErrorMessageObject(Strings.getString(38), "?", "?");
			}
		}
		return checkForDoubleEdges(); // Prüft noch auf doppelte Kanten.
	}
	
	@Override
	public Place getPlaceById(String id) {
		
		for(Place place : this.places) {
			
			if(place.getId().equals(id)) return place;
		}
		return null;
	}
	
	// Prüft das Petrinetz auf doppelte Kanten.
	// Geht nur die Transitionen durch, denn nur dort ist ein Vergleich möglich.
	private ErrorMessageObject checkForDoubleEdges() {
		
		Place place;
		
		for(Transition transition : this.transitions) {
			
			if((place = comparePlaces(transition.getAfter().toArray())) != null){
				
				return new ErrorMessageObject(Strings.getString(54), transition.getId(), place.getId());
				
			}else if((place = comparePlaces(transition.getBefore().toArray())) != null) {
				
				return new ErrorMessageObject(Strings.getString(54), place.getId(), transition.getId()); 
			}
		}
		return null;
	}
	
	/**
	 *  Gibt, falls vorhanden, eine doppelt angesteuerte Stelle an.
	 * @param places
	 * @return place
	 * . Falls gefunden, wird die erste gefundene, doppelt angesteuerte Stelle zurückgegeben. Sonst null.
	 */
	private Place comparePlaces(Object[] places) {
		
		for(int i = 0; i < places.length - 1; i++) {
		
			for(int j = i + 1; j < places.length; j++) {
			
				if(places[i] == places[j]) return (Place) places[i]; // Abbruch wegen doppelter Kante!
			}
		}
		return null;
	}

	@Override
	public ErrorMessageObject checkForDuplicates(boolean idOrCo) {
		
		GraphItem[] allItems = getAllItemsArray(true);
		
		for(int i = 0; i < allItems.length - 1; i++) {
			
			for(int j = i + 1; j < allItems.length; j++) {
				
				if(idOrCo && (allItems[i].getId().equals(allItems[j].getId()))) {
					
					return new ErrorMessageObject(Strings.getString(36), allItems[i].getId(), allItems[j].getId()); // Fehlermeldung: "Id-Duplikat"
				}
				// Vergleiche die Places und Transitions auf gleiche Koordinaten. Kanten sind ausgenommen.
				if(!idOrCo && (!(allItems[i] instanceof ModelEdge) && !(allItems[j] instanceof ModelEdge) && allItems[i].getX() == allItems[j].getX() && allItems[i].getY() == allItems[j].getY())) {
					
					return new ErrorMessageObject(Strings.getString(37), allItems[i].getId(), allItems[j].getId()); // Fehlermeldung: "Koordinaten-Duplikat"
				}
			}
		}
		return null;
	}	

	// Prüft, ob eine Id bereits vorhanden ist. Gibt die Id zurück, falls nicht.
	private String checkNewId(GraphItem[] allItems, String idPraefix, int idInt) {
		
		String newId = idPraefix + idInt;
		
		for(int i = 0; i < allItems.length; i++) {
			
			if(allItems[i].getId().equals(newId)) {
			
				return checkNewId(allItems, idPraefix, idInt + 1);
			}
		}
		return newId;
	}
	
	@Override
	public boolean containsId(String id) {
		
		for(GraphItem item : getAllItemsArray(true)) {
			
			if(item.getId().equals(id)) {
				
				return true;
			}
		}
		return false;
	}
	
	@Override
	public String getAutoId(String idPraefix) {
		
		return checkNewId(getAllItemsArray(true), idPraefix, 0);
	}
	
	@Override
	public GraphItem[] getAllItemsArray(boolean withEdges) {
		
		int len = this.sortedPlaces.length + this.transitions.size();
		
		if(withEdges) len += this.edges.size();
		
		GraphItem[] allItems = new GraphItem[len];
		
		int i = 0;
		
		for(GraphItem item : this.sortedPlaces) {
		
			allItems[i] = item;
			
			i++;
		}
		
		for(GraphItem item : this.transitions) {
		
			allItems[i] = item;
			
			i++;
		}
		
		if(withEdges) {
		
			for(GraphItem item : this.edges) {
			
				allItems[i] = item;
				
				i++;
			}
		}
		return allItems;
	}

	// Wurde eine Stelle hinzugefügt, muss noch sortPlaces() aufgerufen werden.
	@Override
	public void appendPlace(Place place) {
		
		this.places.add(place);
	}
	
	@Override
	public void sortPlaces() {
		
		this.sortedPlaces = new Place[this.places.size()];
		
		// Isoliere die Ids
		String[] ids = new String[this.places.size()];
		
		int j = 0;
		
		for(Place place : this.places) {
		
			ids[j++] = place.getId();
		}
		// Sortiere die Ids
		Strings.sort(ids);
		
		for(int i = 0; i < ids.length; i++) {
			
			this.sortedPlaces[i] = getPlaceById(ids[i]);
		}
	}

	@Override
	public void appendTransition(Transition transition) {
		
		this.transitions.add(transition);
	}
	
	@Override
	public ModelEdge addEdge(GraphItem source, GraphItem target) {
		
		Transition transition;
		
		Place place;
		
		ModelEdge edge = null;
		
		if(source instanceof Transition && target instanceof Place) {
		
			transition = (Transition) source;
			
			place = (Place) target;
			
			// Prüfe, ob die Stelle schon dort vorhanden ist
			for(Place oldPlace : transition.getAfter()) {
			
				if(place == oldPlace) {
				
					this.messageString = Strings.getString(54); // Doppelte Kante!
					
					return null;
				}
			}
			edge = new ModelEdge(getAutoId("a"), nodeId(), transition, place, 1);
			
			edge.setName(edge.getId());
			
			transition.addAfter(place, edge);
			
			this.edges.add(edge);
		
		}else if(source instanceof Place && target instanceof Transition){
			
			transition = (Transition) target;
			
			place = (Place) source;
			
			// Prüfe, ob die Stelle schon dort vorhanden ist
			for(Place oldPlace : transition.getBefore()) {
			
				if(place == oldPlace) {
				
					this.messageString = Strings.getString(54); // Doppelte Kante!
					
					return null;
				}
			}
			edge = new ModelEdge(getAutoId("a"), nodeId(), place, transition, 1);
			
			transition.addBefore(place, edge);
			
			this.edges.add(edge);
		}
		if(edge == null) {
			
			// Fehlermeldung.
			this.messageString = Strings.getString(50);
		}
		
		return edge;
	}

	@Override
	public void appendEdge(ModelEdge edge) {
		
		this.edges.add(edge);
	}

	@Override
	public GraphItem getItemById(String id) {
		
		GraphItem item = getPlaceById(id);
		
		if(item != null) return item;
		
		item = getTransitionById(id);
		
		if(item != null) return item;
		
		item = getEdgeById(id);
		
		if(item != null) return item;
		
		return item;
	}

	private GraphItem getEdgeById(String id) {
		
		for(ModelEdge edge : this.edges) {
		
			if(edge.getId().equals(id)) return edge;
		}
		return null;
	}

	@Override
	public ArrayList<Place> getPlaces() {
		
		return this.places;
	}

	@Override
	public ArrayList<Transition> getTransitions() {
		
		return this.transitions;
	}

	@Override
	public ArrayList<ModelEdge> getEdges() {
		
		return this.edges;
	}

	@Override
	public void setMarks(int[] marks) {
		
		int i = 0;
		
		for(Place place : this.sortedPlaces) {

			place.setMarks(marks[i++]);
		}		
	}
	
	@Override
	public Place[] getSortedPlaces() {
		
		return this.sortedPlaces;
	}

	@Override
	public boolean originalMarks() {
		
		for(Place place : this.sortedPlaces) {
		
			if(!(place.getMarks() == place.getOriginalStartMarks())) {
				
				return false;
			}
		}
		return true;
	}
	
	private Transition getTransitionById(String id) {
		
		for(Transition transition : this.transitions) {
		
			if(transition.getId().equals(id)) return transition;
		}
		return null;
	}
	
	@Override
	public String nodeId() {
		
		return "" + this.idInt++;
	}
	
	@Override
	public GraphItem getPetriItemByBaseId(String baseId) {
		
		for(GraphItem item : getAllItemsArray(true)) {
			
			if(item.BASE_ID.equals(baseId)) return item;
		}
		return null;
	}
	
	/**
	 * Gibt die Elemente des Petrinetzes auf der Konsole aus.
	 */
	public void printKonsole() {
		
		System.out.println("\n---Petrinet.printKonsole()---");
		
		String klasse, zusatz = "";
		
		for(GraphItem item : getAllItemsArray(true)) {
		
			if(item instanceof Place) {
			
				klasse = "Place";
			
			}else if(item instanceof Transition) {
			
				klasse = "Transition";
				
				zusatz = "\n" + ((Transition) item).getAfterAndBefore();
			
			}else {
			
				klasse = "ModelEdge";
				
				ModelEdge edge = (ModelEdge)item;
				
				zusatz = ", Source.id: " + edge.source.getId() + "|" + edge.BASE_ID + ", Target.id: " + edge.target.getId() + "|" + edge.target.BASE_ID;
			}
			System.out.println(klasse + ", id: " + item.getId() + ", BASE_ID: " + item.BASE_ID + zusatz);
		}
	}

	@Override
	public String getMessageString() {
		
		String str = this.messageString;
		
		this.messageString = null;
		
		return str;
	}

	@Override
	public void getGreaterXY() {
		
		// Nur Stellen und Transitonen sind interessant.
		GraphItem items[] = getAllItemsArray(false);
		
		if(items.length == 0) return;
		
		// Setze einen einzelnen Knoten mittig.
		double x = 600;
		
		double y = -600;
		
		if(items.length == 1) {
			
			
			items[0].setPosition(x, y);
			
			return;
		}
		// berechne die maximalen und minimalen X und Y-Werte.
		double greatestX = items[0].getX();
		
		double smallestX = items[0].getX();
				
		double smallestY = items[0].getY(); 
		
		double greatestY = items[0].getY();
		
		GraphItem itemOfSmallestX = items[0];
		
		GraphItem itemOfBiggestY = items[0];
		
		for(GraphItem item : items) {
			
			x = item.getX();
			
			y = item.getY();
			
			if(x > greatestX) greatestX = x;
			
			else if(x < smallestX) {
			
				smallestX = x;
				
				itemOfSmallestX = item;
			}
			if(y > greatestY) {
				
				greatestY = y;
				
				itemOfBiggestY = item;
			}
			else if(y < smallestY) smallestY = y;
		}
		// berechne die maximalen Abstände:
		double maxDistance = greatestX- smallestX;
		
		double yDistance = greatestY - smallestY;
		
		if(maxDistance < yDistance) maxDistance = yDistance; // maxDistance enthält nur den größten Abstand.
		
		int minDistance = 1000; // Diese Zahl besagt, mit welchem Abstand die Knoten mit der größten Differenz bei x oder y gespeichert werden.
		
		double faktor = minDistance / maxDistance;
		
		// Berechne die Distanz so, dass das item mit dem kleinsten x-Wert bei x = 100 landet, ensprechendes für y = -100
		double subX = itemOfSmallestX.getX() * faktor - 100;
		
		double subY = itemOfBiggestY.getY() * faktor + 100;
		
		for(GraphItem item : items) {
			
			System.out.print("Alt-x: " + item.getX() + " Alt-y: " + item.getY());
			
			item.setPosition((int) (item.getX() * faktor - subX), (int) (item.getY() * faktor - subY));
			
			System.out.println(", Neu-x: " + item.getX() + " Neu-y: " + item.getY());
		}
	}

	@Override
	public boolean isEdited() {
		
		return this.edited;
	}

	@Override
	public void setEdited(boolean edited) {
		
		this.edited = edited;
	}
}
