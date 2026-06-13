package statics;

import java.awt.Cursor;
import java.awt.Graphics2D;
import java.awt.Point;
import java.awt.Toolkit;
import java.awt.image.BufferedImage;
import gui.ToolBar;
import icons.MarkEdgeIcon;
import icons.NewEdgeIcon;
import icons.NewPlaceIcon;
import icons.NewTransitionIcon;

/**
 * Stellt verschiedene grafische Darstellungen von Cursors zur Verfügung.
 */
public class CursorSet {
	
	/**
	 * Der Default-Cursor.
	 */
	final public Cursor DEFAULT_CURSOR = new Cursor(Cursor.DEFAULT_CURSOR);
	
	/**
	 * Der Cursor, der angezeigt werden soll, wenn die Funktion "Neue Stelle" aktiviert ist.
	 */
	final public Cursor PLACE_CURSOR;
	
	/**
	 * Der Cursor, der angezeigt werden soll, wenn die Funktion "Neue Transition" aktiviert ist.
	 */
	final public Cursor TRANSITION_CURSOR;
	
	/**
	 * Der Cursor, der angezeigt werden soll, wenn die Funktion "Neue Kante" aktiviert ist.
	 */
	final public Cursor EDGE_CURSOR;
	
	/**
	 * Der Cursor, der angezeigt werden soll, wenn die Funktion "Kante markieren" aktiviert ist.
	 */
	final public Cursor MARK_EDGE_CURSOR;
	
	/**
	 * Der Konstruktor der Klasse.
	 */
	public CursorSet() {
	    
		Toolkit toolkit = Toolkit.getDefaultToolkit();
	    
		BufferedImage image = new BufferedImage(ToolBar.iconWidth, ToolBar.iconHeight, BufferedImage.TYPE_INT_ARGB);
	    
		Graphics2D g2 = (Graphics2D) image.getGraphics();
	    
		Point point = new Point(18,18);
	    
		// PlaceIcon
	    NewPlaceIcon  placeIcon = new NewPlaceIcon(ToolBar.iconWidth, ToolBar.iconHeight);
	    
	    placeIcon.paintIcon(null, g2, 0, 0);
	    
	    this.PLACE_CURSOR = toolkit.createCustomCursor(image, point, "place_cursor");
	    
	    //TransitionIcon
	    image = new BufferedImage(ToolBar.iconWidth, ToolBar.iconHeight, BufferedImage.TYPE_INT_ARGB);
	    
	    g2 = (Graphics2D) image.getGraphics();
	    
	    NewTransitionIcon transitionIcon = new NewTransitionIcon(ToolBar.iconWidth, ToolBar.iconHeight);
	    
	    transitionIcon.paintIcon(null, g2, 0, 0);
	    
	    this.TRANSITION_CURSOR = toolkit.createCustomCursor(image, point, "transition_cursor");
	    
	    //NewEdgeIcon
	    point = new Point(7,18);
	    
	    image = new BufferedImage(ToolBar.iconWidth, ToolBar.iconHeight, BufferedImage.TYPE_INT_ARGB);
	    
	    g2 = (Graphics2D) image.getGraphics();
	    
	    NewEdgeIcon newEdgeIcon = new NewEdgeIcon(ToolBar.iconWidth, ToolBar.iconHeight);
	    
	    newEdgeIcon.paintIcon(null, g2, 0, 0);
	    
	    EDGE_CURSOR = toolkit.createCustomCursor(image, point, "arc_cursor");
	    
	    //MarkEdgeIcon
	    image = new BufferedImage(ToolBar.iconWidth, ToolBar.iconHeight, BufferedImage.TYPE_INT_ARGB);
	    
	    g2 = (Graphics2D) image.getGraphics();
	    
	    MarkEdgeIcon markEdgeIcon = new MarkEdgeIcon(ToolBar.iconWidth, ToolBar.iconHeight);
	    
	    markEdgeIcon.paintIcon(null, g2, 0, 0);
	    
	    MARK_EDGE_CURSOR = toolkit.createCustomCursor(image, point, "arc_cursor");	      
	}
}
