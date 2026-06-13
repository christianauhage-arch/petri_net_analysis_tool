package reachability_model;

import java.util.ArrayList;
import interfaces.Petrinet;
import petri_model.Transition;

/**
 * Dient der Beschränkheitsanalyse eines Petrinetzes. 
 * Dazu ist auf einer Instanz die Methode {@link #analyze()} auszuführen, welche einen {@link ReachabilityGraph} zurückgibt.
 */
public class PetriAnalysis {

	// Das zu analysierende Petrinetz.
	private final Petrinet petrinet;
	
	/**
	 * Der Konstruktor der Klasse.
	 * @param petrinet
	 */
	public PetriAnalysis(Petrinet petrinet) {
		
		this.petrinet = petrinet;
	}
	
	/**
	 * Analysiert das Petrinetz auf Beschränkheit.<br>
	 * Dabei wird der Startknoten des EG markiert sowie, bei Unbeschränkheit, auch m, m' und der Pfad vom Startknoten hin zu m'.
	 * @return {@link ReachabilityGraph}
	 */
	public ReachabilityGraph analyze() {
		
		// Dieses Array enthält später den bei Unbeschränkheit benötigten Pfad vom Startknoten hin zu m'.
		ArrayList<ReachabilityNode> path = new ArrayList<ReachabilityNode>();
		
		// Das Objekt eines EG.
		ReachabilityGraph graph = new ReachabilityGraph();
		
		// Das Petrinetz zurücksetzen.
		this.petrinet.reset();
		
		// Startknoten im EG erzeugen.
		ReachabilityNode startNode = new ReachabilityNode(this.petrinet, true);
		
		// Der Kern der eigentlichen Analyse.
		analyze(startNode, path, graph);
		
		// Bei Unbeschränkheit, markiere die Kanten des EG wie gefordert.
		if(!graph.petrinetIsLimited()) {
			
			colorEdges(path, graph);
		}
		return graph;
	}
	
	// Markiert die zu färbenden Kanten des EG. Dazu muss auch ein Abgleich mit dem Pfad start->m' stattfinden.
	private void colorEdges(ArrayList<ReachabilityNode> path, ReachabilityGraph graph) {
		
		// Die Kanten des EG.
		ReachabilityEdge[] edges = graph.getReachabilityEdgesArray();
		
		// Die Kanten des Pfades start->m'.
		ArrayList<ReachabilityEdge> pathEdges = new ArrayList<ReachabilityEdge>();
		
		// Ein Knoten im Pfad.
		ReachabilityNode node = null;
		
		// Sein Vorgänger. So lässt sich die Kante im EG finden.
		ReachabilityNode preNode = null;
		
		// Den Pfad durchgehen. 
		for(int i = 0; i < path.size(); i++) {
		
			node = path.get(i);
			
			if(i > 0) {
			
				preNode = path.get(i - 1);
				
				// Die Kanten des EG durchgehen.
				for(ReachabilityEdge edge : edges) {
				
					// Kante gefunden.
					if(edge.SOURCE.ID.equals(preNode.ID) && edge.TARGET.ID.equals(node.ID)){
					
						pathEdges.add(edge);
						
						edge.startToM2 = true;
					}
				}
			}
		}
		// Pfadlänge im ReachabilityGraph vermerken.
		graph.setPathLength(pathEdges.size());
		
		// Den Pfad als String für die Ausgabe erstellen.
		graph.makePetriPathString(pathEdges);
	}
	
	/**
	 * Die eigentliche Analyse.
	 * Rekursiver Durchlauf in Form einer Tiefensuche. Dabei ist path die aktuelle Ausprägung der Tiefensuche.
	 * @param reachabilityNode
	 * Der aktuell zu behandelnde Knoten im EG.
	 * @param path
	 * Der potentielle Pfad Start->m'.
	 * @param graph
	 * Der EG.
	 */
	private void analyze(ReachabilityNode reachabilityNode,  ArrayList<ReachabilityNode> path, ReachabilityGraph graph) {	
		
		// Den akutellen EG-Knoten dem EG hinzufügen.
		graph.addReachabilityNode(reachabilityNode); 
		
		// Überprüfe, ob reachabilityNode "größer" ist, als ein anderer Knoten des aktuellen Pfades.
		if(searchGreaterMonPath(reachabilityNode, path)) { // m und m' gefunden!
			
			path.add(reachabilityNode); // Nun ist der Pfad vom Startknoten zu m' vollständig.
			
			// Dieses Petrinetz ist unbeschränkt, die Analyse damit abgeschlossen.
			graph.setPetriLimited(false);
			
			return;
		}
		// Der aktuelle EG-Knoten ist noch nicht im Pfad vorhanden.
		if(!pathContainsReachNode(reachabilityNode, path)) {
			
			// EG-Knoten dem Pfad hinzufügen.
			path.add(reachabilityNode);
			
			// Durchlaufe alle Transitionen des Petrinetzes.
			for(Transition transition : this.petrinet.getTransitions()) { 
				
				// Transition ist aktiviert.
				if(transition.transitable()) {
					
					// Transition ausführen.
					transition.transit();
					
					// newNode ist die durch den Transit erreichte Markierung im Petrinetz, dargestellt durch einen EG-Knoten.
					ReachabilityNode newNode = new ReachabilityNode(this.petrinet);
					
					// Ist der EG-Knoten newNode schon im EG vorhanden? Wenn ja, so ist oldNode dieser Knoten. Wenn nein, so ist oldNode = null.
					ReachabilityNode oldNode = graph.containsReachabilityNode(newNode);
					
					// Knoten noch nicht im EG vorhanden.
					if(oldNode == null) {
						
						// Kante vom aktuellen EG-Knoten reachabilityNode zum neuen Knoten newNode legen.
						graph.addReachabilityEdge(reachabilityNode, newNode, transition.getId(), transition.getName());
						
						// Rekursiver Aufruf. Erst dort wird newNode dem EG hinzugefügt.
						analyze(newNode, path, graph);
						
					}else { // Knoten schon in graph vorhanden
						
						// Neue Kante vom aktuellen EG-Knoten reachabilityNode zum bereits vorhandenen Knoten oldNode dem EG hinzufügen.
						graph.addReachabilityEdge(reachabilityNode, oldNode, transition.getId(), transition.getName());
					}
					// Falls das Petrinetz sich in der Zwischenzeit als unbeschränkt herausgestellt hat, so wird hier Funktion ohne rekursiven Aufruf beendet.
					if(!graph.petrinetIsLimited()) {
						
						return;
					}
					// Setze wieder auf die alte Markierung zurück, um mit der nächsten aktivierten Transition fortzufahren.
					this.petrinet.setMarks(reachabilityNode.getIntMarks());
					
				}// else: Die Transition ist nicht aktiviert und kann übergangen werden.
			}
			// Nach der Untersuchung des aktuellen EG-Knotens wird er wieder aus dem Pfad entfernt, sofern noch keine Unbeschränkheit festgestellt wurde.
			// Ist das Petrinetz unbeschränkt, würde vorher abgebrochen.
			path.removeLast();
		}// else: Kreis gefunden und Knoten wurde oder wird behandelt.		
	}
	
	//Suche nach m mit m > m' und mit entsprechendem Pfad.
	private boolean searchGreaterMonPath(ReachabilityNode reachabilityNode, ArrayList<ReachabilityNode> path) {
		
		ReachabilityNode node;
		
		for(int i = path.size() - 1; i >= 0; i--) {  // Rückwärts durchlaufen, um den wahrscheinlich kürzeren Pfad zu bekommen.
			
			node = path.get(i);
			
			// Die Knoten vergleichen.
			int result = compareReachNodes(reachabilityNode,node);
			
			if(result == 1) {
				
				reachabilityNode.setM2(true); // Dann kann der Knoten grafisch markiert werden.
				
				node.setM(true); // Dann kann der Knoten grafisch markiert werden.
				
				return true;
			}
		}
		return false;
	}
	
	// Prüft, ob ein EG-Knoten in einem Pfad vorhanden ist. Falls ja, wird true zurückgegeben, sonst false.
	private boolean pathContainsReachNode(ReachabilityNode reachabilityNode, ArrayList<ReachabilityNode> path) {
		
		for(ReachabilityNode node : path) {
			
			if(compareReachNodes(node, reachabilityNode) == 0) {
				
				return true;
			}
		}
		return false;
	}
	
	/**
	 * Definiert den Vergleich zweier ReachabilityNodes nach Maßgabe der Beschränkheitsanalyse.<br>
	 * Voraussetzung: node1.marks und node2.marks haben dieselbe Länge.<ul>
	 * <li>return  0: node1 == node2</li>
	 * <li>return  1: node1 > node2 (m' > m; Kriterium für Unbeschränktheit bei der Analyse eines Petrinetzes)</li>
	 * <li>return -1: keines von beidem</li></ul>
	 * @param node1
	 * @param node2
	 * @return int
	 */
	static int compareReachNodes(ReachabilityNode node1, ReachabilityNode node2) {
		
		int returnValue = 0;
		
		int[] marks1 = node1.getIntMarks();
		
		int[] marks2 = node2.getIntMarks();
		
		// Die einzelnen Markenanzahlen durchgehen.
		for(int i = 0; i < marks1.length; i++) {
			
			if(marks1[i] < marks2[i]) {  // Weder gleich noch node1 > node2
				
				return -1;
				
			}else if(marks1[i] > marks2[i]) {  // Potenziell könnte node1 > node2 sein.
				
				returnValue = 1;
			}
			// else: Beide könnten gleich sein.
		}
		return returnValue;
	}	
}
