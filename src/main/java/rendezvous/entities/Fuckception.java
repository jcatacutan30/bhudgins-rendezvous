package rendezvous.entities;

public class Fuckception extends Exception{
	
	private String data;
	
	public Fuckception(String message) {
		super(message);
	}
	
	public Fuckception(String message, String dat) {
		super(message);
		data = dat;
	}
	
	public Fuckception(String message, Exception e) {
		super(message, e);
	}
	
	public String getData() {
		return data;
	}

}
