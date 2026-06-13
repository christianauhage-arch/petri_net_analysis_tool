package gui;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.io.File;
import javax.swing.JCheckBox;
import javax.swing.JFileChooser;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.filechooser.FileNameExtensionFilter;
import statics.Strings;
import main.Controller;

/**
 * Realisiert das Menü des Programms.<br>
 * Erbt von JMenuBar.<br>
 * Implementiert die Interfaces ActionListener und ItemListener.
 */
public class MenuBar extends JMenuBar implements ActionListener, ItemListener{
	
	private final Controller controller;
	
	// Der äußere Frame
	private final OuterFrame outerframe;
	
	// Beinhaltet die folgenden Menupunkte
	private final JMenu fileMenu;
	
	// Öffnet eines FileChooser zwecks Öffnen einer Pnml-Datei.
	private final JMenuItem openFile;
	
	// Lädt die aktuelle Datei neu.
	private final JMenuItem loadAgain;
	
	// Öffnet eines FileChooser zwecks Multi-Analyse.
	private final JMenuItem multiAnalysis;
	
	// Erstellt ein neues Petrinetz und schaltet in den Editormodus.
	private final JMenuItem newPetrinet;
	
	// Speichert eine Datei unter bekanntem Namen.
	private final JMenuItem save;
	
	// Speichert eine Datei unter neuem Name
	private final JMenuItem saveAs;
	
	// Beendet das Programm.
	private final JMenuItem close;
	
	// Beinhaltet nur einen Menupunkt
	private final JMenu hilfeMenu;
	
	// Zeigt Informationen an (siehe Aufgabenstellung)
	private final JMenuItem info;
	
	// Beinhaltet die folgenden Einstellungen
	private final JMenu settings;
	
	// Spracheinstellung.
	private final JCheckBox english;
	
	private final JCheckBox german;
	
	// Ermöglicht es, das immer sofort die Beschränkheits-Analyse beim Öffnen einer Pnml-Datei durchgeführt wird (Ohne den Ergebnis-Dialog).
	private final JCheckBox analyzeAtOnce;
	
	// Stelle vom normalen zum Editor-Modus um.
	private final JCheckBox editorMode;
	
/**
 * Param outerFrame ist ein {@link OuterFrame} und das Hauptfenster des Programms.<br>
 * Param controller ist ein {@link main.Controller}.
 * @param outerFrame
 * @param controller
 */
	public MenuBar(OuterFrame outerFrame, Controller controller) {
		
		this.outerframe = outerFrame;
		
		this.controller = controller;
		
		// Datei-Menü:
		
		this.fileMenu = new JMenu(Strings.getString(1));
		
		this.openFile = new JMenuItem(Strings.getString(2));
		
		this.openFile.addActionListener(this);
		
		this.loadAgain = new JMenuItem(Strings.getString(3));
		
		this.loadAgain.addActionListener(this);
		
		this.newPetrinet = new JMenuItem(Strings.getString(39));
		
		this.newPetrinet.addActionListener(this);
		
		this.save = new JMenuItem(Strings.getString(40));
		
		this.save.addActionListener(this);
		
		this.saveAs = new JMenuItem(Strings.getString(41));
		
		this.saveAs.addActionListener(this);
		
		this.multiAnalysis = new JMenuItem(Strings.getString(4) + "...");
		
		this.multiAnalysis.addActionListener(this);
		
		this.close = new JMenuItem(Strings.getString(5));
		
		this.close.addActionListener(this);
		
		this.fileMenu.add(this.openFile);
		
		this.fileMenu.add(this.loadAgain);
		
		this.fileMenu.add(this.newPetrinet);
		
		this.fileMenu.add(this.save);
		
		this.fileMenu.add(this.saveAs);
		
		this.fileMenu.add(this.multiAnalysis);
		
		this.fileMenu.add(this.close);
		
		add(fileMenu);
		
		// Hilfe-Menü:
		
		this.hilfeMenu = new JMenu(Strings.getString(30));
		
		this.info = new JMenuItem(Strings.INFO);
		
		this.info.addActionListener(this);
		
		hilfeMenu.add(this.info);
		
		this.add(hilfeMenu);
		
		// Einstellungs-Menu:
		
		this.settings = new JMenu(Strings.getString(33));
		
		// false bedeutet nicht ausgewählt
		this.english = new JCheckBox(Strings.ENGLISCH, false);
		
		this.english.addItemListener(this);		

		this.german = new JCheckBox(Strings.DEUTSCH, true);
		
		this.german.addItemListener(this);

		this.analyzeAtOnce = new JCheckBox(Strings.getString(35), false);
		
		this.analyzeAtOnce.addItemListener(this);

		this.editorMode = new JCheckBox(Strings.getString(42), false);
		
		this.editorMode.addItemListener(this);
		
		this.settings.add(this.english);
		
		this.settings.add(this.german);
		
		this.settings.add(this.analyzeAtOnce);
		
		this.settings.add(this.editorMode);
		
		this.add(settings);
	}

	/**
	 * Implementiert die Events der JMenuItems.
	 */
	@Override
	public void actionPerformed(ActionEvent e) {
		
		// Das ausgewählte Objekt.
		Object o = e.getSource();
		
		if(o == this.openFile) openFile(false);
		
		else if(o == this.loadAgain) this.controller.loadAgain();
		
		else if(o == this.multiAnalysis) openFile(true);
		
		else if(o == this.close) System.exit(0);
		
		else if(o == this.info) {
			
			// Info-Dialog
			String infos = "java.version: " + System.getProperty("java.version") + Strings.NEW_LINE + "user.dir: " + System.getProperty("user.dir");
			
			JOptionPane.showMessageDialog(outerframe, infos, Strings.INFO, JOptionPane.INFORMATION_MESSAGE);
			
		}else if(o == this.newPetrinet) this.controller.startEmptyPetrinet();
		
		else if(o == this.save && this.controller.getPetrinet() != null) {
			
			File file = this.controller.getCurrentTab().getCurrentFile();
			
			// Ist die aktuelle File null, so muss erst noch eine ausgewählt werden.
			if(file == null) openSaveFile();
			
			// Ansonsten kann unter save sogleich unter dem aktuellen Namen gespeichert werden.
			else this.controller.saveData(file, false);
			
		}else if(o == this.saveAs  && this.controller.getPetrinet() != null) openSaveFile();
	}
	
	/**
	 * Implementiert die Events der JCheckBoxes.
	 */
	@Override
	public void itemStateChanged(ItemEvent e) {
		
		// Das ausgewählte Objekt
		Object o = e.getSource();
		
		if(o == this.analyzeAtOnce) {
			
			if(e.getStateChange() == ItemEvent.SELECTED) this.controller.setStartWithReachabilityGraph(true); // true bedeutet sofortige Analyse
			
			else this.controller.setStartWithReachabilityGraph(false);
			
		// Implementiert den Wechsel der Sprachen und den Wechsel der Haken der JCheckBoxes.
		}else if(o == this.english) {
			
			if(e.getStateChange() == ItemEvent.SELECTED) {
				
				// 1 steht für Englisch
				Strings.setSpeech(1);
				
				this.german.setSelected(false);
				
			}else {
				
				// Deutsch
				Strings.setSpeech(0);
				
				this.german.setSelected(true);
			}
			
			// Aktualisieren der Sprache im Menu und in der Toolbar.
			this.outerframe.getMenu().updateLanguage();	
			
			this.outerframe.getToolBar().updateLanguage();
			
		}else if(o == this.german) {
			
			if(e.getStateChange() == ItemEvent.SELECTED) {
				
				// 0 steht für Deutsch
				Strings.setSpeech(0);
				
				this.english.setSelected(false);
				
			}else {
				
				//Englisch
				Strings.setSpeech(1);
				
				this.english.setSelected(true);
			}
			
			// Aktualisieren der Sprache im Menu und in der Toolbar
			this.outerframe.getMenu().updateLanguage();		
			
			this.outerframe.getToolBar().updateLanguage();
			
		}else if(o == this.editorMode) {
			
			// Startet den Editor-Modus
			if(e.getStateChange() == ItemEvent.SELECTED) this.controller.setEditorMode(true);
			
			else this.controller.setEditorMode(false);
		}
	}
	
	/**
	 * Diese Funktion simuliert einen Klick auf den Editor-Modus-Haken.
	 */
	public void setEditorMode() {
		
		this.editorMode.doClick();
	}
	
	// Öffnet den Filechooser. 
	// multiAnalysis == true erlaubt die Auswahl mehrerer Dateien.
	private void openFile(boolean multiAnalysis) {
		
		JFileChooser fileChooser = new JFileChooser();
		
		// Erlaube die Auswahl mehrerer Dateien.
		if(multiAnalysis) fileChooser.setMultiSelectionEnabled(multiAnalysis);
		
		// Setze die anzuzeigenden Dateien und die Endungs-Auswahl im FileChooser.
		FileNameExtensionFilter filter = new FileNameExtensionFilter("pnml", "pnml");
		
		fileChooser.setFileFilter(filter);
		
		// Nur für den Fall, dass später keine controller.currentDirectory gesetzt ist. In dem Fall wird das Home-Verzeichnis angezeigt.
		File currentDirectory = null;
		
		if(controller.getCurrentTab().getCurrentDirectory() != null) {
			
			currentDirectory = new File(controller.getCurrentTab().getCurrentDirectory());
		}else {
			
			currentDirectory = new File(Strings.EXAMPLE_DIRECTORY);
		}
		
		fileChooser.setCurrentDirectory(currentDirectory);
		
		// Der Rückgabewert.
		int returnVal = fileChooser.showOpenDialog(this.outerframe);
		
		if(returnVal == JFileChooser.APPROVE_OPTION) {
			
			String directory = fileChooser.getCurrentDirectory().toString();
			
			// Jeder Tab hat sein eigenes Basis-Verzeichnis.
			this.controller.getCurrentTab().setCurrentDirectory(directory);
			
			if(multiAnalysis) {
				
				File[] files = fileChooser.getSelectedFiles();
				
				this.controller.multiAnalysis(files);
				
			}else {
				
				File file = fileChooser.getSelectedFile();
				
				// Jeder Tab hat seine eigene File
				this.controller.getCurrentTab().setCurrentFile(file);
				
				this.controller.openData(file);
			}
		}
	}
	// Öffnet den Filechooser zwecks Speichern.
	private void openSaveFile() {
		
		JFileChooser fileChooser = new JFileChooser();
		
		FileNameExtensionFilter filter = new FileNameExtensionFilter("pnml", "pnml");
		
		fileChooser.setFileFilter(filter);
		
		// Nur für den Fall, dass später keine currentDirectory gesetzt ist.
		File currentDirectory = null;
		
		if(controller.getCurrentTab().getCurrentDirectory() != null) {
			
			currentDirectory = new File(controller.getCurrentTab().getCurrentDirectory());
			
		}else {
			
			currentDirectory = new File(Strings.EXAMPLE_DIRECTORY);
		}
		
		fileChooser.setCurrentDirectory(currentDirectory);
		
		int returnVal = fileChooser.showSaveDialog(this.outerframe);
		
		if(returnVal == JFileChooser.APPROVE_OPTION) {
			
			String directory = fileChooser.getCurrentDirectory().toString();
			
			// Jeder Tab hat sein eigenes Basis-Verzeichnis.
			this.controller.getCurrentTab().setCurrentDirectory(directory);
			
			File file = fileChooser.getSelectedFile();

			this.controller.saveData(file, true);
		}
	}
	

	/**
	 * Verändert die Sprache der Menü-Einträge mittels {@link statics.Strings#getString(int)}.
	 */
	public void updateLanguage() {
		
		// fileMenu:
		
		this.fileMenu.setText(Strings.getString(1));
		
		this.openFile.setText(Strings.getString(2));
		
		this.loadAgain.setText(Strings.getString(3));
		
		this.newPetrinet.setText(Strings.getString(39));
		
		this.save.setText(Strings.getString(40));
		
		this.saveAs.setText(Strings.getString(41));
		
		this.multiAnalysis.setText(Strings.getString(4) + "...");
		
		this.close.setText(Strings.getString(5));
		
		// Hilfemenu:
		
		this.hilfeMenu.setText(Strings.getString(30));
		
		// Einstellungsmenü:
		
		this.settings.setText(Strings.getString(33));
		
		this.analyzeAtOnce.setText(Strings.getString(35));
		
		this.editorMode.setText(Strings.getString(42));
	}
}
