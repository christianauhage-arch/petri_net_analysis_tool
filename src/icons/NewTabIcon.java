package icons;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Component;
import java.awt.Graphics;
import java.awt.Graphics2D;

import adapter.IconAdapter;

/**
 * Zeichnet das NewTabIcon.
 * Erbt von IconAdapter.
 */
public class NewTabIcon extends IconAdapter{

	/**
	 * Der Konstruktor der Klasse.
	 * @param width
	 * @param height
	 */
	public NewTabIcon(int width, int height) {
		
		super(width, height);
	}

	@Override
	public void paintIcon(Component c, Graphics g, int x, int y) {
		
		Graphics2D g2 = (Graphics2D) g;
		
		g2.setColor(Color.BLACK);
		
		// halbe Länge einer Seite festlegen
		int halfLength = this.WIDTH / 4;
		
		// Punkte festlegen
		int leftX = this.MIDDLE_X - halfLength;
		
		int rightX = this.MIDDLE_X + halfLength;
		
		int topY = this.MIDDLE_Y - halfLength;
		
		int bottomY = this.MIDDLE_Y + halfLength;
		
		// Untere Linie
		g2.drawLine(leftX, bottomY, rightX, bottomY);
		
		// linke Linie
		g2.drawLine(leftX, topY, leftX, bottomY);
		
		// rechte Linie
		g2.drawLine(rightX, topY, rightX, bottomY);
		
		// Pluszeichen		
		g2.drawString("+", this.MIDDLE_X - 2, this.MIDDLE_Y + 5);
		
		// Stil anpassen.
		g2.setStroke(new BasicStroke(3));
		
		g2.setColor(Color.BLUE);
		
		// Obere Linie
		g2.drawLine(leftX +1, topY, rightX - 1, topY);
		
		g2.setStroke(new BasicStroke(1));		
	}

}
