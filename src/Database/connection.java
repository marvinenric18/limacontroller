package Database;

/*
import java.sql.*;
import javax.naming.InitialContext;
import javax.naming.NamingException;
import javax.sql.DataSource;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class connection {
    private static final Logger logger = LogManager.getLogger(connection.class);
    private static connection instance;
    private DataSource ds;

    public connection() throws NamingException {
        InitialContext ctx = new InitialContext();
            ds = (DataSource) ctx.lookup("java:comp/env/jdbc/rfid_lima");
            logger.info("JNDI DataSource initialized.");
       
    }

    public static synchronized connection getInstance() throws NamingException {
        if (instance == null) {
            instance = new connection();
        }
        return instance;
    }

    public Connection getConnection() {
        try {
            return ds.getConnection();
        } catch (SQLException e) {
            logger.error("Error getting database connection: " + e.getMessage(), e);
            throw new RuntimeException("Database connection error.");
        }
    }

    public static void closeResources(Connection con, ResultSet rs, Statement st, PreparedStatement pst) {
        try {
            if (rs != null) rs.close();
            if (st != null) st.close();
            if (pst != null) pst.close();
            if (con != null) con.close();
        } catch (SQLException e) {
            logger.error("Error closing resources: " + e.getMessage(), e);
        }
    }
}
*/


import javax.naming.InitialContext;
import javax.naming.NamingException;
import javax.sql.DataSource;
import java.sql.*;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.core.LoggerContext;
import org.apache.logging.log4j.core.config.Configuration;
import org.apache.logging.log4j.core.config.ConfigurationSource;
import org.apache.logging.log4j.core.config.properties.PropertiesConfigurationFactory;

import APIService.ContextListener;
import APIService.data.ResponseModel;

import org.apache.logging.log4j.LogManager;

public class connection {
    private static final Logger logger = LogManager.getLogger(connection.class);
    public static connection instance;
    public Connection con;
    public DataSource ds;
    public ResultSet rss;
    public Statement st;
    public PreparedStatement pst;
    
    public void connect() {
        try {
            InitialContext ctx = new InitialContext();
            ds = (DataSource) ctx.lookup("java:comp/env/jdbc/rfid_lima");
            con = ds.getConnection();
            st = con.createStatement();
            logger.info("Connected to database successfully!");
        } catch (NamingException | SQLException e) {
            logger.error("Database connection error: " + e.getMessage(), e);
        }
    }

    public static synchronized connection getInstance() {
        if (instance == null) {
            instance = new connection();
        }
        return instance;
    }

    public Connection getConnection() {
        return con;
    }

    public void closeResources(ResultSet rs, Statement st, PreparedStatement pst) {
        try {
            if (rs != null) rs.close();
            if (st != null) st.close();
            if (pst != null) pst.close();
        } catch (SQLException e) {
            logger.error("Error closing resources: " + e.getMessage(), e);
        }
    }

    public void close() {
        try {
            if (con != null) {
                con.close();
                logger.info("Database connection closed.");
            }
        } catch (SQLException e) {
            logger.error("Error closing database connection: " + e.getMessage(), e);
        }
    }
}


/*
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import javax.naming.InitialContext;
import javax.naming.NamingException;

import org.apache.logging.log4j.LogManager; //FOR LOG4J LOGGING
import org.apache.logging.log4j.Logger;
import org.apache.tomcat.jdbc.pool.DataSource;


import APIService.data.ResponseModel;



public class connection {
    private static final Logger logger = LogManager.getLogger(connection.class);

    public Connection con = null;
    public Statement st;
    public PreparedStatement pst;
    public ResultSet rss;
    public static DataSource ds;
    private ResponseModel response = new ResponseModel();

    public void connect() {
        try {
            // Look up the DataSource using JNDI
            InitialContext ctx = new InitialContext();
            ds = (DataSource) ctx.lookup("java:comp/env/jdbc/rfid_lima");

            // Get connection from the DataSource
            con = ds.getConnection();
            st = con.createStatement();
            
            logger.info("Connected to the database successfully!");
            response.setStatusConnection("Connected");
            
         
        } catch (NamingException e) {
            logger.error("JNDI lookup failed: " + e.getMessage(), e);
            response.setStatusConnection("JNDI Lookup Failed!");
        } catch (SQLException e) {
            logger.error("Database connection failed: " + e.getMessage(), e);
            response.setStatusConnection("Not Connected!");
        }
    }

    // Method to close connection and free resources
    public void close() {
        try {
            if (rss != null) rss.close();
            if (st != null) st.close();
            if (pst != null) pst.close();
            if (con != null) con.close();
            logger.info("Database resources closed successfully.");
            
            if (ds != null) {
                // Ensure the connection pool is closed
                ds.close();
            }
            
        } catch (SQLException e) {
            logger.error("Error while closing database resources: " + e.getMessage(), e);
        }
    }

    public Connection getConnection() {
        return con;
    }
}
*/

/*
public class connection {
	   public Statement st;
	   public PreparedStatement pst;
	   public Connection con = null;  
	   public ResultSet rss = null;
	   private Logger logger = null;
	   
	   ResponseModel response = new ResponseModel();
	   public void connect() throws NamingException, ClassNotFoundException {
		   try 
	       {	
	       	//Create database connection
				//Create database connection
			   
				if (logger == null) {
					ConfigurationSource source = ConfigurationSource.fromResource("log4j2.properties", this.getClass().getClassLoader());
					LoggerContext context = (LoggerContext) LogManager.getContext(false);
					Configuration config = PropertiesConfigurationFactory.getInstance().getConfiguration(context, source);
					context.setConfiguration(config);
					
					logger = LogManager.getLogger(ContextListener.class);
				}
				
				
			    //Class.forName("org.postgresql.Driver");    //Registering the Driver
			 Class.forName("com.mysql.cj.jdbc.Driver");    //Registering the Driver  
			//  Class.forName("org.mariadb.jdbc.Driver");    //Registering the Driver 
			// con = DriverManager.getConnection("jdbc:postgresql://localhost:5432/appvno?useUnicode=true&useJDBCCompliantTimezoneShift=true&useLegacyDatetimeCode=false&serverTimezone=UTC","postgres","4332wurx"); //Getting Connection
			   
			con = DriverManager.getConnection("jdbc:mysql://10.8.0.11:3306/rfid_lima?useUnicode=true&useJDBCCompliantTimezoneShift=true&useLegacyDatetimeCode=false&serverTimezone=UTC","root","4332wurx"); //Getting Connection

			//con = DriverManager.getConnection("jdbc:mariadb://localhost:3306/rfid_lima","root","4332wurx"); //Getting Connection
			
			 // con = DriverManager.getConnection("jdbc:mysql://localhost:3306/lima?useUnicode=true&useJDBCCompliantTimezoneShift=true&useLegacyDatetimeCode=false&serverTimezone=UTC","root","4332wurx"); //Getting Connection
			  
				//InitialContext ctx = new InitialContext();
				//DataSource ds = (DataSource) ctx.lookup("java:comp/env/jdbc/rfid_lima");
				//Connection con = ds.getConnection();
				
			
			 st = con.createStatement(); //Creating the statement
	           this.logger.info("=====================================");
	           this.logger.info("Connected to the database");
	           this.logger.info("=====================================");
	           
	           //st = con.createStatement(); //Creating the statement
	           //this.logger.info("Connected to the database");
	          // System.out.println("Connected!");    //Tells if you are connected to the Database
	          //Rider rider = new Rider();
	          // RiderResponse response = new RiderResponse();
	           response.setStatusConnection("Connected");
	     	
	       }
		  catch (SQLException e) 
	       {
			  this.logger.error("Not Connected");
			response.setStatusConnection("Not Connected!");
			 // RiderResponse response = new RiderResponse();
	        // response.setStatusMessage("not connected!" + e.getMessage() );
	         
	       }
	}
	
}
*/



