package petri_model;

import interfaces.GraphItem;


/**
 * Implementiert die Kante eines Petrinetzes modellhaft.<br>
 * Erbt von {@link interfaces.GraphItem}.
 */
public class ModelEdge extends GraphItem {

	/**
	 * Der Ursprungsknoten der Kante.
	 */
	public final GraphItem source;
	
	/**
	 * Der Zielknoten der Kante.
	 */
	public final GraphItem target;
	
	// Das Kantengewicht.
	private int weight = 1;
	
	/**
	 * Der Konstruktor der Klasse.
	 * @param id
	 * String
	 * @param nodeId
	 * String
	 * @param source
	 * {@link interfaces.GraphItem}
	 * @param target
	 * {@link interfaces.GraphItem}
	 * @param weight
	 * int
	 */
	public ModelEdge(String id, String nodeId, GraphItem source, GraphItem target, int weight) {
		
		super(id, nodeId);
		
		this.source = source;
		
		this.target = target;
		
		if(weight > 1) this.weight = weight;
	}
	
	/**
	 * Klont das this-Objekt. Wichtig für das Klonen von {@link interfaces.Petrinet},<br>
	 * um unabhängig vom Original die Analyse durchführen zu können.
	 * @return ModelEdge
	 */
	@Override
	public ModelEdge copy() {
		
		return new ModelEdge(this.id, this.BASE_ID, this.source.copy(), this.target.copy(), this.weight);		
	}
	
	/**
	 * <span style='color: red;'>DISCOURAGED! DON'T USE!</span>
	 * @param id
	 * @return ModelEdge
	 */
	@Override
	public ModelEdge copyWithNewId(String newId) {
		
		return new ModelEdge(newId, this.BASE_ID, this.source.copy(), this.target.copy(), this.weight);
	}
	
	/**
	 * Getter-Funktion
	 * @return source
	 */
	public GraphItem getSource() {
		
		return this.source;
	}

	/**
	 * Kann das Kantengewicht ändern.
	 * @param plus
	 * boolean. true bedeutet plus, false minus.
	 */
	public void changeWeight(boolean plus) {
		
		if(plus) this.weight++;
		
		else if(this.weight > 0) this.weight--;
	}
	
	/**
	 * Getter-Funktion
	 * @return weight
	 */
	public int getWeight() {
		
		return this.weight;
	}
}
