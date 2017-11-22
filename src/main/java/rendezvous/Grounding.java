package rendezvous;

import java.io.IOException;

import rendezvous.admix.Admix;
import rendezvous.collection.Seeker;
import rendezvous.logging.JLog;

public class Grounding {

	public static void main(String[] args) {
		
		setLogFile();
		
		try {
			Helper.loadProperties();
		} catch (IOException e) {
			JLog.error(e.getMessage());
			Helper.exit(e);
		}
		
		Admix ui = new Admix();
		
		// Seeker.seek();
	}
	
	private static void setLogFile() {
		
		JLog.info("Setting log file...");
	}
}
