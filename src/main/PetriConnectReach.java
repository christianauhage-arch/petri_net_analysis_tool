package main;


import gui.ReachabilityGraphView;
import gui.PetriGraph;
import interfaces.GraphItem;
import interfaces.Petrinet;
import petri_model.Place;
import petri_model.Transition;
import reachability_model.ReachabilityEdge;
import reachability_model.ReachabilityGraph;
import reachability_model.ReachabilityNode;
import statics.Strings;

/**
 * Dient der Interaktion zwischen Petrinetz und EG sowohl im Modell als auch grafisch.
 */
public class PetriConnectReach {
	
	// Das Petrinetz
	private final Petrinet petrinet;
	
	// Die grafische Darstellung des Petrinetzes.
	private final PetriGraph petriGraph;
	
	// Der partielle EG
	private ReachabilityGraph reachabilityGraph;
	
	// Die grafische Darstellung des partiellen EG.
	private ReachabilityGraphView reachabilityGraphView;
	
	// Die potenziell durch den Nutzer markierte Stelle (Hier zwecks Änderung der Markenanzahl).
	private Place markedPlace;
	
	/**
	 * Der Konstruktor der Klasse.
	 * @param {@link interfaces.Petrinet}
	 * @param {@link gui.PetriGraph}
	 */
	public PetriConnectReach(Petrinet petrinet, PetriGraph petriGraph) {
		
		this.petrinet = petrinet;
		
		this.petriGraph = petriGraph;
	}
	
	/**
	 * Realisiert den Klick auf eine Stelle oder Transition im PetriGraph außerhalb des Editor-Modus.<br>
	 * Sorgt für eine eventuelle Anpassung des partiellen EG.
	 * @param id
	 * Die Id des Graph-Elements (Stelle oder Transition) im Petrinetz. Hier wird die GraphItem.BASE_ID genutzt.
	 */
	public void onPetriGraphItemClicked(String id) {
		
		// Das angeklickte GraphItem im Petrinetz.
		GraphItem item = this.petrinet.getPetriItemByBaseId(id);
		
		if(item instanceof Transition) {
			
			Transition transition = (Transition) item;
			
			// Die Transition ist aktiviert.
			if(transition.transitable()) {
				
				// Hier muss der EG angepasst werden.
				ReachabilityNode reachabilityNode1 = new ReachabilityNode(this.petrinet);  // Das Petrinetz vor dem Transit.
				
				// Schalte die Transition.
				transition.transit();
				
				ReachabilityNode reachabilityNode2 = new ReachabilityNode(this.petrinet); // Das Petrinetz nach dem Transit.
				
				// EG-Knoten noch nicht vorhanden und muss hinzugefügt werden.
				if(this.reachabilityGraph.containsReachabilityNode(reachabilityNode2) == null) {
					
					// Knoten hinzufügen.
					this.reachabilityGraph.addReachabilityNode(reachabilityNode2);
					
					// Kante hinzufügen.
					ReachabilityEdge reachabilityEdge = this.reachabilityGraph.addReachabilityEdge(reachabilityNode1, reachabilityNode2, item.getId(), transition.getName());
					
					// Knoten und Kante in der grafischen Darstellung hinzufügen.
					this.reachabilityGraphView.addNode(reachabilityNode2, reachabilityEdge);
					
				}else {// Knoten ist bereits vorhanden.
					
					// Prüfe, ob bereits eine Kante vorhanden ist.
					
					// Hier bekommt die ReachabilityEdge noch keine ID. Nur zum Testen auf Vorhandensein.
					ReachabilityEdge reachabilityEdge = this.reachabilityGraph.createReachabilityEdge(reachabilityNode1, reachabilityNode2, transition.getId(), transition.getName());
					
					// EG-Knoten noch nicht vorhanden.
					if(!this.reachabilityGraph.containsReachabilityEdge(reachabilityEdge)) {
						
						// Finde den Originalknoten im ReachabilityGraph durch Vergleich mit reachabilityNode2.
						for(ReachabilityNode originalNode : this.reachabilityGraph.getReachabilityNodesArray()) {
							
							// Knoten gefunden.
							if(originalNode.ID.equals(reachabilityNode2.ID)) {
								
								reachabilityNode2 = originalNode;
								
								break;
							}			
						}
						// Hier wird reachabilityEdge auch eine Id zugewiesen.
						reachabilityEdge = this.reachabilityGraph.addReachabilityEdge(reachabilityNode1, reachabilityNode2, item.getId(), transition.getName());

						// Grafisch hinzufügen.
						this.reachabilityGraphView.addEdge(reachabilityEdge);
						
					}else { // Knoten und Kante sind schon vorhanden, also nur neu färben.
						
						for(ReachabilityEdge aE : this.reachabilityGraph.getReachabilityEdges()) {
							
							// Richtige Kante gefunden!
							if(aE.SOURCE.ID.equals(reachabilityEdge.SOURCE.ID) && aE.TARGET.ID.equals(reachabilityEdge.TARGET.ID) && aE.TRANSITION_ID.equals(reachabilityEdge.TRANSITION_ID)) {
								
								this.reachabilityGraphView.colorGraph(aE, this.reachabilityGraphView.getEdge(aE.ID), this.reachabilityGraphView.getNode(aE.TARGET.ID));
							}
						}
					}
				}
				this.petriGraph.updateGraph();
			}
			
		}else if(item instanceof Place) {
			
		    Place place = (Place) item;
		    
		    // Markierung zwecks Veränderung der Markenanzahl wird gesetzt...
			if(this.petriGraph.highlightPlace(place, this.markedPlace))	this.markedPlace = place;
			
			else this.markedPlace = null; // oder aufgehoben.
		}
	}
	
	/**
	 * Sucht den ReachabilityNode des EG heraus, stellt die entsprechende Markierung im Petrinetz her und setzt den farblich markierten Knoten im EG.
	 * @param id
	 * Das Id des Graph-Elements im EG.
	 */
	public void onReachGraphItemClicked(String id) {
		
		ReachabilityNode reachabilityNode = null;
		
		// ModellKnoten raussuchen.
		for(ReachabilityNode rN : this.reachabilityGraph.getReachabilityNodesArray()) {
			
			if(rN.ID.equals(id)) {
				
				reachabilityNode = (ReachabilityNode) rN;
				
				break;
			}
		}
		// Kein Knoten gefunden. Kann eigentlich nicht sein.
		if(reachabilityNode == null) return;
		
		// Markierung im Petrinetz setzen.
		this.petrinet.setMarks(reachabilityNode.getIntMarks());
		
		this.petriGraph.updateGraph();
		
		this.reachabilityGraphView.resetColor();
		
		// Setze den roten Knoten im ReachabilityGraphView.
		this.reachabilityGraphView.redNode = reachabilityNode;
		
		// Regele den Style im EG.
		
		// Die CSS-Klasse
		String clas = null;
		
		if(reachabilityNode.isStart()) {
			
			if(reachabilityNode.isM()) clas = "startMRed";
			
			else clas = "startRed";
			
		}else if(reachabilityNode.isM()) clas = "mRed";
		
		else if(reachabilityNode.isM2()) clas = "m2Red";
		
		else clas = "red";
		
		this.reachabilityGraphView.getNode(reachabilityNode.ID).setAttribute(Strings.UI_CLASS, clas);
	}

	/**
	 * Getter-Funktion.
	 * @return {@link interfaces.Petrinet}
	 */
	public Petrinet getPetrinet() {
		
		return this.petrinet;
	}
	
	/**
	 * Setter-Funktion
	 * @param {@link reachability_model.ReachabilityGraph}
	 */
	public void setReachabilityGraph(ReachabilityGraph graph) {
		
		this.reachabilityGraph = graph;
	}
	
	/**
	 * Setter-Funktion
	 * @param {@link gui.ReachabilityGraphView}
	 */
	public void setReachGraph(ReachabilityGraphView graph) {
		
		this.reachabilityGraphView = graph;
	}
	
	/**
	 * Getter-Funktion
	 * @return {@link gui.ReachabilityGraphView}
	 */
	public ReachabilityGraphView getReachGraph() {
		
		return this.reachabilityGraphView;
	}

	/**
	 * Getter-Funktion
	 * @return {@link gui.PetriGraph}
	 */
	public PetriGraph getPetriGraph() {
		
		return this.petriGraph;
	}
	
	/**
	 * Gibt die in der grafischen Darstellung markierte Stelle zurück.
	 * @return {@link petri_model.Place}
	 */
	public Place getMarkedPlace() {
		
		return this.markedPlace;
	}

	/**
	 * Setter-Funktion für die markierte Stelle.
	 * @param {@link petri_model.Place}
	 */
	public void setMarkedPlace(Place place) {
		
		this.markedPlace = place;		
	}
}
