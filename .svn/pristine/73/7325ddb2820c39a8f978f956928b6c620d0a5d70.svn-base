package gui;


import java.awt.Color;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import javax.swing.BorderFactory;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.JToolBar;
import javax.swing.border.Border;
import statics.CursorSet;
import statics.Strings;
import adapter.MouseListenerAdapter;
import adapter.ToolButton;
import icons.AnalyseIcon;
import icons.ArrowLeftIcon;
import icons.ArrowRightIcon;
import icons.ClearReachIcon;
import icons.ClearTextIcon;
import icons.CloseTabIcon;
import icons.DeleteElementIcon;
import icons.MarkEdgeIcon;
import icons.MinusIcon;
import icons.NewEdgeIcon;
import icons.NewPlaceIcon;
import icons.NewTabIcon;
import icons.NewTransitionIcon;
import icons.PlusIcon;
import icons.ResetIcon;
import main.Controller;
import main.ToolBarConnectPetri;

/**
 * Implementiert die Toolbar im Outerframe.<br>
 * Die Toolbar hat zwei Zustände. Neben dem normalen Modus gibt es den Editor-Modus, welcher im Menü unter Einstellungen aktiviert werden kann und
 * eine andere Toolbar initialisert.
 * Erbt von JToolBar und implementiert das Interface ActionListener.
 */
public class ToolBar extends JToolBar implements ActionListener{
	
	private final Controller controller;
	
	private final OuterFrame outerFrame;
	
	// Buttons für normalen Modus
	 
	// Zur Erhöhung der Marken einer Stelle oder des Kantengewichts (Editor-Modus)
	private final ToolButton marksUp;
	
	// Zur Verminderung der Marken einer Stelle oder des Kantengewichts.
	private final ToolButton marksDown;
	
	// Setzt auf die Startmarkierung zurück.
	private final ToolButton resetMarks;
	
	// Führt die Beschränkheitsanalyse durch.
	private final ToolButton singleAnalysis;
	
	// Öffnet einen neuen Tab.
	private final ToolButton newTabButton;
	
	// Öffnet das vorige Petrinetz, es sei denn, es wurde noch keines geladen. In dem Fall wird die alphabetisch letzte Pnml geladen und man kann
	// "von hinten nach vorne durchschalten".
	private final ToolButton previousPetriButton;
	
	// Das Gegenteil von previousPetriButton.
	private final ToolButton nextPetriButton;
	
	// Löscht die Textarea eines Tabs
	private final ToolButton clearTextArea;
	
	// Setzt den Aktuellen EG auf den Startknoten zurück.
	private final ToolButton clearEG;
	
	// Die Componenten, welche nur im normalen Modus sichtbar sind, werden in diesem Array gesammelt.
	private final JComponent[] components1;
	
	// Buttons für Editor-Modus
	
	// Setzen neuer Stellen.
	private final ToolButton newPlace;
	
	// Setzen neuer Transitionen.
	private final ToolButton newTransition;
	
	// Setzen neuer Kanten durch 1. Klick auf den Startknoten und 2. Klick auf den Zielknoten.
	private final ToolButton newArc;
	
	// Markieren einer Kante durch 1. Klick auf den Startknoten und 2. Klick auf den Zielknoten. Anschließend können Id, Name und Kantengewicht bearbeitet werden.
	private final ToolButton markEdge;
	
	// Ein markiertes Element wird durch diesen Button gelöscht.
	private final ToolButton deleteElement;
	
	private final JLabel labelForNewId;
	
	// Hier wird nach Erzeugung eines neues Elementes die automatisch generierte Id angezeigt.
	// Außerdem wird die Id eines markierten Elementes angezeigt.
	// Bei markierten Elementen kann hier die Id editiert werden. Dies ist möglich, weil die Identifikation von petrimodell und GraphStream über die GraphItem.BASE_ID erfolgt,
	// welche nicht veränderbar ist und bei jedem Laden eines Netzes neu erzeugt wird (und in der Pnml nicht gespeichert wird.).
	private final JTextField inputForNewId;
	
	private final JLabel labelForNewName;
	
	// Ähnlich wie labelForNewId, nur für den Namen des Elements.
	private final JTextField inputForNewName;
	
	// Werden die GraphStream-Koordinaten angezeigt. Die Aktualisierung erfolgt im gui.PetriGraphListener
	private final JLabel labelForX;
	
	private final JLabel labelForY;
	
	// Die Componenten, welche nur im Editor-Modus sichtbar sind, werden hier gesammelt.
	private final JComponent[] components2;
	
	private int indexForNextTab = 1;
	
	/**
	 * Width für die Icons der Toolbar.
	 */
	public final static int iconWidth = 24;
	
	/**
	 * Height für die Icons der Toolbar.
	 */
	public final static int iconHeight = 28;
	
	// Zwei Hintergrundfarben für Buttons, um das Ausgewähltsein anzuzeigen.
	private final static Color MODE_COLOR = new Color(121, 232, 226);
	
	private final static Color MODE_COLOR2 = new Color(242, 189, 237);
	
	// Zum Wechseln des Mousecursors.
	private final CursorSet CURSOR = new CursorSet();
	
	/**
	 * Der Konstruktor der Klasse.
	 * @param controller
	 * {@link main.Controller}
	 * @param frame
	 * {@link OuterFrame}
	 */
	public ToolBar(Controller controller, OuterFrame frame) {
		
		this.controller = controller;
		
		this.outerFrame = frame;
		
		// Toolbar nicht beweglich.
		this.setFloatable(false);
		
		// Behälter, um die Elemente leichter unsichtbar machen zu können.
		this.components1 = new JComponent[9];
		
		// Vorbereitung der Dimensionen der Separatoren
		Dimension dim = new Dimension(8,1);
		
		this.newTabButton = new ToolButton(new NewTabIcon(iconWidth, iconHeight), Strings.getString(14));
		
		this.newTabButton.addActionListener(this);
		
		this.add(this.newTabButton);
		
		this.addSeparator(dim);
		
		// Ab hier werden die Elemente this.components1 hinzugefügt.
		this.previousPetriButton = new ToolButton(new ArrowLeftIcon(iconWidth, iconHeight), Strings.getString(16));	
		
		this.previousPetriButton.addActionListener(this);
		
		this.components1[0] = this.previousPetriButton;
		
		// Nach den meisten Buttons folgt ein Separator.
		this.components1[1] = new Separator(dim);
		
		this.nextPetriButton = new ToolButton(new ArrowRightIcon(iconWidth, iconHeight),Strings.getString(17));
		
		this.nextPetriButton.addActionListener(this);
		
		this.components1[2] = this.nextPetriButton;
		
		this.components1[3] = new Separator(dim);
		
		this.resetMarks = new ToolButton(new ResetIcon(iconWidth, iconHeight), Strings.getString(8));
		
		this.resetMarks.addActionListener(this);
		
		this.components1[4] = this.resetMarks;
		
		this.components1[5] = new Separator(dim);
		
		this.singleAnalysis = new ToolButton(new AnalyseIcon(iconWidth, iconHeight), Strings.getString(9));
		
		this.singleAnalysis.addActionListener(this);
		
		this.components1[6] = this.singleAnalysis;
		
		this.components1[7] = new Separator(dim);
		
		this.clearEG = new ToolButton(new ClearReachIcon(iconWidth + 3, iconHeight), Strings.getString(28));
		
		this.clearEG.addActionListener(this);
		
		this.components1[8] = this.clearEG;
		
		// Der ToolBar hinzufügen.
		for(JComponent component : this.components1) {
			this.add(component);
		}
		
		this.components2 = new JComponent[15];
		
		//Hier kommen die Editor-Modul-Buttons, die auf setVisible(false) gesetzt werden müssen.
		this.newPlace = new ToolButton(new NewPlaceIcon(iconWidth, iconHeight), Strings.getString(43));
		
		this.components2[0] = this.newPlace;
		
		this.components2[1] = new Separator(dim);
		
		this.newTransition = new ToolButton(new NewTransitionIcon(iconWidth, iconHeight), Strings.getString(44));
		
		this.components2[2] = this.newTransition;
		
		this.components2[3] = new Separator(dim);
		
		this.newArc = new ToolButton(new NewEdgeIcon(iconWidth, iconHeight), Strings.getString(45));
		
		this.components2[4] = this.newArc;
		
		this.components2[5] = new Separator(dim);
		
		this.markEdge = new ToolButton(new MarkEdgeIcon(iconWidth, iconHeight), Strings.getString(53));
		
		this.components2[6] = this.markEdge;
		
		this.components2[7] = new Separator(dim);
		
		this.deleteElement = new ToolButton(new DeleteElementIcon(iconWidth, iconHeight), Strings.getString(46));
		
		this.components2[8] = this.deleteElement;
		
		// Unsichtbar machen und der Toolbar hinzufügen.
		for(int i = 0; i < 9; i++) {
			this.components2[i].setVisible(false);
			this.add(this.components2[i]);
		}
		
		// Diese Elemente bleiben immer sichtbar.
		this.addSeparator(dim);
		
		this.marksUp = new ToolButton(new PlusIcon(iconWidth, iconHeight), Strings.getString(6));
		
		this.marksUp.addActionListener(this);
		
		this.add(this.marksUp);
		
		this.addSeparator(dim);
		
		this.marksDown = new ToolButton(new MinusIcon(iconWidth, iconHeight), Strings.getString(6));
		
		this.marksDown.addActionListener(this);
		
		this.add(this.marksDown);
		
		this.addSeparator(dim);
		
		// Ab hier kommen wieder Elemente für den Editor.
		this.labelForNewId = new JLabel("Id: ");
		
		this.components2[9] = this.labelForNewId;
		
		this.inputForNewId = new JTextField();
		
		this.inputForNewId.setToolTipText(Strings.getString(64));
		
		// Input wird bei Enter verarbeitet.
		this.inputForNewId.addActionListener(this);
		
		this.components2[10] = this.inputForNewId;
		
		this.labelForNewName = new JLabel(" Name: ");
		
		this.components2[11] = this.labelForNewName;
		
		this.inputForNewName = new JTextField();
		
		this.inputForNewName.setToolTipText(Strings.getString(65));
		
		this.inputForNewName.addActionListener(this);
		
		this.components2[12] = this.inputForNewName;
		
		this.labelForX = new JLabel(" X:");
		
		this.labelForX.setHorizontalTextPosition(JLabel.LEFT);	
		
		this.labelForX.setPreferredSize(new Dimension(60, 0));
		
		this.components2[13] = this.labelForX;
		
		this.labelForY = new JLabel("Y:");
		
		this.labelForY.setHorizontalTextPosition(JLabel.LEFT);
		
		this.labelForY.setPreferredSize(new Dimension(60, 0));
		
		this.components2[14] = this.labelForY;
		
		// Elemente unsichtar machen und der Toolbar hinzufügen.
		for(int i = 9; i < this.components2.length; i++) {
			this.components2[i].setVisible(false);
			this.add(this.components2[i]);
		}
		
		// clearTextArea bleibt immer.
		this.clearTextArea = new ToolButton(new ClearTextIcon(iconWidth + 5, iconHeight, false), Strings.getString(19));
		
		this.clearTextArea.setRolloverIcon(new ClearTextIcon(iconWidth + 5, iconHeight, true));
		
		this.clearTextArea.addActionListener(this);
		
		this.add(this.clearTextArea);
	}
	
	/**
	 * Togglet die Toolbar zwischen Editor-Modus und normalem Modus.<br>
	 * Entfernt oder fügt ActionListener hinzu.
	 */
	public void setEditorToolbar() {
		
		boolean editor = this.controller.getEditorMode();
		
		boolean notEditor = !editor;
		
		for(JComponent component : this.components1) {
			
			component.setVisible(notEditor);
			
			if(component instanceof ToolButton) {
				
				if(editor) ((ToolButton)component).removeActionListener(this);
				
				else ((ToolButton)component).addActionListener(this);
			}
		}
		
		for(JComponent component : this.components2) {
			
			component.setVisible(editor);
			
			if(component instanceof ToolButton) {
				
				if(notEditor) ((ToolButton)component).removeActionListener(this);
				
				else ((ToolButton)component).addActionListener(this);
			}
		}
	}
	
	/**
	 * Setzt die ausgewählte Sprache für die relevanten Elemente.
	 */
	public void updateLanguage() {
		
		this.marksUp.setToolTipText(Strings.getString(6));
		
		this.marksDown.setToolTipText(Strings.getString(6));
		
		this.resetMarks.setToolTipText(Strings.getString(8));
		
		this.singleAnalysis.setToolTipText(Strings.getString(9));		

		this.newTabButton.setToolTipText(Strings.getString(14));
		
		this.previousPetriButton.setToolTipText(Strings.getString(16));
		
		this.nextPetriButton.setToolTipText(Strings.getString(17));
		
		this.clearTextArea.setToolTipText(Strings.getString(19));
		
		this.clearEG.setToolTipText(Strings.getString(28));
		
		this.newPlace.setToolTipText(Strings.getString(43));
		
		this.newTransition.setToolTipText(Strings.getString(44));
		
		this.newArc.setToolTipText(Strings.getString(45));
		
		this.markEdge.setToolTipText(Strings.getString(53));
		
		this.deleteElement.setToolTipText(Strings.getString(46));
		
		this.inputForNewId.setToolTipText(Strings.getString(64));
		
		this.inputForNewName.setToolTipText(Strings.getString(65));
	}

	/**
	 * Realisiert die ActionListener-Events.
	 */
	@Override
	public void actionPerformed(ActionEvent e) {
		
		Object o = e.getSource();
		
		if(o == this.newTabButton){
			
			// Erzeugen des neuen Tabs.
			TabPanel tabPanel = new TabPanel(this.controller, this.outerFrame);
			
			// Im Controller den aktuellen Tab speichern.
			this.controller.setCurrentTab(tabPanel);
			
			// Wenn im Editor-Modus, wird im neuen Tab ein neues Petrinetz initialisiert.
			if(this.controller.getEditorMode()) {
				
				this.controller.startEmptyPetrinet();
			}
			// Tab zum JTabbedPane hinzufügen.
			this.outerFrame.getTabbedPane().add(tabPanel);
			
			// Erzeugen der Close-Icons.
			final int size = 9;
			
			final CloseTabIcon BLACK_ICON = new CloseTabIcon(size,size, false);
			
			final CloseTabIcon RED_ICON = new CloseTabIcon(size,size, true);
			
			JLabel closeButton = new JLabel(BLACK_ICON);
			
			// Listener für den closeButton.
			closeButton.addMouseListener(new MouseListenerAdapter(){

				@Override
				public void mouseClicked(MouseEvent e) {
					
					// Tab löschen.
					outerFrame.getTabbedPane().remove(tabPanel);
					
					indexForNextTab--;
				}

				@Override
				public void mouseEntered(MouseEvent e) {
					
					closeButton.setToolTipText(Strings.getString(15));
					
					// Icon hervorheben.
					closeButton.setIcon(RED_ICON);
				}
				
				@Override
				public void mouseExited(MouseEvent e) {
					
					closeButton.setIcon(BLACK_ICON);
				}
			});
			
			// Umfeld für closeButton schaffen, um den Tab auch bequem auswählen zu können.
			Border border = BorderFactory.createMatteBorder(0, 20, 0, 0, getBackground());
			
			JPanel panelForTab = new JPanel();
			
			panelForTab.setBorder(border);
			
			panelForTab.add(closeButton);
			
			this.outerFrame.getTabbedPane().setTabComponentAt(indexForNextTab++, panelForTab);
			
			this.outerFrame.getTabbedPane().setSelectedComponent(tabPanel);
			
		}else if(o == this.marksUp) {
			
			this.controller.setMarksUp();
			
		}else if(o == this.marksDown) {
			
			this.controller.setMarksDown();
			
		}else if(o == this.resetMarks) {
			
			this.controller.resetMarks();
			
		}else if(o == this.singleAnalysis) {
			
			this.controller.singleAnalysis(false);
			
		}else if(o == this.previousPetriButton) {
			
			this.controller.nextOrPreviousPetriGraph(false);
			
		}else if(o == this.nextPetriButton) {
			
			this.controller.nextOrPreviousPetriGraph(true);
			
		}else if(o == this.clearTextArea) {
			
			this.controller.getCurrentTab().deleteInfoText();
			
		}else if(o == this.clearEG) {
			
			this.controller.deleteEG();
		}
		
		ToolBarConnectPetri tbcp = this.controller.getCurrentTab().getToolbarConnectPetri();
		
		// Falls es kein tbcp-Objekt gibt, sind die folgenden für den Editor-Modus vorgesehenen Buttons zu ignorieren, da der Editor noch nicht gestartet wurde.
		if(tbcp == null) return;
		
		// Das aktuelle JPanel für den Petrigraphview.
		JPanel panel = this.controller.getCurrentTab().getLeftPanel();
		
		if(o == this.inputForNewId) {
			
			tbcp.setIdFromField();
			
		}else if(o == this.inputForNewName) {
			
			tbcp.setNameFromField();
			
		}else if(o == this.newPlace) {
			
			if(tbcp.setActionMode(1)) {
				
				// Die Aktion newPlace ist aktiv, daher wird der Background verändert.
				// Durch erneutes Klicken oder Rechtsklick im leftPanel wird die Aktion wieder zurückgesetzt.
				this.newPlace.setBackground(MODE_COLOR);
				
				// Das Icon des Buttons wird in den Cursor übernommen.
				panel.setCursor(CURSOR.PLACE_CURSOR);
			}
			
		}else if(o == this.newTransition) {
			
			if(tbcp.setActionMode(2)) {
				
				this.newTransition.setBackground(MODE_COLOR2);
				
				panel.setCursor(CURSOR.TRANSITION_CURSOR);
			}	
			
		}else if(o == this.newArc) {
			
			if(tbcp.setActionMode(3)){
				
				this.newArc.setBackground(MODE_COLOR2);
				
				panel.setCursor(CURSOR.EDGE_CURSOR);
			}
			
		}else if(o == this.markEdge) {
			
			if(tbcp.setActionMode(4)) {
				
				this.markEdge.setBackground(MODE_COLOR);
				
				panel.setCursor(CURSOR.MARK_EDGE_CURSOR);
			}
			
		}else if(o == this.deleteElement) {
			
			// Das markierte Element wird gelöscht.
			tbcp.deleteElement();				
		}
	}
	
	/**
	 * Die Hintergründe der Buttons und der Cursor auf leftPanel werden reseted.
	 */
	public void unmarkButtons() {
		
		this.controller.getCurrentTab().getLeftPanel().setCursor(CURSOR.DEFAULT_CURSOR);
		
		this.newPlace.setBackground(null);
		
		this.newTransition.setBackground(null);
		
		this.newArc.setBackground(null);
		
		this.markEdge.setBackground(null);
	}
	
	/**
	 * Formatieren und setzen der X- und Y-Koordinaten in der Toolbar des Editor-Modus. Je nach Bedarf werden mehr oder weniger Nach-Komma-Stellen angezeigt.
	 * @param x
	 * @param y
	 */
	public void setXY(double x, double y) {
		
		y *= -1;
		
		String xStr =  String.format("%.2f", x);
		
		String yStr = String.format("%.2f", y);
		
		if(x >= 10 || x <= -10) xStr = String.format("%.1f", x);
		
		if(x >= 100 || x <= -100) xStr = String.format("%.0f", x);
		
		if(y >= 10 || y <= -10) yStr = String.format("%.1f", y);
		
		if(y >= 100 || y <= -100) yStr = String.format("%.0f", y);
		
		this.labelForX.setText(" X: " + xStr);
		
		this.labelForY.setText("Y: " + yStr);
		
		this.labelForX.setToolTipText(x + "");
		
		this.labelForY.setToolTipText(y + "");
	}

	/**
	 * Zugriff auf das inputForNewName-Feld.
	 * @return JTextField
	 */
	public JTextField getNameField() {
		
		return this.inputForNewName;
	}

	/**
	 * Zugriff auf das inputForNewId-Feld.
	 * @return JTextField
	 */
	public JTextField getIdField() {
		
		return this.inputForNewId;		
	}
}
