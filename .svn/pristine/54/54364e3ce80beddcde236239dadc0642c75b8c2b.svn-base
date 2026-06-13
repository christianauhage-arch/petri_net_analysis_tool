package reachability_model;

/**
 * Diese Klasse implementiert eine Kante eines Erreichbarkeitsgraphen modellhaft.<br>
 * Zusammen mit der Klasse {@link ReachabilityNode} und {@link ReachabilityGraph} modelliert sie einen Erreichbarkeitsgraphen.<br>
 * Es findet hier keine grafische Umsetzung statt.
 */
public class ReachabilityEdge{

	/**
	 * Der Startknoten der Kante ({@link ReachabilityGraph}).
	 */
	public final ReachabilityNode SOURCE;
	
	/**
	 * Der Endknoten der Kante ({@link ReachabilityGraph}).
	 */
	public final ReachabilityNode TARGET;
	
	/**
	 * Die Id der Kante.<br>
	 * Die Id wird in der Methode {@link ReachabilityGraph#addReachabilityEdge} zunächst als Integer generiert und dann in dieser Klasse in einen String umgewandelt.
	 */
	public final String ID;
	
	/**
	 * Die Id der der Kante entsprechenden Transition ({@link petri_model.Transition}) des Petrinetzes.<br>
	 * Die grafische Darstellung durch {@link gui.ReachabilityGraphView} erzeugt die Beschriftung der Kante aus Transition_ID und {@link #TRANSITION_NAME}.
	 * <br>Die eigentliche Id der Kante ist aber {@link ReachabilityEdge#ID} !
	 */
	public final String TRANSITION_ID;
	
	/**
	 * Der Name der der Kante entsprechenden Transition ({@link petri_model.Transition}).<br>
	 * Die grafische Darstellung durch {@link gui.ReachabilityGraphView} erzeugt die Beschriftung der Kante aus {@link #TRANSITION_ID} und TRANSITION_NAME.
	 */
	public final String TRANSITION_NAME;
	
	// Sagt aus, ob this zu einem m->m'-Pfad gehört, wodurch die richtige Farbe gesetzt werden kann.
	/**
	 * Falls der Erreichbarkeitsgraph, zu der diese Kante gehört, unbeschränkt ist, sagt startToM2 aus,<br>
	 * ob die Kante im aus der Beschränkheitsanalyse ({@link PetriAnalysis}) hervorgegangenen partiellen Erreichbarkeitsgraphen zum Pfad vom Startknoten nach m' gehört.
	 */
	public boolean startToM2 = false;

	/**
	 * Der Konstruktor der Klassse.
	 * @param source
	 * @param target
	 * @param transitionId
	 * @param name
	 * @param id
	 */
	public ReachabilityEdge(ReachabilityNode source, ReachabilityNode target, String transitionId, String name, int id) {
		
		this.SOURCE = source;
		
		this.TARGET = target;
		
		this.TRANSITION_ID = transitionId;
		
		this.TRANSITION_NAME = name;
		
		this.ID = Integer.toString(id);
	}
	
	/**
	 * Konstruktor der Klasse, der ID = null setzt.
	 * @param source
	 * @param target
	 * @param transitionId
	 * @param name
	 */
	//Nicht zur grafischen Darstellung geeignet, weil die id fehlt. Nur zum Vergleichen.
	public ReachabilityEdge(ReachabilityNode source, ReachabilityNode target, String transitionId, String name) {
		
		this.SOURCE = source;
		
		this.TARGET = target;
		
		this.TRANSITION_ID = transitionId;
		
		this.TRANSITION_NAME = name;
		
		this.ID = null;
	}
}
