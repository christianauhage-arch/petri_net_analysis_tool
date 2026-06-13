package icons;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Component;
import java.awt.Graphics;
import java.awt.Graphics2D;

import adapter.IconAdapter;

/**
 * Zeichnet das ArrowRightIcon.
 * Erbt von IconAdapter.
 */
public class ArrowRightIcon extends IconAdapter{

	/**
	 * Die gelbe Farbe des Pfeiles.
	 */
	static final Color color = new Color(179, 165, 48);
	
	/**
	 * Der Konstruktor der Klasse.
	 * @param width
	 * @param height
	 */
	public ArrowRightIcon(int width, int height) {
		
		super(width, height);
	}

	@Override
	public void paintIcon(Component c, Graphics g, int x, int y) {
		
		Graphics2D g2 = (Graphics2D) g;
		
		g2.setColor(color);
		
		g2.setStroke(new BasicStroke(4));
		
		int startX = this.MIDDLE_X - this.WIDTH / 4;
		
		int zielX = this.MIDDLE_X + this.WIDTH / 4 - 1;
		
		int yPos = this.MIDDLE_Y;
		
		g2.drawLine(startX, yPos, zielX, yPos);
		
		g2.drawLine(zielX + 3, yPos, zielX - 3, yPos - 6);
		
		g2.drawLine(zielX + 3, yPos, zielX - 3, yPos + 6);
		
		g2.setStroke(new BasicStroke(0));		
	}
}
