package icons;

import java.awt.Color;
import java.awt.Component;
import java.awt.Graphics;
import java.awt.Graphics2D;

import adapter.IconAdapter;

/**
 * Zeichnet das ClearTextIcon.
 * Erbt von IconAdapter.
 */
public class ClearTextIcon extends IconAdapter{

	// Legt fest ob es sich um die Rollover-Version handelt.
	private final boolean rollOver;
	
	/**
	 * Der Konstruktor der Klasse.
	 * @param width
	 * @param height
	 * @param rollOver
	 * Legt fest, ob es sich um die Rollover-Version des Icons handelt.
	 */
	public ClearTextIcon(int width, int height, boolean rollOver) {
		
		super(width, height);
		
		this.rollOver = rollOver;
	}

	@Override
	public void paintIcon(Component c, Graphics g, int x, int y) {
		
		Graphics2D g2 = (Graphics2D) g;
		
		g2.setColor(Color.WHITE);
		
		g2.fillRect(1, 2, this.WIDTH - 2, this.HEIGHT - 2);
		
		if(this.rollOver) {
		
			g2.setColor(Color.LIGHT_GRAY);
			
			g2.drawRect(0, 1, this.WIDTH, this.HEIGHT);
		}
			
		g2.setColor(Color.BLACK);
		
		g2.drawString("Text", 2, this.MIDDLE_Y + 5);
		
		int halfLength = this.WIDTH / 2;
		
		g2.drawLine(this.MIDDLE_X - halfLength, this.MIDDLE_Y, this.MIDDLE_X + halfLength, this.MIDDLE_Y);		
	}

}
