package CleanUp;

import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;
import javax.servlet.annotation.WebListener;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.core.LoggerContext;


import Database.connection;


@WebListener
public class Log4j2CleanupListener implements ServletContextListener {
	
	
    @Override
    public void contextDestroyed(ServletContextEvent sce) {
        LoggerContext context = (LoggerContext) LogManager.getContext(false);
       // DataSource ds = (DataSource) sce.getServletContext().getAttribute("dataSource");
        
       
        Object dataSourceObj = sce.getServletContext().getAttribute("jdbc/mydb");
        if (dataSourceObj instanceof connection) {
        	connection ds = (connection) dataSourceObj;
            //ds.close(); // Properly close the connection pool
            System.out.println("Tomcat JDBC Pool Cleaner stopped successfully.");
        }
        System.out.println("=====================================");
        OkHttpManager.shutdown(); // Shutdown OkHttp on application stop
        System.out.println("OKHTTP stopped successfully.");
        context.stop(); // Properly shuts down Log4j2
        System.out.println("Log4j2 LoggerContext stopped successfully.");
        System.out.println("=====================================");
      
    }
    
   
    @Override
    public void contextInitialized(ServletContextEvent sce) {
        System.out.println("Log4j2 LoggerContext initialized.");
    }
}
