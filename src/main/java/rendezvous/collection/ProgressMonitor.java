package rendezvous.collection;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

import rendezvous.Helper;
import rendezvous.logging.IStatusProgress;

public class ProgressMonitor implements Callable<Object> {
	
	public static final ExecutorService execService = Executors.newCachedThreadPool(); 
	
	private static AtomicInteger progress = new AtomicInteger(0);
	private static AtomicInteger total = new AtomicInteger(0);
	
	private static AtomicBoolean isRunning = new AtomicBoolean(false);
	private static AtomicBoolean isDone = new AtomicBoolean(false);
	
	private static List<IStatusProgress> listeners = new ArrayList<>();
	
	public static synchronized void reset() {
		
		if (isRunning.get() == true)
			isDone.set(true);
		
		Helper.secondSleep(3);
		
		isDone.set(false);
		progress.set(0);
		total.set(0);
	}
	
	public static void addListener(IStatusProgress l) {
		listeners.add(l);
	}
	
	public static Boolean isDone() {
		
		return isDone.get();
	}
	
	public Object call() {
		
		while (isDone.get() == false) {
			
			if (progress.get() == total.get()) {
				
				Helper.secondSleep(2);
				if (progress.get() == total.get()) {
					isDone.set(true);
				}
			}
			
			for (IStatusProgress l : listeners)
				l.updateStatus(progress.get(), total.get());
		}
	
		isRunning.set(false);
		return null;
	}
	
	private static void runIfStopped() {
		
		if (isRunning.get() == true)
			return;
			
		isDone.set(false);
		isRunning.set(true);
		
		ProgressMonitor progMon = new ProgressMonitor();
		execService.submit(progMon);
		
	}
	
	public static void incrementProgress(Integer addtnl) {
		
		progress.addAndGet(addtnl);
		runIfStopped();
	}
	
	public static void incrementTotal(Integer addtnl) {
		
		total.addAndGet(addtnl);
		runIfStopped();
	}
	
	public static Integer getProgress() {
		
		return progress.get();
	}
	
	public static Integer getTotal() {
		
		return total.get();
	}
}
