package gui;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Toolkit;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTabbedPane;
import javax.swing.WindowConstants;
import main.Controller;

/**
 * Bildet den Äußeren Rahmen, von JFrame erbend.<br>
 * Die konstanten Elemente sind die {@link gui.MenuBar}, die {@link gui.ToolBar}, das JTabbedPane und das statusLabel.
 * Die Bereiche für Petrinetz, EG und Text sind an die {@link gui.TabPanel}'s im JTabbedPane gebunden.
 */
public class OuterFrame extends JFrame{

	private final static String title = "Auhage, Christian, Matrikelnummer: 4187199";
	
	private final JTabbedPane tabbedPane;
	
	//Der firstTab soll nicht löschbar sein
	private final TabPanel firstTab;
	
	private final JLabel statusLabel;
	
	private final MenuBar menuBar;
	
	private final ToolBar toolBar;
	
	/**
	 * Konstruktor für OuterFrame.
	 * @param language
	 * 0 steht für deutsch, 1 für englisch.
	 * @param controller
	 * Die zentrale Kontroll-Einheit.
	 */	
	public OuterFrame(int language, Controller controller) {
		
		super(title);
		
		// Fenstergröße (siehe Demo)
		
		// Höhenverhältnis
		double hoeheProzent = 0.8; 
		
		// Seitenverhältnis des Fensters
		double seiteProzent = 20.0 / 10.0; 
		
		// Größe des Bildschirms
		Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
		
		// Berechnung der Fenstergröße
		int outerY =  (int) (screenSize.height * hoeheProzent);
		
		int outerX = (int) (outerY * seiteProzent);
		
		// Größe setzen.
	    setBounds((screenSize.width - outerX) / 2, (screenSize.height - outerY) / 2, outerX, outerY);
	    
		this.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
		
		JPanel panelForMenus = new JPanel(new BorderLayout());
		
		this.add(panelForMenus, BorderLayout.NORTH);
		
		this.menuBar = new MenuBar(this, controller);
		
		panelForMenus.add(menuBar, BorderLayout.NORTH);
		
		this.toolBar = new ToolBar(controller, this);
		
		panelForMenus.add(toolBar, BorderLayout.SOUTH);
		
		this.statusLabel = new JLabel("");
		
		this.add(this.statusLabel, BorderLayout.SOUTH);
		
		this.tabbedPane = new JTabbedPane();
		
		this.add(this.tabbedPane);
		
		// Der erste, nicht löschbare Tab
		this.firstTab = new TabPanel(controller, this, true);
		
		controller.setCurrentTab(this.firstTab);
		
		this.tabbedPane.add(this.firstTab);	
		
		this.tabbedPane.addChangeListener((l)->{
			
			//Nötig, damit der Controller auf den ausgewählten Tab wechselt.
			controller.setCurrentTab(((TabPanel)tabbedPane.getSelectedComponent()));
		});
	}

	/**
	 * Getter-Funktion.
	 * @return JTabbedPane
	 */
	JTabbedPane getTabbedPane() {
		
		return this.tabbedPane;		
	}
	
	
	/**
	 * Setzt den Text der Statusleiste.
	 * @param text
	 * Der String dazu.
	 */
	public void setStatusLine(String text) {
		
		this.statusLabel.setText(" " + text);
	}

	/**
	 * Gibt die Breite des inneren Fensters zurück.
	 * @return int
	 */
	int getFrameSizeX() {
		
		return this.getSize().width - 2 * this.getInsets().left;
	}
	
	/**
	 * Gibt die Höhe des inneren Fensters zurück.
	 * @return int
	 */
	int getFrameSizeY() {
		
		return this.getSize().height - this.getInsets().top - this.getInsets().bottom;
	}
	
	/**
	 * Gibt die MenuBar zurück.
	 * @return
	 * {@link MenuBar}
	 */
	public MenuBar getMenu() {
		
		return this.menuBar;
	}
	
	/**
	 * Gibt die ToolBar zurück.
	 * @return
	 * {@link ToolBar}
	 */
	public ToolBar getToolBar() {
		
		return this.toolBar;
	}
}
