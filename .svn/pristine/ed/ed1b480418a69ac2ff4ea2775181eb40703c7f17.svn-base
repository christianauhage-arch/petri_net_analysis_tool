package icons;


import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Component;
import java.awt.Graphics;
import java.awt.Graphics2D;

import adapter.IconAdapter;

/**
 * Zeichnet das MinusIcon.
 * Erbt von IconAdapter.
 */
public class MinusIcon extends IconAdapter{

	/**
	 * Der Konstruktor der Klasse.
	 * @param width
	 * @param height
	 */
	public MinusIcon(int width, int height) {
		
		super(width, height);
	}

	@Override
	public void paintIcon(Component c, Graphics g, int x, int y) {
		
		Graphics2D g2 = (Graphics2D) g;
		
		g2.setStroke(new BasicStroke(4));
		
		g2.setColor(Color.RED);
		
		g2.drawLine(this.MIDDLE_X - this.WIDTH / 6, this.MIDDLE_Y, this.MIDDLE_X + this.WIDTH / 6, this.MIDDLE_Y);	
		
		g2.setStroke(new BasicStroke(1));
	}

}
