package rendezvous.logging;

import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.io.UnsupportedEncodingException;
import java.util.List;

import rendezvous.entities.Fuckception;

public class Writer implements IJLog{
	
	private PrintWriter writer;
	
	public Writer (String logsName) throws Fuckception {

		try {
			
			writer = new PrintWriter(logsName + ".log", "Shift-JIS");
			
		} catch (FileNotFoundException | UnsupportedEncodingException e) {
			
			throw new Fuckception("Unable to create log files", e);
		}
	}
	
	public void close () {
		
		writer.close();
	}

	public void log (String log) {
		
		writer.println(log);
		writer.flush();
	}

	@Override
	public void receiveLog(String log) {
		log(log);
	}
}
