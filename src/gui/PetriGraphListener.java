package gui;

import java.awt.event.MouseEvent;
import org.graphstream.ui.geom.Point3;
import org.graphstream.ui.view.ViewerPipe;
import adapter.ViewerListenerAdapter;
import interfaces.GraphItem;
import interfaces.Petrinet;
import main.Controller;
import main.PetriConnectReach;
import main.ToolBarConnectPetri;

/**
 * Durch erben von {@link adapter.ViewerListenerAdapter} implementiert diese Klasse ViewerListener, MouseListener und MouseMotionListener für {@link gui.PetriGraph}.
 */
public class PetriGraphListener extends ViewerListenerAdapter{

	//Dies sind die relativen Positionen, wie sie auch in eine Pnml-Datei gehören.
	private double xPos;
	
	private double yPos;
	
	final private ToolBar toolBar;
	
	final private ViewerPipe viewerPipe;
	
	final private PetriGraph petriGraph;
	
	// Die verbindende Klasse zwischen PetriGraph und ReachabilityGraphView.
	final private PetriConnectReach petriConnectReach;
	
	// Das dem PetriGraphen zugrundeliegende Petrinetz.
	final private Petrinet petrinet;
	
	final private Controller controller;
	
	/**
	 * Konstruktor der Klasse.
	 * @param tab
	 * {@link TabPanel}
	 * @param toolBar
	 * {@link ToolBar}
	 * @param viewerPipe
	 * Die viewerPipe.
	 * @param petriGraph
	 * {@link PetriGraph}
	 */
	public PetriGraphListener(TabPanel tab, ToolBar toolBar, ViewerPipe viewerPipe, PetriGraph petriGraph) {
		
		this.tab = tab;
		
		this.toolBar = toolBar;
		
		this.viewerPipe = viewerPipe;
		
		this.petriGraph = petriGraph;
		
		this.petrinet = petriGraph.getPetrinet();
		
		this.controller = this.tab.controller;
		
		this.petriConnectReach = this.tab.getPetriConnectReach();
	}

	/**
	 * Diese Methode wird ausgeführt, wenn auf ein Element von GraphStream geklickt wird.
	 */
	@Override
	public void buttonPushed(String id) { // Diese Funktion wird scheinbar nur ausgeführt, wenn auch wirklich ein Item angeklickt wird.
		
		 // Wenn die Knoten Petrigraph.borderNodes sind, sind sie nicht Teil des petrinetzes, sondern dienen nur der Performanz.
		if(this.petriGraph.isBorderNode(id)) return;
		
		// Setze die Position des aktuellen Elementes. Dies geschieht auch außerhalb des Editor-Modus.
		GraphItem item = this.petrinet.getPetriItemByBaseId(id);
		
		item.setPosition(xPos, yPos);

		// Hier befinden wir uns im Editormodus.
		if(this.controller.getEditorMode()) {
			
			ToolBarConnectPetri tbcp =	this.tab.getToolbarConnectPetri();
			
			// Es ist möglich, dass dieses Verbindungselement von Toolbar und Petrigraph noch nicht initialisiert ist.
			if(tbcp == null) {
				
				tbcp = new ToolBarConnectPetri(this.controller, this.petriGraph);
				
				this.tab.setToolbarConnectPetri(tbcp);				
			}
			// actionMode 1 oder 2 bedeutet, dass hier eine neue Stelle oder Transition hinzugefügt werden kann.
			// In diesem Fall sollen hier keine anderen Elemente markiert werden.
			if(tbcp.getActionMode() != 1 && tbcp.getActionMode() != 2) {
				
				// Markiere das Element.
				tbcp.setMarkedItem(this.petrinet.getPetriItemByBaseId(id));
			}
		// Hier sind wir nicht im Editor-Modus. D.h., eine Transition kann geschaltet oder eine Stelle markiert werden.
		}else this.petriConnectReach.onPetriGraphItemClicked(id);	
	}

	/**
	 * Diese Methode wird beim Loslassen der Mousetaste ausgelöst.
	 */
	@Override
	public void mouseReleased(MouseEvent me) {
		
		// Berechne this.posX und this.posY.
		calculateXY(me.getX(), me.getY());
		
		
		if(this.controller.getEditorMode()&& this.tab.getToolbarConnectPetri() != null) {
			if(me.getButton() == MouseEvent.BUTTON1 ) { // Linksklick.
				
				// Per Linksklick wird ein neues Element hinzugefügt.
				this.tab.getToolbarConnectPetri().newElement(this.xPos, this.yPos);
				
				// Mit einem Rechtsklick wird die aktuelle Funktionsauswahl im Editor-Modus aufgehoben.
			}else if(me.getButton() == MouseEvent.BUTTON3) { // Rechtsklick
				
			    this.tab.getToolbarConnectPetri().setActionMode(0);
			}
		}
		this.viewerPipe.pump();		
	}
	
	/**
	 * Wird durch die Bewegung der Mouse ausgelöst.
	 */
	@Override
    public void mouseMoved(MouseEvent e) {
		
		// Berechne this.posX und this.posY.
		calculateXY(e.getX(), e.getY());
	}
	
	// Berechnet die this.xPos und this.yPos.
	private void calculateXY(int x, int y) {	
		
		// Umrechnung für GraphStream.
		Point3 gu = this.tab.getViewPanel().getCamera().transformPxToGu(x, y);
		
		this.xPos = gu.x;
		
		this.yPos = gu.y;
		
		// Setze die Label für X/Y in der Editor-Toolbar oben rechts.
		if(this.controller.getEditorMode()) {
			
			this.toolBar.setXY(this.xPos, this.yPos);
		}
	}
}
