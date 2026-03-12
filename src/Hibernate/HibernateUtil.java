package Hibernate;


import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.boot.Metadata;
import org.hibernate.boot.MetadataSources;
import org.hibernate.boot.registry.StandardServiceRegistry;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;

public class HibernateUtil {
	private static StandardServiceRegistry serviceRegistry = null;
	private static StandardServiceRegistryBuilder builder = null;
	
	private static SessionFactory sessionFactory = null;
	private static Object lock = new Object();
	
	public static Session createSession() {
		synchronized(lock) {
				
	        if (builder == null) {
	        	builder = new StandardServiceRegistryBuilder();
	        	builder.configure("hibernate.cfg.xml");
	        	serviceRegistry = builder.build();
	        }
	        
	        if (sessionFactory == null) {
	        	MetadataSources sources = new MetadataSources(serviceRegistry);
                Metadata metadata = sources.getMetadataBuilder().build();
	        	sessionFactory = metadata.buildSessionFactory();
	        }
		}
		
        return sessionFactory.openSession();
	}
}

