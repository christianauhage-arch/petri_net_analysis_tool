package gui;

import org.graphstream.graph.Edge;
import org.graphstream.graph.Node;
import org.graphstream.graph.implementations.MultiGraph;
import statics.Strings;
import reachability_model.ReachabilityEdge;
import reachability_model.ReachabilityGraph;
import reachability_model.ReachabilityNode;

/**
 * Diese Klasse realisiert die grafische Darstellung eines {@link reachability_model.ReachabilityGraph}.<br>
 * Sie erbt von MulitGraph.
 */
public class ReachabilityGraphView extends MultiGraph{

	private final ReachabilityGraph reachabilityGraph;

	/**
	 * Setzt das padding für den Graphen. Wird auch von {@link PetriGraph} verwendet.
	 */
	public final static String GRAPH_STYLE = "graph{padding: 52px;}";
	
	// Dient der Skalierung der Knoten-Breite.
	private final static int NODE_WIDTH_BASE = 5;
	
	// Enthält die Knotenbreite.
	private int nodeWidth = 5;
	
	private static final int NODE_HEIGHT = 20;
	
	private int idStringLength;
	
	// Wird in getNodeSizeAndStyle() um size ergänzt und in nodeStyle gespeichert und muss daher darüber gewonnen werden.
	private final String NODE_STYLE_TEMPLATE  = "node{shape: box; stroke-mode: plain; fill-color: floralwhite; text-size: 12px; text-offset: 0, -3; size: ";
	
	private String nodeStyle;
	
	// Style
	private final static String EDGE_GREEN = "edge{fill-color: green; stroke-width: 4px; stroke-mode: plain; text-size: 12px;}";
	
	private final static String EDGE_ORANGE = "edge.orange{fill-color: orange;}";
	
	private final static String EDGE_BLUE = "edge.blue{fill-color: blue;}";
	
	private final static String M_STYLE = "node.m{fill-color: orange;}";
	
	private final static String M_STYLE_RED = "node.mRed{fill-color: orange; stroke-color: red; stroke-width: 4px;}";
	
	private final static String M2_STYLE = "node.m2{fill-color: lightblue;}";
	
	private final static String M2_STYLE_RED = "node.m2Red{fill-color: lightblue; stroke-color: red; stroke-width: 4px;}";
	
	private final static String START_STYLE = "node.start{fill-color: lightgray; stroke-width: 4px; stroke-color: gray;}";
	
	private final static String START_STYLE_RED = "node.startRed{fill-color: lightgray; stroke-color: red; stroke-width: 4px;}";
	
	private final static String START_M = "node.startM{fill-color: lightgray; text-color: red; stroke-color: gray; stroke-width: 4px;}";
	
	private final static String START_M_RED = "node.startMRed{fill-color: lightgray; stroke-color: red; stroke-width: 4px; text-color: red;}";
	
	private final static String RED_NODE = "node.red{stroke-color: red; stroke-width: 4px;}";
	
	// Merkt sich, welche edge gerade blau gefärbt ist.
	public ReachabilityEdge blueEdge;
	
	// Merk sich, welcher Knoten rot gefärbt ist.
	public ReachabilityNode redNode;
	
	/**
	 * Konstruktor dieser Klasse.
	 * @param reachGraph
	 * {@link ReachabilityGraph}. Der zu Grunde liegende Erreichbarkeitsgraph.
	 */
	public ReachabilityGraphView(ReachabilityGraph reachGraph) {
		
		super(null);
		
		this.reachabilityGraph = reachGraph;
		
		setNodeSizeAndStyle();

		createGraph();
	}

	// Baut den Graphen direkt auf.
	private void createGraph() {
		
		Node node;

		// Gehe alle Knoten des EG durch.
		for(ReachabilityNode reachNode : this.reachabilityGraph.getReachabilityNodesArray()) {
			
			node = this.addNode(reachNode.ID);
			
			node.setAttribute(Strings.UI_LABEL, reachNode.ID);

			node.setAttribute("layout.weight", 5);
			
			// Falls der Knoten der Startknoten ist, also die Startmarkierung des Petrinetzes repräsientiert.
			if(reachNode.isStart()) {
				
				// Startknoten um m.
				if(reachNode.isM()) node.setAttribute(Strings.UI_CLASS, "startMRed");
				
				// Nur Startknoten
				else node.setAttribute(Strings.UI_CLASS, "startRed");
				
				// Beim ersten Aufbau ist der Startknoten immer rot markiert.
				this.redNode = reachNode;
				
			}else if(reachNode.isM()) {
				
				node.setAttribute(Strings.UI_CLASS, "m");
				
			}else if(reachNode.isM2()) {
				node.setAttribute(Strings.UI_CLASS, "m2");
			}
		}
		
		Edge edge;
		
		// Kanten durchgehen
		for(ReachabilityEdge accessEdge : this.reachabilityGraph.getReachabilityEdgesArray()) {
			
			edge = this.addEdge(accessEdge.ID, this.getNode(accessEdge.SOURCE.ID), this.getNode(accessEdge.TARGET.ID), true);
			
			edge.setAttribute(Strings.UI_LABEL, Strings.getLettering(accessEdge.TRANSITION_ID, accessEdge.TRANSITION_NAME));
			
			// Teil des Pfades zu m'
			if(accessEdge.startToM2) edge.setAttribute(Strings.UI_CLASS, "orange");
		}	
	}
	
	/**
	 * Für den sukzessiven grafischen Aufbau des EG.
	 * @param reachNode
	 * {@link reachability_model.ReachabilityNode}. Der Neue Knoten.
	 * @param reachEdge
	 * {@link reachability_model.ReachabilityEdge}. Die hinführende Kante.
	 */
	public void addNode(ReachabilityNode reachNode, ReachabilityEdge reachEdge) {
		
		// Der Id-String ist länger als die bisherigen. Die Breite wird angepasst.
		if(reachNode.ID.length() > this.idStringLength) setNodeSizeAndStyle();
		
		Node node = this.addNode(reachNode.ID);
		
		node.setAttribute(Strings.UI_LABEL, reachNode.ID);
		
		 // Für den Startknoten
		if(reachEdge == null) return;
		
		// else
		Edge edge = this.addEdge(reachEdge.ID, this.getNode(reachEdge.SOURCE.ID), this.getNode(reachEdge.TARGET.ID), true);
		
		edge.setAttribute(Strings.UI_LABEL, Strings.getLettering(reachEdge.TRANSITION_ID, reachEdge.TRANSITION_NAME));
		
		// Farben aktualisieren.
		colorGraph(reachEdge, edge, node);
	}
	
	/**
	 * Für den sukzessiven grafischen Aufbau des EG.<br>
	 * Fügt eine Kante zwischen zwei schon vorhanden Knoten ein.
	 * @param reachEdge
	 * {@link reachability_model.ReachabilityEdge}. Die einzufügende Kante
	 */
	public void addEdge(ReachabilityEdge reachEdge) {
		
		Edge edge = this.addEdge(reachEdge.ID, reachEdge.SOURCE.ID, reachEdge.TARGET.ID, true);
		
		edge.setAttribute(Strings.UI_LABEL, Strings.getLettering(reachEdge.TRANSITION_ID, reachEdge.TRANSITION_NAME));
		
		Node targetNode = this.getNode(reachEdge.TARGET.ID);
		
		colorGraph(reachEdge, edge, targetNode);
	}	
	
	/**
	 * Realisiert umfärbung des Graphen:<ul>
	 * <li>Blau für die zuletzt aktivierte Transition.</li>
	 * <li>Rote Umrandung für den EG-Knoten, welche der aktuellen Markierung im Petrinetz entspricht.</li>
	 * <li>Eine besondere Darstellung, falls der Zielknoten gleichzeitig Startknoten ist.</li></ul>
	 * @param reachEdge
	 * {@link reachability_model.ReachabilityEdge}. Die zugrundeliegende Modell-Kante.
	 * @param edge
	 * Die dazugehörige Graphstream-Kante.
	 * @param target
	 * Der Zielknoten.
	 */
	public void colorGraph(ReachabilityEdge reachEdge, Edge edge, Node target) {
		
		// Kante und Knoten sind bereits gefärbt!
		if(reachEdge == this.blueEdge) return;
		
		// Färbung zurücksetzen.
		resetColor();
		
		// Gefärbte Elemente vermerken.
		this.blueEdge = reachEdge;
		
		this.redNode = reachEdge.TARGET;
		
		// Das Färben.
		edge.setAttribute(Strings.UI_CLASS, "blue");
		
		if(reachEdge.TARGET.isStart()) target.setAttribute(Strings.UI_CLASS, "startRed");
		
		else target.setAttribute(Strings.UI_CLASS, "red");
	}
	
	/**
	 * Setzt die <span style='color: blue;'>Blaufärbung der blauen Kante</span> und die <span style='color: red;'>Rotfärbung des roten Knotens</span> zurück.<br>
	 * Im Anschluss muss this.redNode und this.blueEdge immer extra gesetzt werden.
	 */
	public void resetColor() {

		if(this.blueEdge != null) {
			
			// Kante gehört zum Pfad.
			if(this.blueEdge.startToM2) this.getEdge(this.blueEdge.ID).setAttribute(Strings.UI_CLASS, "orange");
			
			else this.getEdge(this.blueEdge.ID).removeAttribute(Strings.UI_CLASS);
			
			this.blueEdge = null;
		}
		
		if(this.redNode != null) {
		
			Node node = this.getNode(this.redNode.ID);
			
			// Fallunterscheidung für den Knoten.
			if(this.redNode.isStart()) {
				
				if(this.redNode.isM()) node.setAttribute(Strings.UI_CLASS, "startM");
				
				else node.setAttribute(Strings.UI_CLASS, "start");
				
			}else if(this.redNode.isM()) node.setAttribute(Strings.UI_CLASS, "m");
			
			else if(this.redNode.isM2()) node.setAttribute(Strings.UI_CLASS, "m2");
			
			else node.removeAttribute(Strings.UI_CLASS);
			
			this.redNode = null;
		}
	}
	
	/**
	 * Setzt für den Startknoten die entsprechende Färbung.
	 */
	public void resetRedNode() {
		
		this.redNode = this.reachabilityGraph.getReachabilityNodes().get(0);
		
		this.getNode(0).setAttribute(Strings.UI_CLASS, "startRed");
	}
	
	// Kann bei größer werdender ID eines Knotens die Länge der Knoten korrigieren und tut das zu Anfang natürlich auch.
	private void setNodeSizeAndStyle() {
		
		if(this.reachabilityGraph.getReachabilityNodes().size() == 0) return;
		
		// Die Id des zuletzt hinzugefügten Knoten wird genommen.
		this.idStringLength = this.reachabilityGraph.getReachabilityNodes().get(this.reachabilityGraph.getReachabilityNodes().size() - 1).ID.length();
		
		// berechne width
		this.nodeWidth = NODE_WIDTH_BASE * this.idStringLength + 10;
		
		// Style um size ergänzen.
		this.nodeStyle = NODE_STYLE_TEMPLATE + this.nodeWidth + "px, " + NODE_HEIGHT + "px;}";
		
		// Stylesheet des Graphen neu setzen.
		this.setAttribute("ui.stylesheet", GRAPH_STYLE + this.nodeStyle + EDGE_GREEN + EDGE_ORANGE + 
				EDGE_BLUE + M_STYLE + M_STYLE_RED + M2_STYLE + M2_STYLE_RED + START_STYLE + START_STYLE_RED + START_M + START_M_RED + RED_NODE);
	}
}
