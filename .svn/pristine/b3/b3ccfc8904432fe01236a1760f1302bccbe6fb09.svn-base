package icons;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Component;
import java.awt.Graphics;
import java.awt.Graphics2D;

import adapter.IconAdapter;

/**
 * Zeichnet das MarkEdgeIcon.
 * Erbt von IconAdapter.
 */
public class MarkEdgeIcon extends IconAdapter{

	/**
	 * Der Konstruktor der Klasse.
	 * @param width
	 * @param height
	 */
	public MarkEdgeIcon(int width, int height) {
		
		super(width, height);
	}

	@Override
	public void paintIcon(Component c, Graphics g, int x, int y) {
		
		Graphics2D g2 = (Graphics2D)g;
		
		g2.setColor(Color.RED);
		
		g2.setStroke(new BasicStroke(4));
		
		int yCo = this.MIDDLE_Y + 1;
		
		int xRight = this.WIDTH - 2;
		
		g2.drawLine(0, yCo, xRight, yCo);
		
		int arrowPos = 6;
		
		int arrowRight = 8;
		
		g2.drawLine(2, yCo, arrowRight , yCo - arrowPos);
		
		g2.drawLine(2, yCo, arrowRight, yCo + arrowPos);
		
	}

}
