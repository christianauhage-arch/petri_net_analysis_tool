package icons;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Component;
import java.awt.Graphics;
import java.awt.Graphics2D;

import adapter.IconAdapter;

/**
 * Zeichnet das PlusIcon.
 * Erbt von IconAdapter.
 */
public class PlusIcon extends IconAdapter{

	/**
	 * Der Konstruktor der Klasse.
	 * @param width
	 * @param height
	 */
	public PlusIcon(int width, int height) {
		
		super(width, height);
	}

	@Override
	public void paintIcon(Component c, Graphics g, int x, int y) {
		
		Graphics2D g2 = (Graphics2D) g;
		
		g2.setStroke(new BasicStroke(4));
		
		Color color = new Color(20, 140, 42);
		
		g2.setColor(color);
		
		int halfLength = this.WIDTH / 6;
		
		g2.drawLine(this.MIDDLE_X - halfLength, this.MIDDLE_Y, this.MIDDLE_X + halfLength, this.MIDDLE_Y);	
		
		g2.drawLine(this.MIDDLE_X , this.MIDDLE_Y - halfLength, this.MIDDLE_X, this.MIDDLE_Y + halfLength);
		
		g2.setStroke(new BasicStroke(1));
	}
}
