package gui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.event.MouseWheelEvent;
import java.awt.event.MouseWheelListener;
import java.io.File;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSplitPane;
import javax.swing.JTextArea;
import org.graphstream.ui.swing_viewer.SwingViewer;
import org.graphstream.ui.swing_viewer.ViewPanel;
import org.graphstream.ui.view.Viewer;
import org.graphstream.ui.view.ViewerPipe;
import statics.Strings;
import interfaces.Petrinet;
import main.Controller;
import main.PetriConnectReach;
import main.ToolBarConnectPetri;
import reachability_model.ReachabilityGraph;
import reachability_model.ReachabilityNode;

/**
 * Ein Tab im JTabbedPane. Besteht aus drei Teilen mit Petrinetz, EG und Textfeld.<br>
 * Menüleiste, Toolbar und Statusleiste sind nicht Teil eines Tabs.<br>
 * Erbt von JPanel.
 */
public class TabPanel extends JPanel{

	// JPanel plus Graphstream ViewPanel.
	private JPanel leftPanel;

	private ViewPanel leftViewPanel;

	private JPanel rightPanel;

	private ViewPanel rightViewPanel;

	private JScrollPane bottomPanel;

	private JTextArea textArea;

	/**
	 * Der Controller.
	 */
	final Controller controller;
	
	// Jeder Tab hat seine eigene File.
	private File currentFile;

	// Jeder Tab hat seine eigene Directory.
	private String currentDirectory;

	private OuterFrame outerFrame;

	// Dienst der Erstellung der Tab-Indices.
	private static int tabIndexModel;

	// Jeder Tab speichert seinen eigenen Statusstring für die Outerframe.statusLeiste.
	private String statusString;

	/**
	 * Dient als Index für den Tab.
	 */
	public final int tabIndex;
	
	// Die verbindende Klasse von PetriGraph und ReachabilityGraph.
	private PetriConnectReach petriConnectReach;

	/**
	 * Zeigt an, ob der Tab der zuerst Erstellte ist.
	 */
	public final boolean firstTab;
	
	/**
	 *  Zur Synchronisation bei der Analyse.
	 */
	public volatile boolean frozen;
	
	// Die verbindende Klasse von ToolBar und PetriGraph.
	private ToolBarConnectPetri toolbarConnectPetri;
	
	// Strings für die Toolbar-Eingabefelder.
	private String idFieldString = "";
	
	private String nameFieldString = "";

	/**
	 * Konstruktor der Klasse mit der Möglichkeit, den Tab als allerersten festzulegen.
	 * @param controller
	 * {@link main.Controller}
	 * @param outerFrame
	 * {@link OuterFrame}
	 * @param firstTab
	 * Der erste Tab ist nicht löschbar.
	 */
	public TabPanel(Controller controller, OuterFrame outerFrame, boolean firstTab) {
		
		super(new BorderLayout());
		
		// Für jeden neuen Tab wird der Index erhöht.
		this.tabIndex = tabIndexModel++;
		
		this.controller = controller;
		
		this.outerFrame = outerFrame;
		
		this.firstTab = firstTab;
		
		setSplitPane();
	}

	/**
	 * Konstruktor der Klasse.
	 * @param controller
	 * {@link main.Controller}
	 * @param outerFrame
	 * {@link OuterFrame}
	 */
	public TabPanel(Controller controller, OuterFrame outerFrame) {
		
		this(controller, outerFrame, false);
	}

	// Aufteilung des Tabs.
	private void setSplitPane() {
		
		this.leftPanel = new JPanel(new BorderLayout());
		
		this.leftPanel.setBackground(Color.WHITE);
		
		this.rightPanel = new JPanel(new BorderLayout());
		
		this.rightPanel.setBackground(Color.WHITE);
		
		this.textArea = new JTextArea(1,1);
		
		Font font = new Font(Font.MONOSPACED, 0, 15);
		
		this.textArea.setFont(font);
		
		this.textArea.setEditable(false);
		
		//Cursor verstecken
		this.textArea.setCaretColor(this.textArea.getBackground());
		
		//Scroll für TextArea
		this.bottomPanel = new JScrollPane(this.textArea);
		
		JSplitPane verticalSplit = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, this.leftPanel, this.rightPanel);
		
		//Trennung mittig
		verticalSplit.setDividerLocation(this.outerFrame.getFrameSizeX() / 2);
		
		JSplitPane horizontalSplit = new JSplitPane(JSplitPane.VERTICAL_SPLIT, verticalSplit,this.bottomPanel);
		
		horizontalSplit.setDividerLocation(this.outerFrame.getFrameSizeY() / 3 * 2);
		
		add(horizontalSplit);
	}

	/**
	 * Erzeugt grafisch auf Basis eines Petrinetzes den Graphen.
	 * @param petrinet
	 * {@link interfaces.Petrinet}
	 * @return
	 * {@link PetriGraph}
	 */
	public PetriGraph makePetriGraph(Petrinet petrinet) {
		
		// Für den Fall eines laufenden Kopiervorgang zwecks Analyse.
		if(frozen) return null;
		
		// Eventuell alten EG löschen.
		this.rightPanel.removeAll();
		
		this.rightPanel.updateUI();
		
		// PetriGraph initialisieren.
		PetriGraph petriGraph = new PetriGraph(petrinet);
		
		// Verbindende Klasse initialisieren.
		this.petriConnectReach = new  PetriConnectReach(petrinet, petriGraph);
		
		SwingViewer viewer = new SwingViewer(petriGraph, Viewer.ThreadingModel.GRAPH_IN_ANOTHER_THREAD);
		
		// bessere Darstellungsqualität und Antialiasing (Kantenglättung) aktivieren
		// HINWEIS: Damit diese Attribute eine Auswirkung haben, müssen sie NACH
		// Erzeugung des SwingViewer gesetzt werden
		petriGraph.setAttribute("ui.quality");
		
		petriGraph.setAttribute("ui.antialias");
		
		viewer.disableAutoLayout();
		
		this.leftViewPanel = (ViewPanel) viewer.addDefaultView(false);
		
		// Neue ViewerPipe erzeugen, um über Ereignisse des Viewer informiert
		// werden zu können
		ViewerPipe viewerPipe = viewer.newViewerPipe();

		/* Neuen ClickListener erzeugen, der als ViewerListener auf Ereignisse
		 der View reagieren kann.
		 Hier kann im Editor-Modus die Auswahl eines Elementes per linksklick erfolgen!!!
		 Beim Einfügen einer Kante muss erst das Source-Element ausgewählt werden und dann das Target-Element.
		 */
		PetriGraphListener petriGraphListener = new PetriGraphListener(this, this.outerFrame.getToolBar(), viewerPipe, petriGraph);

		// clickListener als ViewerListener bei der viewerPipe anmelden
		viewerPipe.addViewerListener(petriGraphListener);
		
		/* Neuen MouseListener beim viewPanel anmelden. Wenn im viewPanel ein
		 Maus-Button gedrückt oder losgelassen wird, dann wird die Methode
		 viewerPipe.pump() aufgerufen, um alle bei der viewerPipe angemeldeten
		 ViewerListener zu informieren (hier also konkret unseren
		 clickListener).
		*/
		this.leftViewPanel.addMouseListener(petriGraphListener);
		
		this.leftViewPanel.addMouseMotionListener(petriGraphListener);
		
		// Zoom per Mausrad ermöglichen

		this.leftViewPanel.addMouseWheelListener(new MouseWheelListener() {
			@Override
			public void mouseWheelMoved(MouseWheelEvent e) {
				double zoomLevel = leftViewPanel.getCamera().getViewPercent();
				if (e.getWheelRotation() == -1) {
					zoomLevel -= 0.1;
					if (zoomLevel < 0.1) {
						zoomLevel = 0.1;
					}
				}
				if (e.getWheelRotation() == 1) {
					zoomLevel += 0.1;
				}
				leftViewPanel.getCamera().setViewPercent(zoomLevel);
			}
		});
		
		// Eventuell alten Petrigraphen löschen.
		this.leftPanel.removeAll();
		
		this.leftPanel.add(BorderLayout.CENTER, this.leftViewPanel);
		
		this.leftPanel.updateUI();

		return petriGraph;
	}

	/**
	 * Startet eine neuen {@link reachability_model.ReachabilityGraph} mit nur dem Startknoten.
	 * @return
	 * {@link main.PetriConnectReach}
	 */
	public PetriConnectReach startReachabilityGraph() {
		
		// Für den Fall eines laufenden Kopiervorgang zwecks Analyse.
		if(frozen) return null;
		
		ReachabilityGraph reachabilityGraph = new ReachabilityGraph();
		
		// Startknoten
		ReachabilityNode reachNode = new ReachabilityNode(this.petriConnectReach.getPetrinet(), true);
		
		reachabilityGraph.addReachabilityNode(reachNode);
		
		this.petriConnectReach.setReachabilityGraph(reachabilityGraph);
		
		makeNewReachGraph(reachabilityGraph);
		
		return this.petriConnectReach;
	}

	/**
	 * Graphische Darstellung des Erreichbarkeitsgraphen.
	 * @param graph
	 * {@link reachability_model.ReachabilityGraph}
	 */
	public void makeNewReachGraph(ReachabilityGraph graph) {
		
		// Für den Fall eines laufenden Kopiervorgang zwecks Analyse.
		if(frozen) return;
		
		// ReachabitlityGraphView erzeugen und this.petriConnectReach ausstatten.
		ReachabilityGraphView reachGraph = new ReachabilityGraphView(graph);
		
		this.petriConnectReach.setReachabilityGraph(graph);
		
		this.petriConnectReach.setReachGraph(reachGraph);
		
		SwingViewer viewer = new SwingViewer(reachGraph, Viewer.ThreadingModel.GRAPH_IN_ANOTHER_THREAD);
		
		reachGraph.setAttribute("ui.quality");
		
		reachGraph.setAttribute("ui.antialias");
		
		viewer.enableAutoLayout();
		
		this.rightViewPanel = (ViewPanel) viewer.addDefaultView(false);
		
		ViewerPipe viewerPipe = viewer.newViewerPipe();
		
		ReachabitlityGraphListener clickListener = new ReachabitlityGraphListener(this, viewerPipe);
		
		viewerPipe.addViewerListener(clickListener);
		
		this.rightViewPanel.addMouseListener(clickListener);

		// Zoom per Mausrad ermöglichen
		this.rightViewPanel.addMouseWheelListener(new MouseWheelListener() {
			@Override
			public void mouseWheelMoved(MouseWheelEvent e) {
				double zoomLevel = rightViewPanel.getCamera().getViewPercent();
				if (e.getWheelRotation() == -1) {
					zoomLevel -= 0.1;
					if (zoomLevel < 0.1) {
						zoomLevel = 0.1;
					}
				}
				if (e.getWheelRotation() == 1) {
					zoomLevel += 0.1;
				}
				rightViewPanel.getCamera().setViewPercent(zoomLevel);
			}
		});
		
		this.rightPanel.removeAll();
		
		this.rightPanel.add(BorderLayout.CENTER, this.rightViewPanel);
		
		this.rightPanel.updateUI();
	}

	/**
	 * Textausgabe im Textfeld.<br>
	 * In der Multianalyse kann durch synchronized die geschlossene Darstellung des Ergebnisses sichergestellt werden.
	 * @param text
	 */
	public synchronized void setInfoText(String text) {
		
		this.textArea.append(" " + text + Strings.NEW_LINE);
		
		// TextArea bis zum Ende scrollen.
		this.textArea.setCaretPosition(this.textArea.getText().length());
	}

	/**
	 * Löscht die Textarea.
	 */
	public void deleteInfoText() {
		
		if(frozen) return;
		
		this.textArea.setText("");
	}

	/**
	 * Setter-Funktion.
	 * @param file
	 * File
	 */
	public void setCurrentFile(File file) {
		
		if(frozen) return;
		
		this.currentFile = file;
	}

	/**
	 * Getter-Funktion
	 * @return
	 * File
	 */
	public File getCurrentFile() {
		
		return this.currentFile;
	}

	/**
	 * Setter-Funktion um den String für die Statusleiste zu speichern.
	 * @param statusString
	 */
	public void setStatusString(String statusString) {
		
		if(frozen) return;
		
		this.statusString = statusString;
	}

	/**
	 * Gibt den String für die Statusleiste zurück.
	 * @return
	 * String statusString
	 */
	public String getStatusString() {
		return this.statusString;
	}

	/**
	 * Jeder Tab hat sein eigenes Feld für das aktuelle Verzeichnis
	 * @return
	 * String currentDirectory
	 */
	public String getCurrentDirectory() {
		
		return currentDirectory;
	}

	/**
	 * Setter-Funktion.
	 * @param currentDirectory
	 */
	public void setCurrentDirectory(String currentDirectory) {
		
		if(frozen) return;
		
		this.currentDirectory = currentDirectory;
	}

	/**
	 * Gibt die verbindende Klasse PetriConnectReach zurück.
	 * @return
	 * {@link main.PetriConnectReach}
	 */
	public PetriConnectReach getPetriConnectReach() {
		
		return this.petriConnectReach;
	}

	/**
	 * Löscht die Panels für die Graphen.
	 */
	public void clearGraphs() {
		
		if(frozen) return;
		
		this.leftPanel.removeAll();
		
		this.rightPanel.removeAll();
		
		this.leftPanel.updateUI();
		
		this.rightPanel.updateUI();		
	}
	
	/**
	 * Gibt das linke JPanel zurück.
	 * @return
	 */
	public JPanel getLeftPanel() {
		
		return this.leftPanel;
	}
	
	/**
	 * Gibt des linke ViewPanel zurück.
	 * @return
	 */
	public ViewPanel getViewPanel() {
		
		return this.leftViewPanel;
	}

	/**
	 * Gibt die verbindende Klasse ToolBarConnectPetri zurück.
	 * @return
	 * {@link main.ToolBarConnectPetri}
	 */
	public ToolBarConnectPetri getToolbarConnectPetri() {
		
		return toolbarConnectPetri;
	}

	/**
	 * Setter-Funktion.
	 * @param toolbarConnectPetri
	 * {@link main.ToolBarConnectPetri}
	 */
	public void setToolbarConnectPetri(ToolBarConnectPetri toolbarConnectPetri) {
		
		this.toolbarConnectPetri = toolbarConnectPetri;
	}

	/**
	 * Stellt den String für das Id-Eingabefeld im Editor-Modus, welches beim Tab-Wechsel aktualisiert werden muss.
	 * @return
	 */
	public String getIdFieldString() {
		
		return this.idFieldString;
	}

	/**
	 * Speichert den Inhalt des Id-Eingabefeldes des Editor-Modus.
	 * @param idFieldString
	 */
	public void setIdFieldString(String idFieldString) {
		
		this.idFieldString = idFieldString;
	}

	/**
	 * Stellt den String für das Name-Eingabefeld im Editor-Modus, welches beim Tab-Wechsel aktualisiert werden muss.
	 * @return
	 */
	public String getNameFieldString() {
		return nameFieldString;
	}

	/**
	 * Speichert den Inhalt des Name-Eingabefeldes des Editor-Modus.
	 * @param nameFieldString
	 */
	public void setNameFieldString(String nameFieldString) {
		this.nameFieldString = nameFieldString;
	}

	/**
	 * Gibt das rechte ViewPanel zurück.
	 * @return
	 */
	public ViewPanel getRightPanel() {
		return this.rightViewPanel;
	}
}