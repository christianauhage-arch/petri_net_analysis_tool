package icons;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Component;
import java.awt.Graphics;
import java.awt.Graphics2D;

import adapter.IconAdapter;

/**
 * Zeichnet das CloseTabIcon.
 * Erbt von IconAdapter.
 */
public class CloseTabIcon extends IconAdapter{

	private final Color color;
	
	private final int STROKE_WIDTH;
	
	/**
	 * Der Konstruktor der Klasse.
	 * @param width
	 * @param height
	 * @param color
	 * Legt fest, ob es sich um die rote Version des Icons handelt.
	 */
	public CloseTabIcon(int width, int height, boolean color) {
		
		super(width, height);
		
		if(color) {
			
			this.color = Color.RED;
			
			this.STROKE_WIDTH = 3;
		}
			
		else {
		
			this.color = Color.BLACK;
			
			this.STROKE_WIDTH = 1;
		}
	}

	@Override
	public void paintIcon(Component c, Graphics g, int x, int y) {
		
		Graphics2D g2 = (Graphics2D) g;
		
		g2.setStroke(new BasicStroke(this.STROKE_WIDTH));
		
		g2.setColor(this.color);
		
		int halfLength = this.WIDTH / 2;
		
		int leftX = this.MIDDLE_X - halfLength;
		
		int rightX = this.MIDDLE_X + halfLength;
		
		g2.drawLine(leftX, this.MIDDLE_Y - halfLength, rightX, this.MIDDLE_Y + halfLength);	
		
		g2.drawLine(leftX, this.MIDDLE_Y + halfLength, rightX, this.MIDDLE_Y - halfLength);
		
		g2.setStroke(new BasicStroke(1));
	}
}
