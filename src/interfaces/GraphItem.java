package interfaces;

/**
 * Super-Klasse für Place, Transition und ModelEdge.
 * Ermöglicht das Setzen der Koordinaten, der Ids und der Namen.
 */
public abstract class GraphItem {
	
	/**
	 *  Die Id des Graphen-Elementes im Petrinetz und für die pnml-Datei.
	 */
	protected String id;
	
	/**
	 *  Die unveränderliche Id, die zu Graphstream assoziiert ist und unabhängig von {@link #id} ist.
	 */
	public final String BASE_ID;
	
	/**
	 * Der Name des Graphen-Elementes.
	 */
	protected String name;
	
	private double x;
	
	private double y;

	/**
	 * Der Konstruktor der Klasse.
	 * @param id
	 * Die Id im Petrinetz und der pnml-Datei.
	 * @param nodeId
	 * Die zu Graphstream assoziierte Id.
	 */
	public GraphItem(String id, String nodeId) {
		
		this.id = id;
		
		this.BASE_ID = nodeId;
	}

	/**
	 * Setter-Funktion.
	 * @param name
	 */
	public void setName(String name) {
		
		this.name = name;
	}

	/**
	 * Getter-Funktion.
	 * @return String
	 */
	public String getName() {
		
		return this.name;
	}

	/**
	 * Koordinaten festlegen.
	 * @param x
	 * @param y
	 */
	public void setPosition(double x, double y) {
		
		this.x = x;
		
		this.y = y;
	}

	/**
	 * Getter-Funktion.
	 * @return double
	 */
	public double getX() {
		
		return this.x;
	}

	/**
	 * Getter-Funktion.
	 * @return double
	 */
	public double getY() {
		
		return this.y;
	}

	/**
	 * Ermöglicht es leicht, dasselbe Item mit neuer Id zu erstellen.<br>
	 * @param id
	 * @return GraphItem
	 */
	public abstract GraphItem copyWithNewId(String newId);
	
	/**
	 * Klont das GraphItem.
	 * @return GraphItem
	 */
	public abstract GraphItem copy();
	
	/**
	 * Getter-Funktion
	 * @return String
	 */
	public String getId() {
		
		return this.id;
	}
	
	/**
	 * Setter-Funktion.
	 * Die id muss vorher im Petrinetz auf Duplikate geprüft werden.
	 * @param id
	 */
	public void setId(String id) {
		
		this.id = id;
	}
}
