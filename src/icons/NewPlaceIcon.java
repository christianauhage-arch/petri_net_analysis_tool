package icons;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Component;
import java.awt.Graphics;
import java.awt.Graphics2D;
import adapter.IconAdapter;

/**
 * Zeichnet das NewPlaceIcon.
 * Erbt von IconAdapter.
 */
public class NewPlaceIcon extends IconAdapter{

	/**
	 * Der Konstruktor der Klasse.
	 * @param width
	 * @param height
	 */
	public NewPlaceIcon(int width, int height) {
		
		super(width, height);
	}

	@Override
	public void paintIcon(Component c, Graphics g, int x, int y) {
		
		Graphics2D g2 = (Graphics2D) g;
		
		int upLeftX = this.MIDDLE_X - this.WIDTH / 2 + 3;
		
		int upLeftY = this.MIDDLE_Y - this.HEIGHT / 3 + 1;
		
		int radius = this.WIDTH / 2 + 6;
		
		g2.setColor(Color.ORANGE);
		
		g2.setStroke(new BasicStroke(4));
		
		g2.drawArc(upLeftX, upLeftY, radius, radius, 0, 360);
		
		g2.setColor(Color.BLACK);
		
		g2.drawString("P", this.MIDDLE_X - 3, this.MIDDLE_Y + 6);	
	}
}
