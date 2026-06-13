package icons;

import java.awt.Color;
import java.awt.Component;
import java.awt.Graphics;
import java.awt.Graphics2D;

import adapter.IconAdapter;

/**
 * Zeichnet das DeleteElementIcon.
 * Erbt von IconAdapter.
 */
public class DeleteElementIcon extends IconAdapter{

	/**
	 * Der Konstruktor der Klasse.
	 * @param width
	 * @param height
	 */
	public DeleteElementIcon(int width, int height) {
		
		super(width, height);
	}

	@Override
	public void paintIcon(Component c, Graphics g, int x, int y) {
		Graphics2D g2 = (Graphics2D) g;
		
		g2.setColor(Color.RED);
		
		g2.fillRect(0, 6, this.WIDTH - 1, this.HEIGHT - 9);
		
		g2.setColor(Color.BLACK);
		
		g2.drawString("del", this.MIDDLE_X - 8, this.MIDDLE_Y + 7);
	}
}
