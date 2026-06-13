package gui;

import java.awt.event.MouseEvent;
import org.graphstream.ui.view.ViewerPipe;
import adapter.ViewerListenerAdapter;

/**
 * Ein Listener für den {@link ReachabilityGraphView}.<br>
 * Erbt von {@link adapter.ViewerListenerAdapter}.
 */
public class ReachabitlityGraphListener extends ViewerListenerAdapter{
	
	private ViewerPipe viewerPipe;
	
	/**
	 * Der Konstruktor der Klasse.
	 * @param tab
	 * {@link TabPanel}. Der dazugehörige Tab.
	 * @param viewerPipe
	 */
	public ReachabitlityGraphListener(TabPanel tab, ViewerPipe viewerPipe) {
		
		this.tab = tab;
		
		this.viewerPipe = viewerPipe;
	}	
	
	/**
	 * Beim Klick auf ein Graph-Element wird die id mitgegeben. Kanten sind so nicht auswählbar.
	 */
	@Override
	public void buttonPushed(String id) {
		
		// Starte eine Aktion.
		this.tab.getPetriConnectReach().onReachGraphItemClicked(id);	
	}
	
	@Override
	public void mousePressed(MouseEvent me) {
		viewerPipe.pump();
	}

	@Override
	public void mouseReleased(MouseEvent me) {
		viewerPipe.pump();
	}
}
