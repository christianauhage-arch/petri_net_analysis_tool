package main;

import javax.swing.JOptionPane;
import gui.PetriGraph;
import gui.ToolBar;
import interfaces.GraphItem;
import interfaces.Petrinet;
import petri_model.ModelEdge;
import petri_model.Place;
import petri_model.Transition;
import statics.Strings;

/**
 * Stellt die Verbindung zwischen {@link gui.ToolBar}, {@link gui.PetriGraph} und {@link interfaces.Petrinet} bereit.
 * Nötig für den Editor-Modus.
 */
public class ToolBarConnectPetri {

	private final ToolBar toolBar;
	
	private final Petrinet petrinet;
	
	private final PetriGraph petriGraph;
	
	private final Controller controller;
	
	// Das vom Nutzer ausgewählte Graphen-Element des Petrinetzes.
	private GraphItem markedItem;
	
	// Der vom Nutzer ausgewählte Knoten, welcher beim Markieren einer Kante als Ursprungsknoten dienen soll,
	// bzw. vom dem aus eine neue Kante gelegt werden soll.
	private GraphItem edgeSource;
	
	// Steht dafür, ob eine neue Stelle, Transition oder Kante erstellt werden soll (abhängig vom in der Toolbar gedrücktem Knopf ( im EditorMode)).
	// 0: Keine Aktion, ermöglicht die Auswahl eines Knotens.
	// 1: neue Stelle
	// 2: neue Transition
	// 3: neue Kante. Mit Klick auf zunächst Ursprungsknoten, dann Zielknoten.
	// 4: Kante markieren. Klick wie 3. 
	// Markierte Elemente können editiert und gelöscht werden.
	private int actionMode = 0;
	
	/**
	 * Der Konstruktor der Klasse.
	 * @param {@link Controller}
	 * @param {@link gui.PetriGraph}
	 */
	public ToolBarConnectPetri(Controller controller, PetriGraph petriGraph) {
		
		this.controller = controller;
		
		this.toolBar = controller.getOuterFrame().getToolBar();
		
		this.petriGraph = petriGraph;
		
		this.petrinet = petriGraph.getPetrinet();
		
		// Übernehme, falls vorhanden, die Markierung einer Stelle vom normalen Modus.
		this.markedItem = this.controller.getCurrentTab().getPetriConnectReach().getMarkedPlace();
	}
	
	/**
	 * Diese Funktion wird von{@link gui.PetriGraphListener#mouseReleased(java.awt.event.MouseEvent)} aufgerufen.
	 * @param xPos
	 * @param yPos
	 */
	public void newElement(double xPos, double yPos) {
		
		switch(this.actionMode) {
		
		case 1: addPurePlace(xPos, yPos); break;
		
		case 2: addPureTransition(xPos, yPos);
		}
	}
	
	// Eine alleinstehende Transition wird hinzugefügt.
	private void addPureTransition(double xPos, double yPos) {
		
		// Auto-id erstellen.
		String autoId = this.petrinet.getAutoId("t");
		
		// Transition erstellen mit autoId und BASE_ID.
		Transition transition = new Transition(autoId, this.petrinet.nodeId());
		
		transition.setName(autoId);
		
		transition.setPosition(xPos, yPos);
		
		this.petrinet.appendTransition(transition);
		
		// autoId für Id-Field und Name-Field.
		this.toolBar.getIdField().setText(autoId);	
		
		this.toolBar.getNameField().setText(autoId);
		
		this.controller.getCurrentTab().setIdFieldString(autoId);
		
		this.controller.getCurrentTab().setNameFieldString(autoId);
		
		// Eventuell Style anpassen.
		this.petriGraph.resizeTransitions();
		
		// grafisch hinzufügen.
		this.petriGraph.addPureTransition(transition);
		
		// Änderung im EG.
		this.controller.updateEG();
		
		// Eine neues Element ist automatisch markiert, da davon auszugehen ist, das der Nutzer es editieren will.
		setMarkedItem(transition);
		
		// Vermerke, dass dieses Petrinetz editiert wurde.
		edited();
	}

	/**
	 *  Vermerkt, dass das Petrinetz editiert wurde. (Ausnahme ist die Änderung der Markenanzahl. Die wird in der Statusleiste extra angezeigt.)
	 */
	private void edited() {
		
		if(!this.petrinet.isEdited()) {
			
			this.petrinet.setEdited(true);
			
			// Statusleiste ergänzen.
			this.controller.statusLineAddition();
		}		
	}

	/*
	 * Fügt einen Knoten hinzu  mit entsprechenden Koordinaten.
	 * Ohne Namen und Marken.
	 * Die Id wird zunächst automatisch erstellt und in der Toolbar sowohl als Id als auch als Name angezeigt.
	 * @param xPos
	 * Die geplante Position, wie sie z.B. in eine Pnml-Datei gehört.
	 * @param yPos
	 * s.o.
	 */
	private void addPurePlace(double xPos, double yPos) {
		
		// Erstelle automatisch eine Id.
		String autoId = this.petrinet.getAutoId("p");	
		
		// Erstelle Place.
		Place place = new Place(autoId, this.petrinet.nodeId());
		
		place.setName(autoId);
		
		place.setPosition(xPos, yPos);
		
		// autoId für Id-Field und Name-Field.
		this.toolBar.getIdField().setText(autoId);	
		
		this.toolBar.getNameField().setText(autoId);
		
		this.controller.getCurrentTab().setIdFieldString(autoId);
		
		this.controller.getCurrentTab().setNameFieldString(autoId);
		
		this.petrinet.appendPlace(place);
		
		// Sortierter Array für die Stellen. Muss immer korrekt sein.
		this.petrinet.sortPlaces();

		// Grafisch hinzufügen.
		this.petriGraph.addPurePlace(place);
		
		// Hier geschieht die Einfärbung und die Manipulation der Nutzer-Markierung.
		this.petriGraph.highlightPlace(place, this.controller.getCurrentTab().getPetriConnectReach().getMarkedPlace());

		setMarkedItem(place);
		
		this.controller.updateEG();
		
		edited();
	}
	
	/**
	 * 
	 * @param item
	 * {@link interfaces.GraphItem}
	 */
	public void setMarkedItem(GraphItem item) {
		
		// Fallunterscheidung.
		
		// Neue Kante.
		if(this.actionMode == 3) newEdge(item);
		
		// Kante Markieren.
		else if(this.actionMode == 4) markEdge(item);	
		
		 // Neue Markierung ist Stelle. Deshalb muss auch die Markierung PetriConnectReach mitbehandelt werden.
		else if(item instanceof Place) {
			
			Place newMark = (Place) item;
			
			// Alte Nutzer-Markierung war auch Stelle
			if(this.markedItem instanceof Place) {
				
				// Die Stelle war vorher nutzer-markiert und soll es jetzt nicht mehr sein.
				if(!this.petriGraph.highlightPlace(newMark, this.controller.getCurrentTab().getPetriConnectReach().getMarkedPlace())) {
					
					this.markedItem = null; 
					
				}else {// Die Stelle war vorher nicht nutzer-markiert und wird jetzt markiert.
					
					this.markedItem = item; 
					
					// Dies ist wichtig, falls der Editor-Modus verlassen wird.
					this.controller.getCurrentTab().getPetriConnectReach().setMarkedPlace(newMark);
				}
				 // Alte Markierung war null
			}else if(this.markedItem == null) {
				
				// Nutzer-Markierung setzen.
				this.petriGraph.highlightPlace(newMark, null);
				
				this.markedItem = item;
				
				this.controller.getCurrentTab().getPetriConnectReach().setMarkedPlace(newMark);
				
				 // Alte Markierung war Transition oder Kante.
			}else if(this.markedItem instanceof Transition || this.markedItem instanceof ModelEdge) {
				
				// Setze die Nutzer-Markierung
				this.controller.getCurrentTab().getPetriConnectReach().setMarkedPlace(newMark);
				
				// Alte Nutzer-Markierungen löschen.
				unsetMarkedItem();
				
				// Nutzer-Markierung auf die Stelle setzen.
				this.petriGraph.highlightPlace(newMark, null);
				
				this.markedItem = item;
			}
			// Neue Markierung wird Transition.
		}else if(item instanceof Transition) { 
			
			Transition transition = (Transition) item;
			
			// Alte Nutzer-Markierung löschen.
			unsetMarkedItem();
			
			// Alte Markierung war Stelle oder null oder Kante.
			if(this.markedItem instanceof Place || this.markedItem == null || this.markedItem instanceof ModelEdge) {
				
				this.petriGraph.setTransitionRed(transition, true);
				
				this.markedItem = item;
				
				// Alte Markierung war Transition.
			}else if(this.markedItem instanceof Transition) { 
				
				// Demarkieren.
				if(this.markedItem == transition) {
					
					this.markedItem = null;
					
				}else { // Andere Transtion wird nutzer-markiert.
					
					this.petriGraph.setTransitionRed(transition, true);
					
					this.markedItem = transition;
				}				
			}
			// Zum Zurücksetzen der Markierung.
		}else if(item == null) { 
			
			// Transition oder Kante war markiert: Markierung muss aufgehoben werden.
			if(this.markedItem instanceof Transition || this.markedItem instanceof ModelEdge) {
				
				// Löschen der alten Markierung
				unsetMarkedItem();
				
			}// Ist this.markedItem ein Place oder ModelEdge muss weiter nichts unternommen werden.
			this.markedItem = null;
		}
		// JTextFields für Id und Name im Editor updaten().
		setTextFields();
	}
	
	/**
	 * Liest die Id aus dem JTextField und setzt sie für das Graph-Element.<br>
	 * Prüft die Id auf Duplikat.
	 */
	public void setIdFromField() {
		
		// Es muss ein Element nutzer-markiert sein.
		if(this.markedItem != null) {
			
			String id = this.toolBar.getIdField().getText();
			
			if(id != null && !id.isEmpty()) {
				
				// Id ist schon vergeben.
				if(this.petrinet.containsId(id)) {
					
					// Fehler im Dialog anzeigen.
					JOptionPane.showMessageDialog(this.controller.getOuterFrame(), Strings.getString(36), Strings.getString(32), JOptionPane.ERROR_MESSAGE);
					
				}else { // Id in Ordnung.
					
					this.markedItem.setId(id);
					
					this.controller.getCurrentTab().setIdFieldString(id);
					
					edited();
					
					if(this.markedItem instanceof Transition) {
						
						// Durch die Idänderung kann sich die Max-Größe der grafischen Transitionen ändern.
						this.petriGraph.resizeTransitions();
						
						this.petriGraph.updateTransitions();
						
						// Markierungs-Style.
						this.petriGraph.setTransitionRed((Transition)this.markedItem, true);
						
					}else if(this.markedItem instanceof Place) {
						
						// Weil die Reihenfolge der Stellen im EG nach id alphabetisch sein soll, müssen die Stellen neu sortiert werden.
						this.petrinet.sortPlaces();
						
						this.controller.updateEG();
						
					}else if(this.markedItem instanceof ModelEdge) {
						
						this.petriGraph.updateEdge((ModelEdge) this.markedItem);
					}
				}
			}
		}
	}
	
	/**
	 * Liest den Namen aus dem JTextField und setzt ihn für das markierte Graph-Element.
	 */
	// Siehe auch setIdFromField()
	public void setNameFromField() {
		
		if(this.markedItem == null)  return;
		
		String name = this.toolBar.getNameField().getText();
		
		this.markedItem.setName(name);
		
		this.controller.getCurrentTab().setNameFieldString(name);
		
		edited();
		
		if(this.markedItem instanceof Transition) {
			
			this.petriGraph.resizeTransitions();
			
			this.petriGraph.updateTransitions();
			
			this.petriGraph.setTransitionRed((Transition)this.markedItem, true);
			
		}else if(this.markedItem instanceof ModelEdge) {
			
			this.petriGraph.updateEdge((ModelEdge) this.markedItem);
			
		}else this.petriGraph.updatePlaces(); // this.markedItem ist Place.
	}
	
	
	/**
	 * Setzt die Aktion des Editors.
	 * @param actionMode
	 * @return
	 * true, falls der Modus gesetzt wurde, false sonst.
	 */
	public boolean setActionMode(int actionMode) {
		
		this.toolBar.unmarkButtons();

		// Wurde der Aktions-Modus gesetzt?
		boolean set = true;
		
		if(actionMode >= 0 && actionMode < 5) { // Möglicher Bereich.
			
			if(this.actionMode == actionMode) { // Wenn ==, soll der Modus wieder aufgehoben werden.
				
				this.actionMode = 0;
				
				set = false;
				
			}else this.actionMode = actionMode;
		}
		// Eine eventuell ausgewählter Ursprungsknoten für eine Kante muss gelöscht werden.
		this.edgeSource = null;
		
		return set;
	}

	/**
	 * Getter-Funktion.
	 * @return boolean
	 */
	public int getActionMode() {
		
		return this.actionMode;
	}

	/*
	 * Verfolgt den Zweck, eine neue Kante hinzuzufügen.
	 * Dabei ist zunächst der Klick auf den Ursprungsknoten nötig. Dieser wird in this.edgeSource gespeichert.
	 * Nach einem weiteren Klick auf einen Knoten wird die Kante hinzugefügt, sofern dies erlaubt ist.
	 * @param item
	 * interfaces.GraphItem
	 */ 
	private void newEdge(GraphItem item) {
		
		if(item instanceof ModelEdge || item == null) return;
		
		// Bedeutet: Es wurde zwecks neuer Kante noch keine Stelle oder Transition angeklickt.
		if(this.edgeSource == null) { 
			
			// Ursprungknoten vermerken.
			this.edgeSource = item;
			
			// Ausgabe-String erstellen.
			String itemClass;
			
			if(item instanceof Place) itemClass = Strings.getString(48);
			
			else itemClass = Strings.getString(49);
			
			this.controller.getCurrentTab().setInfoText(Strings.getString(47) + itemClass + " " + item.getId() + ".");
			
		}else { // Neue Kante könnte erstellt werden.
			
			ModelEdge edge = this.petrinet.addEdge(edgeSource, item); // Hier wird auch auf Korrektheit geprüft.
			
			if(edge != null) { // Kante erfolgreich eingefügt.
				
				// autoId für Id-Field und Name-Field.
				String autoId = edge.getId();
				
				this.toolBar.getIdField().setText(autoId);	
				
				this.toolBar.getNameField().setText(autoId);
				
				this.controller.getCurrentTab().setIdFieldString(autoId);
				
				this.controller.getCurrentTab().setNameFieldString(autoId);
				
				this.petriGraph.addNewEdge(edge);
				
				this.petriGraph.updateEdge(edge);
				
				// Kante wird grafisch nutzer-markiert.
				this.petriGraph.setEdgeRed(edge, true);
				
				this.controller.updateEG();
				
				// Eventuell markiertes Item demarkieren.
				unsetMarkedItem();
				
				this.markedItem = edge;	
				
				edited();
				
			}else { // Aktion nicht korrekt.
				
				this.controller.getCurrentTab().setInfoText(this.petrinet.getMessageString() + " " + Strings.getString(52));
			}
			// edgeSource freigeben.
			this.edgeSource = null;
		}			
	}	
	
	/**
	 *  Regelt insgesamt die grafische Demarkierung im Editor-Modus.
	 */
	public void unsetMarkedItem() {
		
		if(this.markedItem instanceof Place) {
			
			// Damit wird die Markierung der Stelle zurückgesetzt.
			this.petriGraph.highlightPlace((Place) this.markedItem, (Place) this.markedItem); 
			
			 // Beziehung zum normalen Modus.
			this.controller.getCurrentTab().getPetriConnectReach().setMarkedPlace(null); 
			
		}else if(this.markedItem instanceof Transition) {
			
			this.petriGraph.setTransitionRed((Transition) this.markedItem, false);
			
		}else if(this.markedItem instanceof ModelEdge) {
			
			this.petriGraph.setEdgeRed((ModelEdge) this.markedItem, false);
		}
	}	
	
	/*
	 * Verfolgt den Zweck, die Nutzer-Markierung einer Kante zu setzen.
	 * Dabei ist zunächst der Klick auf den Ursprungsknoten nötig. Dieser wird in this.edgeSource gespeichert.
	 * Nach einem Klick auf den Zielknoten wird die Kante, falls vorhanden, markiert.
	 * @param item
	 * interfaces.GraphItem
	 */ 
	private void markEdge(GraphItem item) {
		
		// Setze den String, um das Graph-Element ausgeben zu könnnen.
		String itemClass;
		
		if(item instanceof Place) itemClass = Strings.getString(48); 
		
		else itemClass = Strings.getString(49);
		
		// Noch kein Ursprungsknoten gesetzt.
		if(this.edgeSource == null) {
			
			this.edgeSource = item; 
			
			this.controller.getCurrentTab().setInfoText(Strings.getString(47) + itemClass + " " + item.getId() + ".");
			
			// Auf den gleichen Knoten zweimal geklickt zwecks Demarkierung.
		}else if(this.edgeSource == item){
			
			// Markierung des ersten Knotens wieder aufheben.
			this.edgeSource = null; 
			
			this.controller.getCurrentTab().setInfoText(Strings.getString(52));
			
		}else { // Versuche, die Kante zu markieren.
			 // Kanten durchgehen.
			for(ModelEdge edge : this.petrinet.getEdges()) {
				
				// Kante gefunden.
				if(edge.source == this.edgeSource && edge.target == item) {
					
					// Alte Nutzer-Markierung aufheben.
					unsetMarkedItem();
					
					this.markedItem = edge;
					
					this.controller.getCurrentTab().setInfoText(Strings.getString(51) + itemClass + " " + item.getId() + ".");
					
					// Freigeben.
					this.edgeSource = null;
					
					this.petriGraph.updateGraph();
					
					// Grafische Markierung.
					this.petriGraph.setEdgeRed(edge, true);
					
					return;
				}
			}
			
			// Markierung des ersten Knotens wieder aufheben, da kein passender Knoten gefunden wurde.
			this.edgeSource = null; 
			
			this.controller.getCurrentTab().setInfoText(Strings.getString(55) + " " + Strings.getString(52));
		}
	}
	
	/**
	 * Löscht ein vom Nutzer im Editor-Modus markiertes Graph-Element samt eventuell dazugehöriger Kanten.
	 */
	public void deleteElement() {
		
		if(this.markedItem == null) return;
		
		// Löschung im Petrinet-Modell.
		this.petrinet.deleteElement(this.markedItem);
		
		edited();
		
		if(this.markedItem instanceof ModelEdge) {
			
			this.petriGraph.removeEdge(this.markedItem.BASE_ID);
			
		}else if(this.markedItem instanceof Place) {
			
			this.petriGraph.removePlace(this.markedItem.BASE_ID);
			
		}else if(this.markedItem instanceof Transition) {
			
			this.petriGraph.removeTransition(this.markedItem.BASE_ID);
		}
		// Nutzer-Markierung entfällt dann.
		this.markedItem = null;
		
		setTextFields();
		
		this.controller.updateEG();
	}
	
	/**
	 * Setzt den Text der JTextFields für Id und Name im Editor-Modus.<br>
	 * Löscht diesen auch, falls kein Graph-Element vom Nutzer markiert ist.
	 */
	public void setTextFields() {
		
		String id = "";
		
		String name = "";
		
		if(this.markedItem != null) {
			
			id = this.markedItem.getId();
			
			name = this.markedItem.getName();
		}
		this.toolBar.getIdField().setText(id);
		
		this.toolBar.getNameField().setText(name);
	}

	/**
	 * Getter-Funktion.
	 * @return {@link interfaces.GraphItem}
	 */
	public GraphItem getMarkedItem() {
		return this.markedItem;
	}
	
/**
 * Verändert, falls möglich, das Kantengewicht einer Kante im Petrinetz.<br>
 * Voraussetzung ist, dass markierte Element im Controller vorher auf ModelEdge geprüft wurde.
 * Gibt im Erfolgsfall true zurück. Wird versucht, das Kantengewicht von &lt;2 herabzusetzen, wird false zurückgegeben.
 * @return boolean
 */
	public boolean changeWeight(boolean plus) {
		
		ModelEdge edge = (ModelEdge) this.markedItem;
		
		if(plus || edge.getWeight() > 1) {
			edge.changeWeight(plus);
			
			this.petriGraph.updateEdge(edge);
			
			edited();
			
			return true;
		}
		return false;
	}
}
