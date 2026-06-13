package parsing;

import java.io.File;

import interfaces.GraphItem;
import interfaces.Petrinet;
import petri_model.ModelEdge;
import petri_model.Place;
import petri_model.Transition;

/**
 * Geerbter PNMLParser mit den überschriebenen Methoden.
 */
public class PNMLParser extends PNMLWopedParser{

	private Petrinet petrinet;

	/**
	 * Der Konstruktor der Klasse.
	 * @param pnml
	 * Die pnml-Datei
	 * @param petrinet
	 * {@link interfaces.Petrinet}
	 */
	public PNMLParser(File pnml, Petrinet petrinet) {
		
		super(pnml);
		
		this.petrinet = petrinet;
		
		this.initParser();
		
		this.parse();
		
		// Petrinet.sortedPlaces erzeugen.
		this.petrinet.sortPlaces();
	}
	
	/**
	 * Erzeugt eine neue Transition.
	 * @param id
	 * String
	 */
	@Override
	public void newTransition(final String id) {

		Transition transition = new Transition(id, this.petrinet.nodeId());
		
		this.petrinet.appendTransition(transition);
	}

	/**
	 * Erzeugt eine neue Stelle
	 * @param id
	 * String
	 */
	@Override
	public void newPlace(final String id) {

		Place place = new Place(id, this.petrinet.nodeId());
		
		this.petrinet.appendPlace(place);
	}
	
	/**
	 * Erzeugt eine neue Kante.
	 * @param id
	 * String
	 * @param name
	 * String
	 * @param source
	 * String 
	 * @param target
	 * String
	 * @param weight
	 * String. Das Kantengewicht.
	 */
	@Override
	public void newArc(final String id, final String name, final String source, final String target, final String weight) {

		ModelEdge edge = null;
		
		int w = 1;
		
		try {
			w = Integer.parseInt(weight);
			
		}catch (Exception e){}
		
		//DIESE STELLE IST BESONDERS KRITISCH, WEIL DIE ARC UNBEDINGT ALS LETZTES KOMMEN MÜSSEN!
		edge = new ModelEdge(id, this.petrinet.nodeId(), this.petrinet.getItemById(source), this.petrinet.getItemById(target), w);
		
		if(name == null) edge.setName("");
		
		else edge.setName(name);
		
		this.petrinet.appendEdge(edge);
	}

	/**
	 * Setzt die Koordinaten eines Graph-Elementes auf Grund seiner Id.
	 * @param id
	 * String
	 * @param x
	 * String
	 * @param y
	 * String
	 */
	@Override
	public void setPosition(final String id, final String x, final String y) {

		GraphItem item = this.petrinet.getItemById(id);
		
		// Davon ausgehend, dass die Koordinaten ganze Zahlenwerte sind.
		int xKordinate = Integer.parseInt(x);
		
		int yKordinate = Integer.parseInt(y) * -1;
		
		item.setPosition(xKordinate, yKordinate);
	}

	/**
	 * Setze den Namen eines Knotens auf Grund seiner Id.
	 * @param id
	 * String
	 * @param name
	 * String
	 */
	@Override
	public void setName(final String id, final String name) {

		String n = name;
		
		if(n == null) n = "";
		
		this.petrinet.getItemById(id).setName(n);
	}

	/**
	 * Setzt die Markenanzahl einer Stelle auf Grund seiner Id.
	 * @param id
	 * String
	 * @param tokens
	 * String
	 */
	@Override
	public void setTokens(final String id, final String tokens) {

		int marks = Integer.parseInt(tokens);
		
		// Setzt die Markenanzahl als aktuelle Markenanzahl.
		((Place)this.petrinet.getItemById(id)).setMarks(marks);
		
		// Setzt die Markenanzahl als Start-Markenanzahl.
		((Place)this.petrinet.getItemById(id)).setStartMarks(marks);
		
		// Setzt die Markenanzahl als unveränderliche, original-geladene Markenanzahl.
		// Damit kann festgestellt werden, ob nach Änderung der gesamten Markierung die ursprüngliche Start-Markierung wiederhergestellt wurde.
		((Place)this.petrinet.getItemById(id)).setOriginalStartMarks(marks);
	}
}
