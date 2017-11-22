package rendezvous.collection;

import java.util.NoSuchElementException;
import java.util.concurrent.Callable;
import java.util.concurrent.CompletionService;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutorCompletionService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

import rendezvous.Helper;
import rendezvous.entities.Thing;
import rendezvous.logging.IProcessListener;
import rendezvous.logging.JLog;

public class Collector implements Callable<Object>, IProcessListener {

	public static final CompletionService<Object> service
		= new ExecutorCompletionService<Object>(Executors.newCachedThreadPool());
	
	private static int maxThreads = 2;
	
	private static ConcurrentLinkedQueue<Thing> collection = new ConcurrentLinkedQueue<>();
	private static AtomicBoolean isRunning = new AtomicBoolean(false);
	
	
	public static synchronized void add(Thing thing) {
		
		if (!isRunning.get()) {

			isRunning.set(true);
			
			for (int ctr = 0; ctr < maxThreads; ctr++) {
				service.submit(new Collector());
			}
			
			JLog.debug("Collector started");
			
		}
		
		collection.add(thing);
		ProgressMonitor.incrementTotal(1);
	}


	@Override
	public Object call() throws Exception {

		while (!ProgressMonitor.isDone()) {
			
			/*
			 *  Check if queue is not empty
			 *  
			 */
			Thing thing = null;
			
			try {
				
				thing = collection.remove();
				
				JLog.debug("Processing " + thing.getDestination());
				Downloader.Download(thing);
				ProgressMonitor.incrementProgress(1);
				
			} catch (NoSuchElementException e) {
				
				Helper.secondSleep(1);
				continue;
			}

		}
		
		
		if (ProgressMonitor.isDone()) {
			isRunning.set(false);
			JLog.debug("Processing done!");
			processDone();
		}
		
		return null;
	}


	@Override
	public void processDone() {
		
		JLog.info("Collector Done");
	}


	@Override
	public void processUpdate(int progress, int totalProgress) {
		// TODO Auto-generated method stub
		
	}


	@Override
	public void processError(Exception e) {
		
		JLog.error(e.getMessage());
	}

}
