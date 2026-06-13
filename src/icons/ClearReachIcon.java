package icons;

import java.awt.Color;
import java.awt.Component;
import java.awt.Graphics;
import java.awt.Graphics2D;
import adapter.IconAdapter;

/**
 * Zeichnet das ClearReachIcon.
 * Erbt von IconAdapter.
 */
public class ClearReachIcon extends IconAdapter{

	/**
	 * Der Konstruktor der Klasse.
	 * @param width
	 * @param height
	 */
	public ClearReachIcon(int width, int height) {
		
		super(width, height);
	}

	@Override
	public void paintIcon(Component c, Graphics g, int x, int y) {
		
		Graphics2D g2 = (Graphics2D) g;
		
		g2.setColor(Color.RED);
		
		g2.fillRect(2, 8, this.WIDTH - 4, this.HEIGHT - 13);
		
		g2.setColor(Color.BLACK);
		
		g2.drawString("(0)", this.MIDDLE_X - 6, this.MIDDLE_Y + 6);
	}
}
