package rendezvous.entities;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.ResultSet;
import java.sql.Statement;

import org.apache.commons.dbcp2.BasicDataSource;
import org.apache.commons.dbcp2.BasicDataSourceFactory;

import rendezvous.Helper;
import rendezvous.logging.JLog;

public class Database {
	
	public static String DefaultDB = "cfxb2b_db";
	
	BasicDataSourceFactory factory = new BasicDataSourceFactory();
	
	private static BasicDataSource localDataSource = new BasicDataSource();
	private static BasicDataSource liveDataSource = new BasicDataSource();
	private static BasicDataSource readerDataSource = new BasicDataSource();
	
	private static Connection readerConnection = null;
	
	static {
		
		JLog.info("Setting up Database static");
		readerDataSource.setUrl("jdbc:mysql://192.168.20.155/" + DefaultDB);
		// readerDataSource.setUrl("jdbc:mysql://210.4.99.198/" + DefaultDB);
		readerDataSource.setUsername("elcell");
		readerDataSource.setPassword("elcell123$%^"); 
		JLog.info("Setting up Database static DONE");
	}
	
	private static Connection connectReader() throws SQLException {
		
		JLog.info("Connecting to Database");
		Connection connection = readerDataSource.getConnection();
		int trials = 0;
		
		while (!connection.isValid(5)) {
			
			trials++;
			
			JLog.info("Cannot connect to database. Retrying (" + trials + ")");
			Helper.secondSleep(1000);
			
			connection.close();
			connection = readerDataSource.getConnection();
		}
		
		JLog.info("Connection successfull");
		return connection;
	}
	
	public static void write(String query) throws SQLException {

		if (readerConnection == null) {
			readerConnection = connectReader();
		}
		else {
			
			if (!readerConnection.isValid(5)) {
				readerConnection.close();
				readerConnection = connectReader();
			}
		}

		ResultSet rs = null;
		
		try {
			
			Statement st = readerConnection.createStatement();
			st.executeUpdate(query);
			st.close();
		}
		catch (SQLException e) {
			
			if (e.getMessage().contains("Communications link failure") ||
					e.getMessage().contains("Connection is null")) {
				
				JLog.info("Retrying DB connection");
				
				readerConnection.close();
				readerConnection = Database.connectReader();
				
				JLog.debug("DB reconnected");

				Statement st = readerConnection.createStatement();
				st.executeUpdate(query);
				st.close();
			}
			
			throw e;
		}
		
	}
	
	public static ResultSet query(String query) throws SQLException {

		JLog.info("Fuuuuuuuck");
		JLog.info("Connection Test");
		
		if (readerConnection == null) {
			
			JLog.info("Connection Test 1");
			readerConnection = connectReader();
		}
		else {
			
			JLog.info("Connection Test 2");
			
			if (!readerConnection.isValid(5)) {
				readerConnection.close();
				readerConnection = connectReader();
			}
		}

		ResultSet rs = null;
		
		try {
			
			JLog.info("Executing Query");
			Statement st = readerConnection.createStatement();
			rs = st.executeQuery(query);
			JLog.info("Query Executed");
	        return rs;
		}
		catch (SQLException e) {
			
			if (e.getMessage().contains("Communications link failure") ||
					e.getMessage().contains("Connection is null")) {
				
				JLog.info("Retrying DB connection");
				
				readerConnection.close();
				readerConnection = Database.connectReader();
				
				JLog.info("DB reconnected");

				Statement st = readerConnection.createStatement();
				rs = st.executeQuery(query);
				return rs;
			}
			
			throw e;
		}
	}

}
