package APIService;


import java.nio.file.Files;
import java.nio.file.Paths;
import java.security.KeyFactory;
import java.security.PrivateKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Enumeration;

import javax.naming.InitialContext;
import javax.naming.NamingException;
import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;
import javax.sql.DataSource;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.core.LoggerContext;
import org.apache.logging.log4j.core.config.Configuration;
import org.apache.logging.log4j.core.config.ConfigurationSource;
import org.apache.logging.log4j.core.config.properties.PropertiesConfigurationFactory;

import CleanUp.OkHttpManager;
import CleanUp.ThreadPoolManager;
import Config.Config;
import Database.connection;
import Helper.Helper;
import okhttp3.OkHttpClient;

public class ContextListener implements ServletContextListener {

	public static Logger logger = null;
	//public static ConfigProperties config = null;
	  private OkHttpClient client;

	public static PrivateKey privateKey = null;
	public static RSAPublicKey publicKey = null;
	
	public static boolean isInitialized = false;

	
	public ContextListener() {
		if (logger == null) {
			ConfigurationSource source = ConfigurationSource.fromResource("log4j2.properties", this.getClass().getClassLoader());
			LoggerContext context = (LoggerContext) LogManager.getContext(false);
			Configuration config = PropertiesConfigurationFactory.getInstance().getConfiguration(context, source);
			context.setConfiguration(config);
			
			logger = LogManager.getLogger(ContextListener.class);
		}
		
		Config config = Config.getInstance();
		
		if (config.validate() == false) {
			logger.fatal("Unable to load config");
		}
		
		
		
		/*
		if (config == null) {
			logger.info("Initializing configurations");
			config = new ConfigProperties("CONFIG.cfg");
			if (config.loadConfig() == false) {
				logger.fatal("Unable to load config file");
			}
		}
		*/
		if (publicKey == null) {
			logger.info("Loading public key..");
			try {
				this.loadPublicKey();
			} catch (Exception e) {
				logger.fatal("Unable to load key pair - {}", Helper.getCompleteException(e));
			}
		}
	}
	
	@Override
	public void contextInitialized(ServletContextEvent event) {
		logger.info("Context initialized");

		isInitialized = true;	
	}
	
	@Override
	public void contextDestroyed(ServletContextEvent event) {
		logger.info("Context destroyed");
		isInitialized = false;
		
		Enumeration<Driver> drivers = DriverManager.getDrivers();
        while (drivers.hasMoreElements()) {
            try {
                DriverManager.deregisterDriver(drivers.nextElement());
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        logger.info("All JDBC drivers deregistered.");
        
        try {
            InitialContext ctx = new InitialContext();
            
            ctx.unbind("java:comp/env/jdbc/rfid_lima"); // Unbind JNDI resource
          //  DataSource ds = (DataSource) ctx.lookup("java:comp/env/jdbc/rfid_lima");
            System.out.println("DEREGISTER DATASOURCE");
            /*
            if (ds instanceof org.apache.tomcat.jdbc.pool.DataSource) {
                ((org.apache.tomcat.jdbc.pool.DataSource) ds).close();
                
              
            }
			*/
            ctx.close();
        } catch (NamingException e) {
            e.printStackTrace();
        }
        


        
        OkHttpManager.shutdown(); // Shutdown OkHttp on application stop
        System.out.println("OkHttp client - shutdown successfully.");
        
        ThreadPoolManager.shutdown();
        System.out.println("THREAD POOL - shutdown successfully.");
      
        System.out.println("==============================");
	}

	private void loadPublicKey() throws Exception {
		byte[] privateKeyContent = Files.readAllBytes(Paths.get(this.getClass().getClassLoader().getResource("private_key.der").toURI()));
        byte[] publicKeyContent = Files.readAllBytes(Paths.get(this.getClass().getClassLoader().getResource("public_key.der").toURI()));

        //privateKeyContent = privateKeyContent.replaceAll("\\n", "").replace("-----BEGIN RSA PRIVATE KEY-----", "").replace("-----END RSA PRIVATE KEY-----", "");
        //publicKeyContent = publicKeyContent.replaceAll("\\n", "").replace("-----BEGIN PUBLIC KEY-----", "").replace("-----END PUBLIC KEY-----", "");;

        KeyFactory kf = KeyFactory.getInstance("RSA");


        PKCS8EncodedKeySpec keySpecPKCS8 = new PKCS8EncodedKeySpec(privateKeyContent);
        PrivateKey privKey = kf.generatePrivate(keySpecPKCS8);
        
        X509EncodedKeySpec keySpecX509 = new X509EncodedKeySpec(publicKeyContent);
        RSAPublicKey pubKey = (RSAPublicKey) kf.generatePublic(keySpecX509);
        
        privateKey = privKey;
        publicKey = pubKey;
	}
}

