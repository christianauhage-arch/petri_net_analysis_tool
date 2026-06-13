package adapter;

import java.io.File;
import java.io.FilenameFilter;

/**
 * Ein Filter für Pnml-Dateien, um im Verzeichnis nur pnml-Dateien herauszusuchen.<br>
 * Implementiert das Interface FilenameFilter.
 */
public class PnmlFileFilter implements FilenameFilter{

	/**
	 * Prüft, ob der Dateiname mit pnml endet.
	 */
	@Override
	public boolean accept(File dir, String name) {
		
		String lower = name.toString().toLowerCase();
		
		if(lower.endsWith(".pnml")) return true;
		
		return false;
	}
}
