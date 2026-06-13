package main;

import java.io.File;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import statics.Strings;
import gui.OuterFrame;
import gui.PetriGraph;
import gui.TabPanel;
import interfaces.Petrinet;
import parsing.PNMLParser;
import parsing.PNMLWopedWriter;
import petri_model.ErrorMessageObject;
import petri_model.ModelEdge;
import petri_model.PetrinetImpl;
import petri_model.Place;
import petri_model.Transition;
import reachability_model.PetriAnalysis;
import reachability_model.ReachabilityGraph;
import adapter.PnmlFileFilter;

/**
 * Diese Klasse ist der zentrale Controller des MVC.<br>
 * Seine Funktion wird ergänzt durch die Klassen {@link PetriConnectReach} und {@link ToolBarConnectPetri}.
 */
public class Controller {

	// Das aktuell behandelte Petrinetz.
	private Petrinet petrinet;
	
	// Der aktuell behandelte PetriGraph.
	private PetriGraph petriGraph;
	
	// Der äußere Rahmen.
	private OuterFrame outerFrame;
	
	// Der aktuell geöffnete Tab.
	private TabPanel currentTab;

	// Stellt die aktuelle Verbindung zwischen Petrinetz bzw. PetriGraph und dem EG (ReachabilityGraph) her.
	private PetriConnectReach petriConnectReach;
	
	// Legt fest, ob beim starten des Petrinetzes gleich die Analyse angezeigt wird.
	private boolean startWithReachabilityGraph = false;
	
	// Legt fest, ob das Programm sich im Editormodus befindet
	private boolean editorMode = false;

	/**
	 * Der Konstruktor der Klasse.
	 * @param language
	 * Legt die zu Beginn eingestellte Sprache fest.
	 */
	public Controller(int language) {
		
		Controller c = this;
		
		// Sprache in static.Strings festlegen.
		Strings.setSpeech(language);
		
		// Swing starten.
		javax.swing.SwingUtilities.invokeLater(new Runnable() {
			
			public void run() {
				
				outerFrame = new OuterFrame(language, c);
				
				outerFrame.setVisible(true);
			}
		});		
	}
	
	/**
	 * Setzt den aktuellen Tab.
	 * @param tabPanel
	 * {@link gui.TabPanel}
	 */
	public void setCurrentTab(TabPanel tabPanel) {
		
		this.currentTab = tabPanel;
		
		// Jeder Tab hat seine eigenen Verbindungsklassen.
		this.petriConnectReach = this.currentTab.getPetriConnectReach();
		
		if(this.petriConnectReach != null) {
			
			this.petriGraph = this.petriConnectReach.getPetriGraph();
			
			this.petrinet = this.petriConnectReach.getPetrinet();
			
			ToolBarConnectPetri tbcp = tabPanel.getToolbarConnectPetri();
			
			if(tbcp != null) {
				
				// Ist tbcp != null, wurde der Editor-Modus in diesem Tab bereits einmal gestartet.
				// Beim Wechsel in diesen Tab wird der actionMode, also die aktuelle Handlungseinstellung im Editor auf 0 gesetzt.
				tbcp.setActionMode(0);
			}
		}else { // this.petriConnectReach == null
			
			// Noch kein Petrinetz geladen oder PetriGraph dargestellt.
			this.petriGraph = null;
			
			this.petrinet = null;
		}
		
		//Zu Beginn ist this.outerFrame eventuell noch null.
		if(this.outerFrame == null) return;
		
		// Jeder Tab hat seinen eigenen String für die Statusleiste gespeichert. Es gibt aber nur eine Statusleiste, nämlich die des OuterFrame.
		String status = tabPanel.getStatusString();
		
		if(status == null) this.outerFrame.setStatusLine(" ");
		
		else this.outerFrame.setStatusLine(status);
		
		// Setze das editor-Id und name-Feld.
		this.outerFrame.getToolBar().getIdField().setText(this.currentTab.getIdFieldString());
		
		this.outerFrame.getToolBar().getNameField().setText(this.currentTab.getNameFieldString());
		
		// Die ToolBarButtons grafisch auf inaktiv setzen.
		this.outerFrame.getToolBar().unmarkButtons();
	}
		
	/**
	 * Getter-Funktion
	 * @return {@link gui.TabPanel}
	 * Der aktuell aktive Tab.
	 */
	public TabPanel getCurrentTab() {
		
		return this.currentTab;
	}

    /**
     * Öffnet eine PNML-Datei, gibt das Petrinetz und den partiellen Start-EG bzw. bei aktivierter Sofort-Analyse den Ergebnis-EG aus.
     * <br>Behandelt auch fehlerhafte PNML's.
     * @param file
     */
	public void openData(File file) {
		
		// Für die einfache Analyse wird vom aktuellen Petrinetz eine Kopie gemacht. Währenddessen ist TabPanel.frozen = true
		// und es kann keine andere Datei im Tab geöffnet werden.
		if(this.currentTab.frozen) return;
		
		// Petrinet in der Implementierung.
		this.petrinet = new PetrinetImpl();
		
		//Vermerke den aktuellen Filenamen im TabPanel.
		this.currentTab.setStatusString(file.getName());	
		
		//Setze die Statusleiste.
		this.outerFrame.setStatusLine(file.getName());
		
		// Der String für den potenziellen Dialog.
		String dialogMessage = Strings.getString(31);
		
		// Das Object für eine potenzielle Fehlermeldung.
		ErrorMessageObject errorMessage;
		
		// Für mehr Robustheit dient das try. Hier wird auch die Fehleranalyse initiiert (Implementiert im Parser und in PetrinetImpl).
		try {
			PNMLParser parser = new PNMLParser(file, petrinet);  // Der Parser füllt das Objekt petrinet.	
			
			// Fehler beim Parsen.
			if(!parser.parseSuccess) {
				
				dialogMessage = Strings.getString(31);
				
				throw new Exception();
			}
			// Teste auf Id-Duplikate.
			errorMessage = this.petrinet.checkForDuplicates(true);
			
			// Duplikat bzgl. Ids gefunden.
			if(errorMessage != null) { 
				
				dialogMessage = errorMessage.TYPE + " : " + errorMessage.ELEMENT_ID1 + " / " + errorMessage.ELEMENT_ID2 + ".";
				
				throw new Exception();				
			}
			// Verbindungen im Petrinetz herstellen und Kanten auf fehlende Source- oder Targetknoten prüfen.
			errorMessage = this.petrinet.makeConnections();
			
			if(errorMessage != null) {
				
				dialogMessage =  errorMessage.TYPE + " : " + errorMessage.ELEMENT_ID1 + " / " + errorMessage.ELEMENT_ID2 + ".";
				
				throw new Exception();
			}
			// Auf negative Markenanzahlen prüfen.
			errorMessage = this.petrinet.checkForNegativeMarks();
			
			if(errorMessage != null) {
				
				dialogMessage =  errorMessage.TYPE + " : " + errorMessage.ELEMENT_ID1 + " / " + errorMessage.ELEMENT_ID2 + ".";
				
				throw new Exception();
			}

		}catch(Exception e) {

			// Gibt die Fehlermeldung im Textfeld aus.
			
			this.currentTab.setInfoText("---");
			
			this.currentTab.setInfoText(file.getName() + ": " + Strings.getString(31));
			
			this.currentTab.clearGraphs();
			
			// Gibt die Fehlermeldung als Dialog aus.
			JOptionPane.showMessageDialog(this.outerFrame, dialogMessage, Strings.getString(32), JOptionPane.ERROR_MESSAGE);
			
			// Seiteneffekten vorbeugen
			this.petrinet = null;
			
			this.petriGraph = null;
			
			this.petriConnectReach = null;
			
			return;
		}		
		//Graph anzeigen
		this.petriGraph = this.currentTab.makePetriGraph(this.petrinet);
		
		// Falls die Sofort-Analyse aktiviert ist.
		if(this.startWithReachabilityGraph) {
			
			this.petriConnectReach = this.currentTab.getPetriConnectReach();

			singleAnalysis(true);
			
		}else {
			 // Beginne den partiellen EG nur mit Startknoten.
			this.petriConnectReach = this.currentTab.startReachabilityGraph();
		}
		
		if(editorMode) {
			
			// Erzeuge das Bindeglied ToolBarConnectPetri.
			this.currentTab.setToolbarConnectPetri(new ToolBarConnectPetri(this, this.petriGraph));
			
		}else {
			
			// Seiteneffekte verhindern.
			this.currentTab.setToolbarConnectPetri(null);
		}
		// Kein Graph-Element ist soll ausgewählt sein.
		this.outerFrame.getToolBar().getIdField().setText("");
		
		this.outerFrame.getToolBar().getNameField().setText("");
		
		// Keine Editorfunktion soll ausgewählt sein.
		this.outerFrame.getToolBar().unmarkButtons();
	}
	
	/**
	 * Setzt entweder die Markenanzahl einer Stelle hoch oder möglicherweise - im Editor-Modus - auch das Kantengewicht einer Kante.<br>
	 * <p style='color: red;'>Darf nicht zum Schalten einer Transition verwendet werden! Hier geht es nur um die Editierung des Petrinetzes.</p>
	 */
	public void setMarksUp() {
		
		// Ist PetriGraph == null, so ist kein Netz geladen oder in Erstellung begriffen.
		// Während des Kopierens eines Petrinet zwecks Analyse soll das Petrinet nicht manipuliert werden.
		if(this.petriGraph == null || this.currentTab.frozen) return;
		
		// Falls im Editor-Modus und falls das markierte Element eine Kante ist, wird das Kantengewicht inkrementiert.
		if(this.editorMode && this.currentTab.getToolbarConnectPetri().getMarkedItem() instanceof ModelEdge) {
			
			this.currentTab.getToolbarConnectPetri().changeWeight(true);
			
			updateEG();
			
		}else{
			
			// Eine Stelle ist ausgewählt.
			if(this.petriConnectReach.getMarkedPlace() != null) {
				
				this.petriConnectReach.getMarkedPlace().incrementMarks(1);
				
				// Als Startmarkierung vermerken.
				this.petrinet.rememberNewStartMarks();
				
				// Statusleiste ergänzen.
				statusLineAddition();
				
				updateEG();
			}
		}
	}
	
	/**
	 * Setzt entweder die Markenanzahl einer Stelle herunter oder möglicherweise - im Editor-Modus - auch das Kantengewicht einer Kante.<br>
	 * <p style='color: red;'>Darf nicht zum Schalten einer Transition verwendet werden! Hier geht es nur um die Editierung des Petrinetzes.</p>
	 */
	public void setMarksDown() {
		
		// Ist PetriGraph == null, so ist kein Netz geladen oder in Erstellung begriffen.
		// Während des Kopierens eines Petrinet zwecks Analyse soll das Petrinet nicht manipuliert werden.
		if(this.petriGraph == null || this.currentTab.frozen) return;
		
		// Falls im Editor-Modus und falls das markierte Element eine Kante ist und dekrementierbar, so wird das Kantengewicht dekrementiert.
		if(this.editorMode && this.currentTab.getToolbarConnectPetri().getMarkedItem() instanceof ModelEdge) {
			
			// false steht für Minus.
			if(this.currentTab.getToolbarConnectPetri().changeWeight(false)) updateEG();
			
		}else {
			
			Place place = this.petriConnectReach.getMarkedPlace();
			
			if(this.petriGraph != null && place != null && place.decrementable(1)) {
				
				place.decrementMarks(1);
				
				this.petrinet.rememberNewStartMarks();
				
				statusLineAddition();
				
				updateEG();
			}
		}
	}
	
	 /**
	  *  Ergänzt den Text der Statusleiste um "Anfangsmarkierung wurde geändert" oder "(editiert)".
	  */
	void statusLineAddition() {
		
		// Dateinamen bestimmen.
		File currentFile  = this.currentTab.getCurrentFile();
		
		// Falls es sich um ein in Erstellung begriffenes Netz handelt, wird als Name "Neu" gewählt.
		String filename = Strings.getString(39);
		
		// Ansonsten der Dateiname.
		if(currentFile != null) filename = currentFile.getName();
		
		String statusText = filename + " | ";
		
		// Im Editor wurde Kanten oder Transitionen geändert.
		if(this.petrinet.isEdited()) {
			
			statusText += Strings.getString(66); //"(editiert)"
			
		}else if(!this.petrinet.originalMarks()) { // Die geladene Startmarkierung ist nicht mehr die jetztige.
			
			statusText += Strings.getString(18); // "Die Anfangsmarkierung wurde geändert."
			
		}else { 
			// Die originale Startmarkierung wurde wieder hergestellt.
			statusText += Strings.getString(34); // "Die ursprüngliche Startmarkierung wurde wiederhergestellt."
		}
		// Neuen StatusString im Tab vermerken.
		this.currentTab.setStatusString(statusText);
		
		this.outerFrame.setStatusLine(statusText);
	}
	
	/**
	 * Die Aktuelle Startmarkierung des Petrinetzes wird wiederhergestellt.
	 */
	public void resetMarks() {
		
		if(this.petriGraph != null) {
			
			this.petrinet.reset();
			
			// Update der grafischen Darstellung.
			this.petriGraph.updateGraph();
			
			// Farben des partiellen EG zurücksetzen.
			this.petriConnectReach.getReachGraph().resetColor();
			
			// Startknoten des partiellen EG als markiert setzen.
			this.petriConnectReach.getReachGraph().resetRedNode();
		}
	}
	
	/**
	 * Führt die Analyse des aktuellen Petrinetzes auf Basis seiner Startmarkierung aus.<br>
	 * Um die Analyse unabhängig von Events zu machen, wird eine Kopie erstellt und diese dann in einem eigenen Thread analysiert.<br>
	 * Während des Kopiervorgangs wird der Tab bzgl. Änderungen des Petrinetzes eingefroren.
	 * @param atOnce
	 * atOnce sagt aus, ob mit der Darstellung des Petrinetzes auch gleich die Analyse angezeigt werden soll.
	 */
	public void singleAnalysis(boolean atOnce) {
		
		if(this.petrinet == null || this.currentTab.frozen) return;
		
		// Festlegen des Petrinetzes und des Tabs.
		final Petrinet petri = this.petrinet;
		
		final TabPanel finalCurrentTab = this.currentTab;
		
		// Verbiete die Veränderung des Petrinetzes.
		finalCurrentTab.frozen = true;
		
		new Thread(()->{
			
			Petrinet petrinetCopy = petri.copy();
			
			// Erlaube wieder die Veränderung des dargestellten Petrinetzes.
			finalCurrentTab.frozen = false;
			
			// Das Analyse-Objekt aus der Kopie erstellen.
			PetriAnalysis analyse = new PetriAnalysis(petrinetCopy);
			
			if(finalCurrentTab.getPetriConnectReach().getPetriGraph() != null && !atOnce) {
				
				// Das ursprüngliche Petrinetz reseten und die Darstellung von Petrinetz und partiellem EG updaten.
				petri.reset();
				
				finalCurrentTab.getPetriConnectReach().getPetriGraph().updateGraph();
				
				finalCurrentTab.getPetriConnectReach().getReachGraph().resetColor();
				
				finalCurrentTab.getPetriConnectReach().getReachGraph().resetRedNode();
			}

			// Analyse durchführen.
			ReachabilityGraph graph = analyse.analyze();
			
			// EG anzeigen.
			finalCurrentTab.makeNewReachGraph(graph);
			
			// String für den Dialog
			String limited;
			
			// Zusatz für die Textarea
			String additionString;
			
			if(graph.petrinetIsLimited()) {
				
				limited = Strings.getString(11);
				
				additionString = " " + Strings.getString(60) + graph.getReachabilityNodesArray().length + "; " + Strings.getString(63) + graph.getReachabilityEdgesArray().length;
				
			}else {
				
				limited = Strings.getString(12);
				
				additionString = " " + Strings.getString(61) + graph.getPathLength() + "; " + Strings.getString(62)  + graph.getPathAsString() + "; m:" +  graph.getM()[0].ID + "; m':" + graph.getM()[1].ID;
			}
			
			finalCurrentTab.setInfoText("---");
			
			File currentFile = finalCurrentTab.getCurrentFile();
			
			String filename = Strings.getString(39); // "Neu"
			
			// Falls es ein geladenes Netz ist, zeige den Dateinamen an.
			if(currentFile != null) filename = currentFile.getName();
			
			// Ausgabe im Textfeld
			finalCurrentTab.setInfoText(Strings.getString(10) + filename);
			
			finalCurrentTab.setInfoText(Strings.getString(13) + limited +  additionString + Strings.NEW_LINE);
			
			// Sofort-Analyse ist nicht aktiviert. Der Dialog wird angezeigt.
			if(!atOnce) {
				
				JOptionPane.showMessageDialog(this.outerFrame, Strings.getString(10) + filename + Strings.NEW_LINE
						+ Strings.getString(13) + limited,
						Strings.getString(9), JOptionPane.INFORMATION_MESSAGE);
			}
		}).start();
	}
	
	/**
	 * Analyse mehrerer Dateien.<br>
	 * Wird in eigenem Thread ausgeführt.<br>
	 * Darstellung des Ergebnisses im Textfeld.<br>
	 * Fehlerhafte Dateien werden unterhalb des Ergebnisses gesondert angezeigt.
	 * Die Ausgabe ist mit TabPanel.setInfoText synchronisiert, um sicherzustellen, dass die Ausgabe an einem Stück vonstattengeht.
	 * @param files
	 * Die zu analysierenden Dateien.
	 */
	public void multiAnalysis(File[] files) {
		
		// finals für den Thread
		final TabPanel finalCurrentTab = this.currentTab;
		
		final String directory = finalCurrentTab.getCurrentDirectory();
		
		new Thread(()->{
			
			// Alphabetische Sortierung und Konvertierung zu Strings.
			String[] fileNames = sortFiles(files);
			
			// Behälter für die partiellen EG's.
			ReachabilityGraph[] graphs = new ReachabilityGraph[files.length];
			
			File file;
			
			// Variablen für die Stringlängen.
			int nameMaxLength = Strings.getString(25).length(); // Die Länge der Überschrift "Dateiname" als Minimum
			
			int nodeMaxLength = 0;	
			
			int nodeLength = 0;
			
			int edgeMaxLength = 0;
			
			int edgeLength = 0;
			
			int countMaxLength = 0;
			
			int countLength = 0;
			
			int pathMaxLength = 0;
			
			int pathLength = 0;
			
			int mMaxLength = 0;
			
			int mLength = 0;
			
			final int limitedMaxLength = Strings.getString(22).length() + 1;
			
			// Gibt an, ob unbeschränkte Daten auszugeben sind. Dann kann die rechts liegende Trennlinie (unter der Überschrift) besser angepasst werden.
			boolean unlimitedDatas = false;	
			
			// Für potenzielle Fehler.
			ErrorMessageObject errorMessage;
			
			// Der String für Fehler-Meldungen.
			String messageString;
			
			Petrinet net;
			// Behälter für alle potenziellen Fehler-Strings.
			// Diese müssen erst gesammelt werden, um sie gesondert am Ende ausgeben zu können.
			ArrayList<String> errorStrings = new ArrayList<>();
			
			synchronized(finalCurrentTab) { // Sorgt dafür, dass das Textfeld zwischendurch nicht durch andere Threads unterbrochen wird, so dass die Ausgabe am Stück geschieht.
				finalCurrentTab.setInfoText(Strings.NEW_LINE + " ---" + Strings.NEW_LINE + " " + Strings.getString(4) + ":");	// String "Analyse mehrerer Dateien"
				
				// Dateien laden und parsen.				
				for(int i = 0; i < files.length; i++) {
					
					messageString = Strings.getString(31); // String "PNML-Datei fehlerhaft!"
					
					// Längeren Dateinamen gefunden.
					if(fileNames[i].length() > nameMaxLength) nameMaxLength = fileNames[i].length();
					
					// File erstellen.
					file = new File(directory + "/" + fileNames[i]);
					
					// Petrinet in der Implementierung
					net = new PetrinetImpl();
					
					PNMLParser parser = null;
					
					// Für mehr Robustheit dient das try. Hier wird auch die Fehleranalyse initiiert (Implementiert im Parser und in PetrinetImpl)
					try {
						
						parser = new PNMLParser(file, net);  // Der Parser füllt das Objekt petrinet.
						
						// Prüfe den Parse-Erfolg, auf Duplikate in Id's und auf nicht korrekte Kanten sowie negative Markierungen.
						
						if(!parser.parseSuccess) {
							
							throw new Exception();
						}
						
						errorMessage = net.checkForDuplicates(true);
						
						 // Duplikat bzgl. Id's gefunden.
						if(errorMessage != null) {
							
							messageString = errorMessage.TYPE + " : " + errorMessage.ELEMENT_ID1 + " / " + errorMessage.ELEMENT_ID2 + ".";
							
							throw new Exception();				
						}
						
						errorMessage = net.makeConnections();
						
						 // "Fehlerhafte Kanten"
						if(errorMessage != null) {
							
							messageString =  errorMessage.TYPE + " : " + errorMessage.ELEMENT_ID1 + " / " + errorMessage.ELEMENT_ID2 + ".";
							
							throw new Exception();
						}
						
						errorMessage = net.checkForNegativeMarks();
						
						if(errorMessage != null) {
							
							messageString =  errorMessage.TYPE + " : " + errorMessage.ELEMENT_ID1 + " / " + errorMessage.ELEMENT_ID2 + ".";
							
							throw new Exception();
						}
					}catch(Exception e) {
						// Durch Null-Setzen kann festgehalten werden, wo Parsefehler waren.
						graphs[i] = null;
						
						// Fehlermeldungen sammeln.
						errorStrings.add(fileNames[i] + ": " + messageString);
						
						continue;
					}
					
					// Das Analyse-Object.
					PetriAnalysis analyse = new PetriAnalysis(net);
					
					finalCurrentTab.setInfoText(Strings.getString(10) + fileNames[i]);	 // String "Analyse von <Dateiname>"
					
					// Analyse und Füllen des ReachabilityGraphen.
					graphs[i] = analyse.analyze();
					
					// Je nach Analyseergebnis die Ausgabe anpassen.
					if(graphs[i].petrinetIsLimited()) {
						
						// Stringlängen anpassen.
						nodeLength = getIntStringLength(graphs[i].getReachabilityNodesArray().length);
						
						edgeLength = getIntStringLength(graphs[i].getReachabilityEdgesArray().length);
						
						if(nodeLength > nodeMaxLength) nodeMaxLength = nodeLength;
						
						if(edgeLength > edgeMaxLength) edgeMaxLength = edgeLength;
						
					}else { // !petrinetIsLimited()
						
						unlimitedDatas = true;
						
						// Stringlängen anpassen.
						countLength = getIntStringLength(graphs[i].getPathLength());
						
						if(countLength > countMaxLength) {
							
							countMaxLength = countLength;
						}
						
						pathLength = graphs[i].getPathAsString().length();
						
						if(pathLength > pathMaxLength) {
							
							pathMaxLength = pathLength;
						}
						
						mLength = graphs[i].getReachabilityNodesArray()[0].ID.length();
						
						if(mLength > mMaxLength) {
							
							mMaxLength = mLength;
						}
					}		
				}
				// Ergebnisse ausgeben
				
				// Stringlängen anpassen.				
				nameMaxLength++; // Für das Leerzeichen
				
				nodeMaxLength++; // Für das Leerzeichen
				
				countMaxLength++; // Für das Leerzeichen
				
				pathMaxLength += 2; // +2 für Doppelpunkt und Semikolon
				
				mMaxLength += 2; // +2 für Komma und Leerzeichen.
				
				// Länge der letzten Trennlinie
				int lastLineLength = countMaxLength + pathMaxLength + 2 * mMaxLength - 1;
				
				if(!unlimitedDatas) lastLineLength = Strings.getString(27).length();
				
				// Überschrift
				finalCurrentTab.setInfoText("\n " + Strings.getString(20) + ":"); // "Ergebnis"
				
				final String header = "%-" + nameMaxLength + "s|%-" + limitedMaxLength +"s|%s"; // Formatierungs-String
				
				finalCurrentTab.setInfoText(String.format(header, "", "", Strings.getString(26)));
				
				finalCurrentTab.setInfoText(String.format(header, Strings.getString(25), Strings.getString(22), Strings.getString(27)));
				
				// Trennlinie
				finalCurrentTab.setInfoText(String.format(header, getLine(nameMaxLength), getLine(limitedMaxLength), getLine(lastLineLength)));
				
				String output;
				
				// Formatierungs-Strings je nach beschränkt/unbeschränkt.
				final String limitedString = "%-" + nameMaxLength + "s|%-" + limitedMaxLength +"s|%" + nodeMaxLength + "s / %" + edgeMaxLength + "s";
				
				final String unlimitedString = "%-" + nameMaxLength + "s|%-" + limitedMaxLength  + "s|%" + countMaxLength + "s:%-" + pathMaxLength + "s%-" + mMaxLength + "s%s";
				
				final String yes = " " + Strings.getString(23);
				
				final String no = " " + Strings.getString(24);
				
				// EG's durchgehen
				for(int i = 0; i < files.length; i++) {
					
					if(graphs[i] == null) continue; // Fehler in pnml	
					
					else if(graphs[i].petrinetIsLimited()) {
						// Ausgabe von Dateiname, Beschränkheit, Knotenanzahl / Kantenanzahl
						output = String.format(limitedString, fileNames[i], yes, graphs[i].getReachabilityNodesArray().length + "", + graphs[i].getReachabilityEdgesArray().length + "");
						
					}else {
						// Ausgabe von Dateiname, Beschränkheit, Knotenanzahl, Pfad, m und m'
						output = String.format(unlimitedString, fileNames[i], no,
								graphs[i].getPathLength(), graphs[i].getPathAsString() + ";", graphs[i].getM()[0].ID + ",", graphs[i].getM()[1].ID);
					}
					
					finalCurrentTab.setInfoText(output);
				}
				
				// Ausgabe der fehlerhaften Dateien.
				if(errorStrings.size() != 0) {
					
					// Überschrift dazu
					this.currentTab.setInfoText(Strings.NEW_LINE + " " + Strings.getString(56) + Strings.NEW_LINE);
					
					// Fehler ausgeben
					for(String errorString : errorStrings) {
						finalCurrentTab.setInfoText(errorString);
					}
				}
			}
		}).start();
	}
	
	// Gibt die Stringlänge eines (positiven) Integers zurück.
	private static int getIntStringLength(int number) {
		
		int length = 1;
		
		while(number > 9) {
			
			length++;
			
			number /= 10;
		}
		return length;
	}
	
	// Bindestrich-Linie der Länge len erzeugen.
	private String getLine(int len) {
		String line = "";
		for(int i = 0; i < len; i++) {
			line += "-";
		}
		return line;
	}
	
	//Erstellt auf Basis eines File-Arrays ein alphabetisch sortiertes String-Array
	private String[] sortFiles(File[] files) {
		
		// Behälter für die Strings.
		String[] fileNames = new String[files.length];
		
		// Behälter füllen.
		for(int i = 0; i < files.length; i++) {
			fileNames[i] = files[i].getName();
		}
		
		// TEST: fileNames = new String[] {"c","d","a", "A", "S", "0", "huhu"};
		// Sortieren.
		fileNames = Strings.sort(fileNames);
		
		/*for(int i = 0; i < fileNames.length; i++) {
			System.out.print(fileNames[i] + " ");
		}*/
		return fileNames;
	}

	/**
	 * Realisiert das wiederholte Laden einer Datei.
	 */
	public void loadAgain() {
		
		if(this.currentTab.frozen) return;
		
		File file = this.currentTab.getCurrentFile();
		
		if(file != null) {
			
			openData(file);
		}		
	}
	
	/**
	 * Lädt bei next == true die nächste und bei next == false die vorige pnml-Datei ( alphabetisch).
	 * @param next
	 */
	public void nextOrPreviousPetriGraph(boolean next) {
		
		String currentDirectory = this.currentTab.getCurrentDirectory();
		
		// Falls noch keine Datei im Tab geladen wurde, benutze das Beispiel-Verzeichnis.
		if(currentDirectory == null) currentDirectory = Strings.EXAMPLE_DIRECTORY;
		
		File directory = new File(currentDirectory);
		
		//Zur Sicherheit
		if(!directory.isDirectory()) return;
		
		// In fileNames per PnmlFilter alle pnmls  des Verzeichnisses raussuchen.
		String[] fileNames = directory.list(new PnmlFileFilter());
		
		if(fileNames == null || fileNames.length == 0) return;
		
		String nextOrPrevious = null;
		
		if(next) {
			
			nextOrPrevious = goThroughFilesNext(fileNames);			
		}else {
			
			nextOrPrevious = goThroughFilesPrevious(fileNames);
		}
		
		if(nextOrPrevious !=  null) {
			
			File file = new File(currentDirectory + "/" + nextOrPrevious);
			
			// Jeder Tab hat seine eigene File
			this.currentTab.setCurrentFile(file);			
			openData(file);
		}		
	}
	
	// Die lexikographisch nächste File raussuchen.
	private String goThroughFilesNext(String[] fileNames) { // Nonull && fileNames.length > 0
		
		File currentFile = this.currentTab.getCurrentFile();
		
		if(currentFile == null) { // Es wurde noch keine Datei ausgewählt => Wähle die lexikographische erste im Verzeichnis
			
			// smallestString bezieht auf die Position im Alphabet.
			String smallestString = fileNames[0];
			
			for(String fileName : fileNames) {
				// Vergleich mit dem bisher kleinsten String.
				if(fileName.compareTo(smallestString) < 0) {
					
					smallestString = fileName;
				}
			}
			return smallestString;
		}
		
		// greaterString ist der aktuell nächstgrößere gefundene String.
		String greaterString = null;
		
		// Der Name der aktuell geöffneten Datei
		String currentFileName = currentFile.getName();
		
		for(String fileName : fileNames) {
			
			// fileName lexikografisch größer
			if(currentFileName.compareTo(fileName) < 0) { 
				
				// greaterString noch nicht gefunden
				if(greaterString == null) {
					
					greaterString = fileName;
					
				}else if(fileName.compareTo(greaterString) < 0){ //currentFileName < fileName < greaterString
					greaterString = fileName;
				}
			}
		}	
		return greaterString;
	}
	
	// Wie gotThroughFilesNext, nur andersherum.
	private String goThroughFilesPrevious(String[] fileNames) { // Nonull && fileNames.length > 0
		
		File  currentFile = this.currentTab.getCurrentFile();
		
		if(currentFile == null) {  // Es wurde noch keine Datei ausgewählt => Wähle die lexikographische letzte im Verzeichnis
			String greatestString = fileNames[0];
			
			for(String fileName : fileNames) {
				
				if(fileName.compareTo(greatestString) > 0) {
					
					greatestString = fileName;
				}
			}
			return greatestString;
		}
		//smallerString ist der aktuell nächstkleinere gefundene String.
		String smallerString = null;
		
		// Der Name der aktuell geöffneten Datei
		String currentFileName = currentFile.getName();
		
		for(String fileName : fileNames) {
			
			// fileName lexikografisch kleiner
			if(currentFileName.compareTo(fileName) > 0) { 
				
				// smallerString noch nicht gefunden
				if(smallerString == null) {
					
					smallerString = fileName;
					
				}else if(fileName.compareTo(smallerString) > 0){ //currentFileName > fileName > smallerString
					
					smallerString = fileName;
				}
			}
		}	
		return smallerString;
	}

	/**
	 * Lösche-EG-Button: Löscht den aktuellen, partiellen EG und setzt das Petrinetz auf die Anfangsmarkierung.
	 */
	public void deleteEG() {
		
		if(this.currentTab.frozen) return;
		
		if(this.petriGraph != null) {
			
			this.petrinet.reset();
			
			this.petriGraph.updateGraph();
			
			// Beginne den EG.
			this.petriConnectReach = this.currentTab.startReachabilityGraph();
		}
	}
	
	/**
	 * Legt fest, ob die Sofort-Analyse aktiviert ist oder nicht.
	 * @param atOnce
	 */
	public void setStartWithReachabilityGraph(boolean atOnce) {
		
		this.startWithReachabilityGraph = atOnce;
		
		// Sorgt dafür, dass die Analyse gleich durchgeführt wird und man nicht zweimal klicken muss!
		if(atOnce) singleAnalysis(atOnce);
	}
	
	/**
	 * Getter-Funktion
	 * @return boolean
	 * startWithRachabilityGraph
	 */
	public boolean startWithReachabilityGraph() {
		
		return this.startWithReachabilityGraph;
	}

	/**
	 * Getter-Funktion.
	 * @return boolean
	 * editorMode
	 */
	public boolean getEditorMode() {
		
		return this.editorMode;
	}

	/**
	 * Setter-Funktion für editorMode.<br>
	 * Wechselt zwischen Editor- und normalem Modus.
	 * @param editorMode
	 */
	public void setEditorMode(boolean editorMode) {
		
		this.editorMode = editorMode;
		
		ToolBarConnectPetri tbcp = this.currentTab.getToolbarConnectPetri();
		
		// Schaltet in den Editor-Modus.
		if(editorMode) {
			
			// Wechsel zum Editor mit vorhandenem Petrigraphen, welches dann editiert werden kann.
			if(this.petriGraph != null) {
				resetMarks();
				if(tbcp == null) {
					tbcp = new ToolBarConnectPetri(this, this.petriGraph);
					this.currentTab.setToolbarConnectPetri(tbcp);
				}else {
					tbcp.setMarkedItem(this.currentTab.getPetriConnectReach().getMarkedPlace());
				}
				tbcp.setTextFields();
				
			// Wechsel zum Editor, ohne dass ein Petrinetz vorhanden ist.
			// In dem Fall wird ein neues Petrinetz angelegt.
			}else {startEmptyPetrinet();}
			
			if(tbcp != null) {
				
				// actionMode zurücksetzen.
				tbcp.setActionMode(0);
			}			
		}else { // !editorMode. Schaltet zurück in den normalen Modus.
			
			// Schaltet mit vorhandenem Petrinetz zurück.
			if(this.petriGraph != null && tbcp != null) {
				
				// actionMode zurücksetzen.
				tbcp.setActionMode(0);
				
				// Markierte Kante oder Transition zurücksetzen. (Eine markierte Stelle bleibt markiert).
				tbcp.setMarkedItem(null);
			}
		}
		// Änderung der ToolBar.
		this.outerFrame.getToolBar().setEditorToolbar();
	}

	/**
	 * Getter-Funktion.
	 * @return {@link gui.OuterFrame}
	 */
	public OuterFrame getOuterFrame() {
		
		return this.outerFrame;
	}

	/**
	 * Im Fall, dass die Sofort-Analyse aktiviert ist, wird eine neue Analyse durchgeführt.
	 * Anderfalls wird die Lösche-EG-Funktion ausgeführt.
	 */
	public void updateEG() {
		
		if(this.startWithReachabilityGraph) {
			
			singleAnalysis(true);
			
			this.petriGraph.updateGraph();
		}
		
		else deleteEG();
	}

	/**
	 * Diese Funktion startet im Editor-Modus ein leeres Petrinetz.
	 */
	public void startEmptyPetrinet() {
		
		// Buttons im Editor zurücksetzen.
		this.outerFrame.getToolBar().unmarkButtons();
		
		// Als Signal dafür, dass es sich hier um ein nicht geladenes Petrinetz handelt, wird im Tab currentFile = null gesetzt.
		this.currentTab.setCurrentFile(null);
		
		// Petrinet in der Implementierung
		this.petrinet = new PetrinetImpl();
		
		// Petrinet.sortedPlaces initiieren.
		this.petrinet.sortPlaces();
		
		this.currentTab.setStatusString(Strings.getString(39));	// "Neu"
		
		this.outerFrame.setStatusLine(Strings.getString(39)); // "Neu"
		
		// Petrinetz grafisch initiieren.
		this.petriGraph = this.currentTab.makePetriGraph(this.petrinet);
		
		// Bei der Neuerstellung eines Petrinetzes werden diese BorderNodes zur Verbesserung der Verteilung der ersten Knoten gesetzt.
		this.petriGraph.borderNodes();
		
		// Beginne den EG, welcher hier logischerweise nur aus einem leeren Startknoten besteht.
		this.petriConnectReach = this.currentTab.startReachabilityGraph();
		
		// Verbindung zwischen Petrinetz und Toolbar initiieren.
		this.currentTab.setToolbarConnectPetri(new ToolBarConnectPetri(this, this.petriGraph));
			
		if(!editorMode) {
			// Wechsle automatisch in den EditorModus.
			this.outerFrame.getMenu().setEditorMode();
		}
		// Id- und Name-Feld zurücksetzen.
		this.outerFrame.getToolBar().getIdField().setText("");
		
		this.outerFrame.getToolBar().getNameField().setText("");		
	}
	/**
	 * Speichert ein Petrinetz als pnml-Datei.<br>
	 * Weil die Konsistenz bereits bei der Erstellung bzw. beim Laden geprüft wird, erfolgt hier keine weitere Prüfung.<br>
	 * Die Koordinaten werden geeignet angepasst.
	 * @param file
	 * Die Datei, in die geschrieben wird.
	 * @param ask
	 * Bei ask == true wird bei einer bereits existierenden Datei eine Bestätigung verlangt. Ansonsten wird einfach überschrieben.
	 */
	public void saveData(File file, boolean ask) {
		
		if(file == null || this.petrinet == null) return;
		
		String message = Strings.getString(59); //"Speichern erfolgreich"
		
		String fileName = file.getAbsolutePath();
		
		// Das Suffix muss ergänzt werden.
		if(!(fileName.toLowerCase().endsWith(".pnml"))) {
			
			fileName = file.getAbsolutePath() + ".pnml";
			
			// Erstelle die neue File
			File otherFile = new File(fileName);
			
			// Prüfe, ob diese File schon vorhanden ist.
			if(otherFile.exists()) {
				
				if(ask) {
					// Confirm-Dialog anzeigen.
					int res = JOptionPane.showConfirmDialog(this.outerFrame, Strings.getString(58));
					
					if(res != JOptionPane.OK_OPTION) return;	
				}
			}
			else {
				// Hier geht alles klar, so dass in otherFile gespeichert wird.
				file = otherFile;
			}
		// Das Suffix ist schon vorhanden.
		}else if(file.exists() && ask) {
			
			 // Nachfragen, ob die vorhandene File überschrieben werden soll.
			int res = JOptionPane.showConfirmDialog(this.outerFrame, Strings.getString(58));
			
			if(res != JOptionPane.OK_OPTION) return;
		}
		// Schreib-Vorgang.
		try {
			PNMLWopedWriter pnmlWriter = new PNMLWopedWriter(file);
			
			pnmlWriter.startXMLDocument();
			
			// Größe anpassen.
			this.petrinet.getGreaterXY();
			
			// Die Y-Koordinate muss gesondert behandelt werden, damit sie nicht negativ ist.
			String y;
			
			String name;
			
			// Stellen durchgehen.
			for(Place item : this.petrinet.getSortedPlaces()) {
				
				y = ((int)item.getY() * -1) + "";
				
				name = "";
				if(item.getName() != null) name = item.getName();
				
				pnmlWriter.addPlace(item.getId(), name, (int)item.getX() + "", y, item.getStartMarks() + "");
			}
			// Transitionen durchgehen.
			for(Transition item : this.petrinet.getTransitions()) {
				
				y = ((int)item.getY() * -1) + "";
				
				name = "";
				if(item.getName() != null) name = item.getName();
				
				pnmlWriter.addTransition(item.getId(), name, (int)item.getX() + "", y);
			}
			// Kanten durchgehen.
			for(ModelEdge item : this.petrinet.getEdges()) {
				
				name = "";
				if(item.getName() != null) name = item.getName();
				
				pnmlWriter.addArc(item.getId(), name, item.source.getId(), item.target.getId(), item.getWeight() + "");
			}	
			
			pnmlWriter.finishXMLDocument();
			
			// Jetzt kann die Datei identifiziert werden und wird daher im Tab gesetzt, damit sie neu geladen oder schnell gespeichert werden kann.
			this.currentTab.setCurrentFile(file);
			
			this.getCurrentTab().setStatusString(file.getName());
			
			this.outerFrame.setStatusLine(file.getName());
			
		}catch(Exception e) {
			// Normalerweise sollte hier nichts schiefgehen. Falls doch, sollte der Nutzer im Textbereich informiert werden.
			message = e.getMessage();
		}
		this.currentTab.setInfoText(message);		
	}
	
	/**
	 * Getter-Funktion
	 * @return {@link interfaces.Petrinet}
	 */
	public Petrinet getPetrinet() {
		
		return this.petrinet;
	}
}
