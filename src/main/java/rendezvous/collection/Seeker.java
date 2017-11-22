package rendezvous.collection;

import java.sql.SQLException;

import rendezvous.Helper;
import rendezvous.entities.Database;
import rendezvous.entities.Thing;
import rendezvous.logging.JLog;

public class Seeker extends Helper {

	public static void seek() {
		
		try {
			
			queryItems();

		} catch (SQLException e) {
			JLog.error(e.getMessage());
			exit(e);
		}
	}
	
	private static void queryItems() throws SQLException {
		
		String query = Helper.P("LB_IPH6_Query");
		
		try {
			
			JLog.info("Runing Query.");
			JLog.info("Fuuuuuuuck");
			rs = Database.query(query);
			JLog.info("Query done");
		}
		catch (SQLException e) {
			
			JLog.info(e.getMessage());
			JLog.error(e.getMessage());
			Helper.exit(e);
		}
		
		while(rNext()) {
			
			String url = "http://192.168.21.43/highres/" + rStr("LineupLabel") + "/" + rStr("DesignLabel") + "/LB-WH-IPH6.jpg";
			Thing thing = new Thing(url);
			Collector.add(thing);
		}
		
		JLog.info("Done Seeking");
		
	}
}
