package reachability_model;

import java.util.ArrayList;
import interfaces.Petrinet;

/**
 * Impementiert einen Knoten im Erreichbarkeitsgraphen modellhaft.
 * Zusammen mit der Klasse {@link ReachabilityEdge} und {@link ReachabilityGraph} modelliert sie einen Erreichbarkeitsgraphen.<br>
 * Es findet hier keine grafische Umsetzung statt.
 */
public class ReachabilityNode {

	/**
	 * Diese String ID wird errechnet aus der Markierung des Petrinetzes.
	 */
	public final String ID;
	
	// Entspricht der Markierung in Zahlen (Ohne Formatierung).
	private final int[] marks;
	
	// nach Aufgabenstellung
	private boolean m;
	
	private boolean m2;
	
	// Markiert den Startknoten
	private boolean start;
	
	// children sind die direkten Nachfolger.
	private final ArrayList<ReachabilityNode> children = new ArrayList<ReachabilityNode>();
	
	/**
	 * Ein einfacher Konstruktor der Klasse.
	 * @param petrinet
	 */
	public ReachabilityNode(Petrinet petrinet) {
		
		// Füllen von marks und erstellen der id
		this.marks = petrinet.getAllMarks();
		
		String preId = "(";
		
		for(int i = 0; i < this.marks.length; i++) {
		
			preId += Integer.toString(this.marks[i]) + "|";
		}
		
		if(preId.length() == 1) {
		
			this.ID = "()";
		
		}else {
		
			this.ID = preId.substring(0, preId.length() - 1)  + ")";
		}
	}
	
	/**
	 * Dieser Konstruktor kann den Knoten als Startknoten markieren.
	 * @param petrinet
	 * @param start
	 */
	public ReachabilityNode(Petrinet petrinet, boolean start) {
				
		this(petrinet);
		
		this.start = start;
	}
	
	/**
	 * Fügt dem Knoten einen weiteren Nachfolgerknoten hinzu.
	 * @param node
	 */
	public void addChild(ReachabilityNode node) {  // NonNull nach Voraussetznung
		
		this.children.add(node);
	}
	
	/**
	 * Gibt die Nachfolgerknoten zurück.
	 * @return ReachabilityNode[]
	 */
	public ReachabilityNode[] getChildren() {
		
		return (ReachabilityNode[]) this.children.toArray();
	}
	
	/**
	 * Zeigt an, ob dieser Knoten nach Aufgabenstellung m entspricht.
	 * @return boolean
	 */
	public boolean isM() {
		
		return this.m;
	}
	
	/**
	 * Zeigt an, ob dieser Knoten nach Aufgabenstellung m' entspricht.
	 * @return boolean
	 */
	public boolean isM2() {
		
		return this.m2;
	}
	
	/**
	 * Zeigt an, ob dieser Knoten der Startknoten des Graphen ist.
	 * @return boolean
	 */
	public boolean isStart() {
		
		return this.start;
	}
	
	/**
	 * Gibt die aktuelle Markierung des zugrundeliegenden Petrinetzes zurück.
	 * @return int[]
	 */
	public int[] getIntMarks() {
		
		return this.marks;
	}

	/**
	 * Setter-Funktion.
	 * @param m2
	 */
	public void setM2(boolean m2) {
		
		this.m2 = m2;		
	}

	/**
	 * Setter-Funktion.
	 * @param m
	 */
	public void setM(boolean m) {
		
		this.m = m;		
	}
}
