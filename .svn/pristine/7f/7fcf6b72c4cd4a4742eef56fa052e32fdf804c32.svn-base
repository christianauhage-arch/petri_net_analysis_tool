package petri_model;

import interfaces.GraphItem;

/**
 * Implementiert die Stelle eines Petrinetzes modellhaft.<br>
 * Erbt von {@link interfaces.GraphItem}.
 */
public class Place extends GraphItem{

	// Die aktuelle Markenanzahl.
	private int marks;
	
	// Die Start-Markenanzahl, welche auch editiert sein kann.
	private int startMarks;
	
	// Die Start-Markenanzahl, die ursprünglich aus der pnml-Datei geladen wurde.
	private int originalStartMarks;

	/**
	 * Der Konstruktor der Klasse.
	 * @param id
	 * @param nodeId
	 */
	public Place(String id, String nodeId) {
		
		super(id, nodeId);
	}
	
	/**
	 * Klont das this-Objekt. Wichtig für das Klonen von {@link interfaces.Petrinet},<br>
	 * um unabhängig vom Original die Analyse durchführen zu können.
	 * @return
	 */
	public Place copy() {
		
		Place placeCopy = new Place(this.id, this.BASE_ID);
		
		placeCopy.name = this.name;
		
		placeCopy.setPosition(this.getX(), this.getY());
		
		placeCopy.marks = this.marks;
		
		placeCopy.startMarks = this.startMarks;
		
		placeCopy.originalStartMarks = this.originalStartMarks;
		
		return placeCopy;
	}

	/**
	 * Getter-Funktion.
	 * @return int
	 */
	public int getMarks() {
		
		return this.marks;
	}

	/**
	 * Setzt die Markenanzahl der Stelle, soweit sie >= 0 ist.
	 * @param marks
	 */
	public void setMarks(int marks) {
		
		if(marks >= 0) {
			
			this.marks = marks;
		}
	}

	/**
	 * Überprüft, ob die Markenanzahl um das Kantengewicht einer anliegenden Kante herabgesetzt werden kann. Falls ja, wird true zurück gegeben.
	 * @param edgeWeight
	 * Das Kantengewicht der anliegenden Kante.
	 * @return boolean
	 */
	public boolean decrementable(int edgeWeight) {
		
		if(this.marks < edgeWeight) {
			
			return false;
		}
		return true;
	}

	/**
	 * Setzt die Markenanzahl um edgeWeight herab, sofern sie nicht kleiner ist, als edgeWeight.
	 * @param edgeWeight
	 * Das Kantengewicht einer anliegenden Kante.
	 */
	public void decrementMarks(int edgeWeight) {
		
		if(this.marks >= edgeWeight) {
			
			this.marks -= edgeWeight;
		}
	}

	/**
	 * Erhöht das Kantengewicht um edgeWeight.
	 * @param edgeWeight
	 * Das Kantengewicht einer anliegenden Kante.
	 */
	public void incrementMarks(int edgeWeight) {
		
		this.marks += edgeWeight;
	}
	/**
	 * Setzt die Start-Markenanzahl.
	 * @param marks
	 */
	public void setStartMarks(int marks) {
		
		if(marks >= 0) {
		
			this.startMarks = marks;
		}
	}

	/**
	 * Getter-Funktion.
	 * @return int
	 */
	public int getStartMarks() {
		return this.startMarks;
	}

	/**
	 * Gibt die ursprüngliche Start-Markenanzahl der Stelle zurück.
	 * @return int
	 */
	public int getOriginalStartMarks() {
		
		return this.originalStartMarks;
	}

	/**
	 * Setzt die ursprüngliche Start-Markenanzahl.
	 * @param originalStartMarks
	 */
	public void setOriginalStartMarks(int originalStartMarks) {
		
		this.originalStartMarks = originalStartMarks;
	}

	@Override
	public Place copyWithNewId(String newId) {
		
		return new Place(newId, this.BASE_ID);
	}
}
