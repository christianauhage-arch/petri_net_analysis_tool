package gui;

import java.util.ArrayList;
import org.graphstream.graph.Edge;
import org.graphstream.graph.Node;
import org.graphstream.graph.implementations.MultiGraph;
import org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Units;
import org.graphstream.ui.spriteManager.Sprite;
import org.graphstream.ui.spriteManager.SpriteManager;
import statics.Strings;
import interfaces.Petrinet;
import petri_model.ModelEdge;
import petri_model.Place;
import petri_model.Transition;

/**
 * Die grafische Realisierung von {@link petri_model.PetrinetImpl}.
 * Erbt von MultiGraph.
 */
public class PetriGraph extends MultiGraph{

	private final Petrinet petrinet;

	private final SpriteManager spriteManager;
	
	private final ArrayList<Node> placeNodes = new ArrayList<Node>();
	
	private final ArrayList<Sprite> placeSprites = new ArrayList<Sprite>();
	
	private final ArrayList<Node> transitionNodes = new ArrayList<Node>();
	
	// Die Edges werden nicht zusätzlich gespeichert.
	
	// Bei der Neu-Erstellung eines Petrinetzes im Editor-Modus werden diese beiden nicht sichtbaren Knoten in gewissem Abstand erzeugt, 
	// um besser die ersten Knoten positionieren zu können.
	private Node borderNode1;

	private Node borderNode2;

	// Faktor zur Skalierung der Transitions-Größe
	private static int TRANSITION_WIDTH_TEMPLATE = 6;
	
	private int transitionWidth;
	
	private static final int TRANSITION_HEIGHT = 20;
	
	// Style-Elemente: 
	
	// Unsichtbare Nodes zur Skalierung s.o.
	private static final String BORDER_NODE_STYLE = "node.borderNode{fill-mode: none;}";
	
	private static final String PLACE_STYLE = "node.place{size: 35px; fill-color: white; stroke-color: orange; stroke-width: 5px; stroke-mode: plain; text-size: 20px; text-offset: 0, -5;}";
	
	private static final String EDGE_STYLE = "edge{fill-color: green; stroke-width: 4px; stroke-mode: plain;}";
	
	// Markierte Kante wird rot dargestellt.
	private static final String EDGE_RED = "edge.red{fill-color: red; stroke-width: 4px; stroke-mode: plain;}";
	
	private static final String SPRITE_LABEL_STYLE = "sprite.placeLabel{fill-mode: none; size: 30px;}";
	
	// Markierte Stelle
	private static final String PLACE_STYLE_HIGHLIGHT = "node.highlight{size: 35px; fill-color: white; stroke-color: red; stroke-width: 5px; stroke-mode: plain; text-size: 20px; text-offset: 0, -5;}";
	
	// Werden zum Setzen der Transitions-Größe verwendet und müssen dafür ergänzt werden (siehe setTransitionSize).
	private static final String TRANSITION_TEMPLATE = "node.transition{shape: box; stroke-mode: plain; fill-color: floralwhite; text-size: 12px; text-offset: 0, -3; size: ";
	
	private static final String TRANSITION_HIGHTLIGHT_TEMPLATE = "node.transition_highlight{shape: box; stroke-mode: plain; fill-color: green; text-size: 12px; text-offset: 0, -3; size: ";
	
	private static final String TRANSITION_RED_TEMPLATE = "node.transitionRed{shape: box; stroke-width : 4px; stroke-mode: plain; stroke-color: red; fill-color: floralwhite; text-size: 12px; text-offset: 0, -3; size: ";
	
	private static final String TRANSITION_RED_HIGHLIGHT_TEMPLATE = "node.transitionRedHighlight{stroke-width: 4px; stroke-color: red; shape: box; stroke-mode: plain; fill-color: green; text-size: 12px; text-offset: 0, -3; size: ";
	
	// Die eigentlichen Variablen für die Transitionen.
	private String transitionStyle;
	
	private String transitionHighlight;
	
	private String transitionRed;
	
	private String transitionRedHighLight;

	/**
	 * Konstruktor von PetriGraph.
	 * @param petrinet
	 * {@link interfaces.Petrinet} ist das abzubildende Petrinetz
	 */
	public PetriGraph(Petrinet petrinet) {
		
		super(null);
		
		this.petrinet = petrinet;
		
		// Größe der Transitionen mittels Style festlegen und den Stylesheet insgesamt erzeugen.
		resizeTransitions();
		
		this.spriteManager = new SpriteManager(this);
		
		createGraph();
	}

	// Zur Erzeugung einer geladenen Pnml-Datei
	private void createGraph() {
		
		// Der GraphStream-Knoten
		Node node;
		
		// Die Marken auf einer Stelle.
		int marks = 0;
		
		// Erzeuge die Stellen
		for(Place place : this.petrinet.getPlaces()) {
			
			node = this.addNode(place.BASE_ID);
			
			placeNodes.add(node);
			
			marks = place.getMarks();
			
			// Marke auf Stelle vorhanden. Also wird sie angezeigt.
			if(marks != 0) node.setAttribute(Strings.UI_LABEL, getMarksString(place));
			
			node.setAttribute("xy", place.getX(), place.getY());
			
			node.setAttribute(Strings.UI_CLASS, "place");
			
			// Sprites erzeugen
			addSpriteForPlace(place);
		}
		
		// Erzeuge die Transitionen.
		for(Transition transition : this.petrinet.getTransitions()) {
			
			node = this.addNode(transition.BASE_ID);
			
			this.transitionNodes.add(node);
			
			node.setAttribute(Strings.UI_LABEL, Strings.getLettering(transition.getId(), transition.getName()));
			
			node.setAttribute("xy", transition.getX(), transition.getY());
			
			if(transition.transitable()) {
				
				// Die Transition ist aktiviert und wird daher hervorgehoben.
				node.setAttribute(Strings.UI_CLASS, "transition_highlight");
				
			}else {
				
				node.setAttribute(Strings.UI_CLASS, "transition");
			}
		}
		
		// Erzeuge die Kanten.
		for(ModelEdge modelEdge : this.petrinet.getEdges()) {
			
		    Edge edge = this.addEdge(modelEdge.BASE_ID, modelEdge.source.BASE_ID, modelEdge.target.BASE_ID, true);
		    
		    String label = Strings.getSquareBracketsString(modelEdge.getId());
		    
		    // Kantengewichte anzeigen, falls größer als 1.
		    if(modelEdge.getWeight() != 1) {
		    	
		    	label = Strings.getLettering(modelEdge.getId(), modelEdge.getName(), modelEdge.getWeight());
		    	
		    }else {
		    	
		    	label = Strings.getLettering(modelEdge.getId(), modelEdge.getName());
		    }
		    
			edge.setAttribute(Strings.UI_LABEL, label);
		}
	}
	
	/**
	 * Grafisches Update der Stellen und Transitionen.<br>
	 * Wird genutzt, um beim Schalten einer Transition die grafische Darstellung anzupassen.
	 */
	public void updateGraph() {
		
		updatePlaces();
		
		updateTransitions();
	}
	
	/**
	 * Update für Id, Name und Kantengewicht nach Nutzereingabe im Editor.
	 * @param modelEdge
	 * {@link petri_model.ModelEdge}. Die zu behandelnde Kante des Modells.
	 */
	public void updateEdge(ModelEdge modelEdge) {
		
		String str = modelEdge.getName();
		
		// Ohne Namen wird nichts angezeigt
		if(str == null) str = "";
		
		// Bei weight == 1 wird das Gewicht nicht angezeigt.
		if(modelEdge.getWeight() == 1) str = Strings.getLettering(modelEdge.getId(), str);
		
		else str = Strings.getLettering(modelEdge.getId(), str, modelEdge.getWeight());
		
		getEdge(modelEdge.BASE_ID).setAttribute(Strings.UI_LABEL, str);
	}
	
	/**
	 * Updates aller Stellen ausgehend vom Modell hin zur grafischen Darstellung.
	 */
	public void updatePlaces() {
		
		int i = 0;
		
		for(Place place : this.petrinet.getPlaces()) {
			
			placeNodes.get(i).setAttribute(Strings.UI_LABEL, getMarksString(place));
			
			// Die Sprites
			placeSprites.get(i++).setAttribute(Strings.UI_LABEL, Strings.getLettering(place.getId(), place.getName(), place.getMarks()));
		}	 
	}
	
	/**
	 * ModelEdge wurde vorher auf Konsistenz geprüft!
	 * @param modelEdge
	 * {@link petri_model.ModelEdge}. Die zu behandelnde Kante des Modells.
	 */
	public void addNewEdge(ModelEdge modelEdge) {
		
		this.addEdge(modelEdge.BASE_ID, modelEdge.source.BASE_ID, modelEdge.target.BASE_ID, true);
		
		// Neue Kanten verlangen auch das grafische Update der Transitionen.
		updateTransitions();
	}
	
	/**
	 * Update der Transitionen ausgehend vom Modell hin zur grafischen Darstellung.
	 */
	public void updateTransitions() {
		
		//Prüfe die Transitionen auf aktivierten Zustand und händele den Style.
		Node node;
		
		int i = 0;
		
		for(Transition transition : this.petrinet.getTransitions()) {
			
			// Die Transitionen des Modells und der grafischen Darstellung werden immer parallel hinzugefügt oder gelöscht. Daher geht es per i++.
			node = this.transitionNodes.get(i++);
			
			node.setAttribute(Strings.UI_LABEL, Strings.getLettering(transition.getId(), transition.getName()));
			
			node.removeAttribute(Strings.UI_CLASS);
			
			// Transition aktiviert.
			if(transition.transitable()) node.setAttribute(Strings.UI_CLASS, "transition_highlight");
				
			else node.setAttribute(Strings.UI_CLASS, "transition");
		}
	}
	
	// Füge zur Stelle die Beschriftung in Form eines Sprites hinzu.
	private void addSpriteForPlace(Place place) {
		
		// Unabhängige Id für Sprites.
		Sprite sprite = this.spriteManager.addSprite(this.petrinet.nodeId());
		
		sprite.setAttribute(Strings.UI_CLASS, "placeLabel");
		
		sprite.attachToNode(place.BASE_ID);
		
		// 35 px über der Stelle
		sprite.setPosition(Units.PX, 0, 35.0, 0);
		
		sprite.setAttribute(Strings.UI_LABEL, Strings.getLettering(place.getId(), place.getName(), place.getMarks()));
		
		this.placeSprites.add(sprite);
	}
	
	/**
	 * Erzeugung einer grafischen Stelle auf Grund des Modells.
	 * Eine Stelle wird immer solo erstellt.
	 * @param place
	 * {@link petri_model.Place}. Die hinzuzufügende Stelle.
	 */
	public void addPurePlace(Place place) {
		
		// Erstelle den Knoten in GraphStream
		Node n = addNode(place.BASE_ID);
		
		n.setAttribute("layout.weight", 0);
		
		n.setAttribute(Strings.UI_CLASS, "place");
		
		n.setAttribute("xy", place.getX(), place.getY());
		
		this.placeNodes.add(n);
		
		// Beschriftung durch Sprite.
		addSpriteForPlace(place);		
	}
	
	/**
	 * Behandelt nur den Style der Transitionen betreffend transitable (aktiviert?) und Editor-Markierung.
	 * @param transition
	 * {@link petri_model.Transition}. Die zu behandelnde Transition.
	 * @param redHighlight
	 * Gibt an, ob die Transition durch den Editor (zwecks Bearbeitung) markiert werden soll.
	 * 
	 */
	public void setTransitionRed(Transition transition, boolean redHighlight) {
		
		// Grafischen Knoten heraussuchen.
		Node node = getNode(transition.BASE_ID);
		
		String styleClass = "transition";
		
		if(redHighlight) {
			
			// Durch den Editor markiert und auch aktiviert.
			if(transition.transitable()) styleClass = "transitionRedHighlight";
			
			else styleClass = "transitionRed";
			
		}else if(transition.transitable()) { // und !highlight
			
			styleClass = "transition_highlight";
		}
		
		node.setAttribute(Strings.UI_CLASS, styleClass);
	}
	
	/**
	 * Fügt ausgehend vom Modell die grafische Darstellung einer Transition solo hinzu.
	 * @param transition
	 * {@link petri_model.Transition} Die hinzuzufügende Transition.
	 */
	public void addPureTransition(Transition transition) {
		
		Node node = addNode(transition.BASE_ID);

		// Eine Namen kann der Nutzer später vergeben.
		node.setAttribute(Strings.UI_LABEL, Strings.getLettering(transition.getId(), ""));
		
		// Der Style wird an anderer Stelle hinzugefügt
	//	node.setAttribute(Strings.UI_CLASS, "transition_highlight");
		
		node.setAttribute("xy", transition.getX(), transition.getY());
		this.transitionNodes.add(node);
	}

	// Regelt die Marken auf der Stelle selbst.
	private String getMarksString(Place place) {
		
		int marks = place.getMarks();
		
		String marksString = "";
		
		if(marks > 9) marksString = ">9";
		
		else if(marks != 0) marksString = Integer.toString(marks);
		
		// Bei 0 wird nichts angezeigt.
		return marksString;
	}

	/**
	 * Markiert eine Stelle oder wechselt die Markierung im Petrigraph und gibt true zurück,<br>
	 * oder hebt eine Markierung auf und gibt dann false zurück.
	 * @param newMark
	 * {@link petri_model.Place}
	 * @param oldMark
	 * {@link petri_model.Place}
	 * @return boolean
	 */
	public boolean highlightPlace(Place newMark, Place oldMark) {
		
		boolean highlight = true;
		
		// Die Markierung wurde erneut angeklickt und soll nun demarkiert werden.
		if(newMark == oldMark) highlight = false;
		
		// Alle grafischen Stellen durchgehen.
		for(Node node : this.placeNodes) {
			
			if(!highlight) {
				
				// Die markierte Stelle ist gefunden (identisch mit der oldMark).
				if(node.getId().equals(newMark.BASE_ID)) {
					
					// Aufheben der Markierung.
					node.setAttribute(Strings.UI_CLASS, "place");
					
					// Da immer nur ein Element markiert ist, kann die Schleife abgebrochen werden.
					break;
				}
			}else { // highlight
				
				// Die zu markierende Stelle ist gefunden.
				if(node.getId().equals(newMark.BASE_ID)) node.setAttribute(Strings.UI_CLASS, "highlight");
				
				// Es gibt eine alte markierte Stelle, welche nun gefunden ist und demarkiert wird.
				if(oldMark != null && node.getId().equals(oldMark.BASE_ID)) node.setAttribute(Strings.UI_CLASS, "place");
			}
		}
		return highlight;
	}
	
	/**
	 * Berechnet die aktuell maximale Größe einer Transition und erstellt dementsprechend die verschiedenen Styles für Transitionen.<br>
	 * Setzt anschließend den Stylesheet für den gesamten Graphen neu.
	 */
	public void resizeTransitions() {
		
		setTransitionSize();
		
	    this.setAttribute("ui.stylesheet", ReachabilityGraphView.GRAPH_STYLE + PLACE_STYLE + this.transitionStyle + 
	    		EDGE_STYLE + EDGE_RED + SPRITE_LABEL_STYLE + PLACE_STYLE_HIGHLIGHT + this.transitionHighlight +
	    		this.transitionRed + this.transitionRedHighLight + BORDER_NODE_STYLE);
	}
	
	//Berechnet die aktuell maximale Größe einer Transition und erstellt dementsprechend die verschiedenen Styles für Transitionen.
	private void setTransitionSize() {
			
		int maxLen = 0;
		
		String tName;
		
		// Suche die maximale Stringlänge bei einer Transitionsbezeichnung.
		for(Transition transition : this.petrinet.getTransitions()) {
			
			tName = Strings.getLettering(transition.getId(), transition.getName());
			
			if(tName.length() > maxLen) maxLen = tName.length();
		}
		
		// Berechne size.
		this.transitionWidth = TRANSITION_WIDTH_TEMPLATE * maxLen + 6;
		
		// Erstelle den ergänzenden String.
		String styleEnd = this.transitionWidth + "px, " + TRANSITION_HEIGHT + "px;}";
		
		this.transitionStyle = TRANSITION_TEMPLATE + styleEnd;
		
		this.transitionHighlight = TRANSITION_HIGHTLIGHT_TEMPLATE + styleEnd;
		
		this.transitionRedHighLight  =  TRANSITION_RED_HIGHLIGHT_TEMPLATE + styleEnd;
		
		this.transitionRed = TRANSITION_RED_TEMPLATE + styleEnd;
	}
	
	/**
	 * Gibt das zugrundeliegende {@link petri_model.PetrinetImpl} zurück.
	 * @return
	 */
	public Petrinet getPetrinet() {
		
		return this.petrinet;
	}

	/**
	 * Entfernt eine grafische Stelle samt Sprite aus dem Petrigraphen.
	 * @param baseId
	 * Die basale Id, die der eindeutigen Verknüpfung von Modell und Graphstream dient.
	 */
	public void removePlace(String baseId) {
		
		// Node heraussuchen.
		Node node = getNode(baseId);
		
		// Index feststellen.
		int index = this.placeNodes.indexOf(node);
		
		// Aus placeNodes entfernen.
		this.placeNodes.remove(index);
		
		// Knoten entfernen.
		removeNode(node);
		
		Sprite sprite = this.placeSprites.remove(index);
		
		// Sprite entfernen.
		this.spriteManager.removeSprite(sprite.getId());		
	}
	
	/**
	 * Entfernt die grafische Darstellung einer Transition.
	 * @param baseId
	 * Die zugrundeliegende basale Id, welche auch die model-Transition besitzt.
	 */
	public void removeTransition(String baseId){
		
		Node node = getNode(baseId);
		
		this.transitionNodes.remove(node);
		
		removeNode(node);
	}

	/**
	 * Markiert eine grafische Transition rot oder demarkiert sie.
	 * @param modelEdge
	 * {@link petri_model.ModelEdge}
	 * @param red
	 * true markiert, false demarkiert.
	 */
	public void setEdgeRed(ModelEdge modelEdge, boolean red) {
		
		Edge edge = getEdge(modelEdge.BASE_ID);
		
		if(red) edge.setAttribute(Strings.UI_CLASS, "red");
		
		else edge.removeAttribute(Strings.UI_CLASS);
	}
	
	/**
	 * Zwei Graphstream-nodes werden hier (nur) bei der Neuerstellung eines Petrinetzes gesetzt, um bei den Anfangsknoten eine smartere Verteilung zu erlauben.<br>
	 * Die Knoten sind nicht sichtbar.
	 */
	public void borderNodes() {
		
		this.borderNode1 = addNode("borderNode1");
		
		this.borderNode1.setAttribute(Strings.UI_CLASS, "borderNode");
		
		this.borderNode1.setAttribute("xy", 0, -1000);
		
		this.borderNode2 = addNode("borderNode2");
		
		this.borderNode2.setAttribute(Strings.UI_CLASS, "borderNode");
		
		this.borderNode2.setAttribute("xy", 1000, 0);	
	}
	
	/**
	 * Gibt an, ob ein Node ein BorderNode ist oder nicht. Ermöglicht es, einen BorderNode beim Klicken zu ignorieren (siehe {@link gui.PetriGraphListener}).
	 * @param id
	 * Die Id des Graphstream-Elements.
	 * @return
	 * true, falls das Element ein BorderNode ist, ansonsten false.
	 */
	public boolean isBorderNode(String id) {
		
		if(id.equals("borderNode1") || id.equals("borderNode2")) return true;
		
		else return false;
	}
}
