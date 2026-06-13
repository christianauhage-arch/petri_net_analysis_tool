package icons;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Component;
import java.awt.Graphics;
import java.awt.Graphics2D;

import adapter.IconAdapter;

/**
 * Zeichnet das NewTransitinoIcon.
 * Erbt von IconAdapter.
 */
public class NewTransitionIcon extends IconAdapter{

	/**
	 * Der Konstruktor der Klasse.
	 * @param width
	 * @param height
	 */
	public NewTransitionIcon(int width, int height) {
		
		super(width, height);
	}

	@Override
	public void paintIcon(Component c, Graphics g, int x, int y) {
		
		Graphics2D g2 = (Graphics2D) g;
		
		g2.setColor(new Color(23,143,37));
		
		g2.setStroke(new BasicStroke(2));
		
		// halbe Länge einer Seite festlegen
		int X = this.WIDTH / 6;
		
		int Y = this.HEIGHT / 4;
		
		int lengthX = X * 4;
		
		int lengthY = this.HEIGHT / 2 + 2;
		
		g2.drawRect(X, Y, lengthX, lengthY);

		g2.setColor(Color.BLACK);
		
		g2.drawString("T", this.MIDDLE_X - 3, this.MIDDLE_Y + 6);	
	}
}
