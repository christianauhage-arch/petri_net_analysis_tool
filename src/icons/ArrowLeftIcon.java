package icons;

import java.awt.BasicStroke;
import java.awt.Component;
import java.awt.Graphics;
import java.awt.Graphics2D;
import adapter.IconAdapter;

/**
 * Erstellt das Schließen-Kreuz für die Tabs.
 * Erbt von IconAdapter.
 */
public class ArrowLeftIcon extends IconAdapter{
	

	/**
	 * Der Konstruktor der Klasse.
	 * @param width
	 * @param height
	 */
	public ArrowLeftIcon(int width, int height) {
		
		super(width, height);
	}

	@Override
	public void paintIcon(Component c, Graphics g, int x, int y) {
		
		Graphics2D g2 = (Graphics2D) g;
		
		g2.setColor(ArrowRightIcon.color);
		
		g2.setStroke(new BasicStroke(4));
		
		int startX = this.WIDTH / 2 - this.WIDTH / 4+ 1;
		
		int zielX = this.WIDTH / 2 + this.WIDTH / 4;
		
		int yPos = this.HEIGHT / 2;
		
		g2.drawLine(startX, yPos, zielX, yPos);
		
		g2.drawLine(startX - 3, yPos, startX + 3, yPos - 6);
		
		g2.drawLine(startX - 3, yPos, startX + 3, yPos + 6);
		
		g2.setStroke(new BasicStroke(0));		
	}
}
