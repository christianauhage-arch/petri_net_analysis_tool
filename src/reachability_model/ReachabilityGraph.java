package reachability_model;

import java.util.ArrayList;

/**
 * Implementiert modellhaft einen partiellen Erreichbarkeitsgraphen eines Petrinetzes.
 */
public class ReachabilityGraph {
	
	//Zeigt an, ob das dazugehörige Petrinetz beschränkt ist.
	private boolean petriIsLimited = true;
	
	// Die Knoten des Graphen.
	private final ArrayList<ReachabilityNode> reachabilityNodes = new ArrayList<ReachabilityNode>();
	
	// Die Kanten des Graphen.
	private final ArrayList<ReachabilityEdge> reachabilityEdges = new ArrayList<ReachabilityEdge>();
	
	// Dienst der Generierung der Kanten-Ids.
	private int idInt = 0;
	
	// Ein String, der potenziell die Pfad Startknoten->m' beschreibt.
	private String path;
	
	// Die Länge des obigen Pfades.
	private int pathLength;
	
	/**
	 * Gibt die Knoten zwecks grafischer Umsetzung zurück.
	 * @return ReachabitlityNode[]
	 */
	public ReachabilityNode[] getReachabilityNodesArray() {
		
		ReachabilityNode[] array = new ReachabilityNode[this.reachabilityNodes.size()];
		
		int i = 0;
		
		for(ReachabilityNode node : this.reachabilityNodes) {
		
			array[i++] = node;
		}
		return array;
	}
	
	/**
	 * Gibt die Anzahl der Knoten zurück.
	 * @return int
	 */
	public int nodeCount() {
		
		return this.reachabilityNodes.size();
	}
	
	/**
	 * Gibt die Kanten zwecks grafischer Umsetzung zurück.
	 * @return ReachabilityEdge[]
	 */
	public ReachabilityEdge[] getReachabilityEdgesArray() {
		
		ReachabilityEdge[] array = new ReachabilityEdge[this.reachabilityEdges.size()];
		
		int i = 0;
		
		for(ReachabilityEdge edge : this.reachabilityEdges) {
		
			array[i++] = edge;
		}
		return array;
	}
	
	/**
	 * Gibt die Kanten zurück.
	 * @return ArrayList&lt;ReachabilityEdge>
	 */
	public ArrayList<ReachabilityEdge> getReachabilityEdges() {
		
		return this.reachabilityEdges;
	}
	
	/**
	 * Gibt die Knoten zurück.
	 * @return ArrayList&lt;ReachabilityNode>
	 */
	public ArrayList<ReachabilityNode> getReachabilityNodes(){
		
		return this.reachabilityNodes;
	}
	
	/**
	 * Gibt die Anzahl der Kanten zurück.
	 * @return int
	 */
	public int edgeCount() {
		
		return this.reachabilityEdges.size();
	}
	
	/**
	 * Zeigt an, ob das zugrundeliegende Petrinetz beschränkt ist.
	 * @return boolean
	 */
	public boolean petrinetIsLimited() {
		
		return this.petriIsLimited;
	}
	
	/**
	 * Prüft, ob der betreffende Knoten other schon im Graphen vorhanden ist.
	 * Gibt in dem Fall den vorhandenen Knoten zurück. Sonst null!
	 * @param other
	 * Der zu prüfende Knoten.
	 * @return ReachabilityNode
	 * Der potenziell schon vorhandene Knoten.
	 */
	public ReachabilityNode containsReachabilityNode(ReachabilityNode other) {
		
		for(ReachabilityNode node : this.reachabilityNodes) {
		
			if(PetriAnalysis.compareReachNodes(node, other) == 0) {
			
				return node;
			}
		}
		return null;
	}
	
	/**
	 *  Prüft, ob eine Kante bereits vorhanden ist.
	 *  D.h.: Gleiche source und target, gleiche zugrundeliegende Transition des Petrinetzes. Die ID wird aber nicht betrachtet.
	 *  @return boolean
	 */	 
	public boolean containsReachabilityEdge(ReachabilityEdge other) {
		
		for(ReachabilityEdge edge : this.reachabilityEdges) {
		
			if(edge.SOURCE.ID.equals(other.SOURCE.ID) && edge.TARGET.ID.equals(other.TARGET.ID) && edge.TRANSITION_ID.equals(other.TRANSITION_ID)) {
			
				return true;
			}
		}
		return false;
	}
	
	/**
	 * Fügt dem Graphen einen Knoten hinzu.
	 * Vorher muss geprüft werden, ob der Knoten eventuell schon im Graphen vorhanden ist.
	 * @param node
	 * ReachabilityNode
	 */
	public void addReachabilityNode(ReachabilityNode node) {
		
		this.reachabilityNodes.add(node);
	}
	
	/**
	 * Fügt dem Graphen eine Kante hinzu.
	 * @return ReachabilityEdge
	 */
	public ReachabilityEdge addReachabilityEdge(ReachabilityNode source, ReachabilityNode target, String transitionId, String transitionName) {
		
		ReachabilityEdge edge = new ReachabilityEdge(source, target, transitionId, transitionName, idInt++);
		
		this.reachabilityEdges.add(edge);
		
		return edge;
	}
	
	/**
	 * Eine Kante wird erzeugt, aber nicht eingefügt und erhält auch keine ID. Sie dient nur dem Vergleich.
	 * @param source
	 * @param target
	 * @param transitionId
	 * @return ReachabilityEdge
	 */
	public ReachabilityEdge createReachabilityEdge(ReachabilityNode source, ReachabilityNode target, String transitionId, String transitionName) {
		
		ReachabilityEdge edge = new ReachabilityEdge(source, target, transitionId, transitionName);
		
		return edge;
	}

	/**
	 * Setter-Funktion.
	 * @param limited
	 */
	public void setPetriLimited(boolean limited) {
		
		this.petriIsLimited = limited;		
	}
	
	/**
	 * Erzeugt einen String, welcher den potenziellen Pfad vom Startknoten zu m' im Falle von Unbeschränkheit des zugrundeliegenden Petrinetzes beschreiben soll.<br>
	 * Dieser wird gespeichert und ist unter {@link #getPathAsString()} zu bekommen.
	 * @param edges
	 */
	public void makePetriPathString(ArrayList<ReachabilityEdge> edges) {
		
		if(edges.size() == 0) {
		
			this.path = "()";
		
		}else {
		
			this.path = "(";
			
			for(ReachabilityEdge edge: edges) {
			
				this.path += edge.TRANSITION_ID + ",";
			}		
			this.path = this.path.substring(0, this.path.length() - 1);
			
			this.path += ")";
		}
	}
	
	/**
	 * Getter-Funktion. Siehe {@link #makePetriPathString(ArrayList)}.
	 * @return String
	 */
	public String getPathAsString() {
		
		return this.path;
	}
	
	/**
	 * Gibt m und m' aus, falls vorhanden. Sonst null.
	 * 
	 * @return AccessNode[0] = m; AccessNode[1] = m'
	 */
	public ReachabilityNode[] getM() {
		
		if(petriIsLimited) return null;
		
		ReachabilityNode[] mNodes = new ReachabilityNode[2];
		
		ReachabilityNode node;
		
		for(int i = 0; i < this.reachabilityNodes.size(); i++) {
		
			node = this.reachabilityNodes.get(i);
			
			if(node.isM()) {
			
				mNodes[0] = node;
			
			}else if(node.isM2()) {
			
				mNodes[1] = node;
			}
		}
		return mNodes;
	}
	
	/**
	 * Falls das zugrundeliegende Petrinetz unbeschränkt ist, wird hier die Länge eines möglichen Pfades vom Startknoten zu m' zurückgegeben.
	 * @return int
	 */
	public int getPathLength() {
		
		return this.pathLength;
	}
	
	/**
	 * Setter-Funktion
	 * @param pathLength
	 */
	public void setPathLength(int pathLength) {
		
		this.pathLength = pathLength;
	}
}
