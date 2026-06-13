package adapter;

import javax.swing.Icon;
// Fertig kommentiert.
/**
 * Alle Icons dieses Programms erben von dieser Klasse.<br>
 * Dadurch kann man gleich auf die mittlere x- bzw. y-Position zugreifen.<br>
 * Implementiert das Interface Icon.<br>
 * Auch die überschriebenen Methoden sind implementiert.
 */
public abstract class IconAdapter implements Icon{

	/**
	 * Die Breite des Icons.
	 */
	public final int WIDTH;
	
	/**
	 * Die Höhe des Icons.
	 */
	public final int HEIGHT;
	
	/**
	 * Der mittlere x-Wert.
	 */
	protected final int MIDDLE_X;
	
	/**
	 * Der mittlere y-Wert.
	 */
	protected final int MIDDLE_Y;
	
	/**
	 * width gibt die Breite, height die Höhe des Icons an.<br>
	 * Der mittlere x- und y-Wert wird berechnet.
	 * @param width
	 * @param height
	 */
	public IconAdapter(int width, int height) {
		
		this.WIDTH = width;
		
		this.HEIGHT = height;
		
		this.MIDDLE_X = width / 2;
		
		this.MIDDLE_Y = height / 2;
	}
	
	/**
	 * Gibt die Breite des Icons zurück.
	 */
	@Override
	public int getIconWidth() {
		
		return this.WIDTH;
	}
	
	/**
	 * Gibt die Höhe des Icons zurück.
	 */
	@Override
	public int getIconHeight() {
		
		return this.HEIGHT;
	}
}
