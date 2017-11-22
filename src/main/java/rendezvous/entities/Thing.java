package rendezvous.entities;

import rendezvous.Helper;
import rendezvous.admix.Admix;
import rendezvous.admix.SavePathText;

public class Thing {

	private String path;
	private String destination;
	private boolean isDownloaded = false;
	
	public Thing(String p) {
		path = p;
		
		setDestination();
	}
	
	private void setDestination() {
		
		SavePathText txt = (SavePathText) Admix.getJComp("savePathText");
		
		destination = path.replace("http://192.168.21.43/highres/", txt.getText() + "/");
		destination = destination.replaceAll("/LB-WH-IPH6.jpg", "");
	}
	
	public String getPath() {
		return path;
	}
	
	public boolean isDownloaded() {
		return isDownloaded;
	}
	
	public String getDestination() {
		return destination;
	}
}
