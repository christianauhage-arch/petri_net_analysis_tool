package adapter;

import java.awt.Cursor;

import javax.swing.Icon;
import javax.swing.JButton;

/**
 * Erbt von JButton.<br>
 * Nutzt ein Icon und setzt den ToolTipText.
 */
public class ToolButton extends JButton{
	
	/**
	 * Erstellt einen Button mit Icon und ToolTipText.<br>
	 * Entfernt die Umrandung.
	 * @param icon
	 * @param toolTipText
	 */
	public ToolButton(Icon icon, String toolTipText) {
		
		super();
		
		this.setBorder(null);
		
		this.setToolTipText(toolTipText);
		
		this.setIcon(icon);
		
		this.setCursor(new Cursor(Cursor.HAND_CURSOR));
	}
}
