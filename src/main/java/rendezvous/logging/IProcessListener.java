package rendezvous.logging;

public interface IProcessListener {

	void processDone();
	void processUpdate(int progress, int totalProgress);
	void processError(Exception e);
}
