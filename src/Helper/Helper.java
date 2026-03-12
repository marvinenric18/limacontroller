package Helper;


import javax.persistence.NoResultException;
import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Predicate;
import javax.persistence.criteria.Root;

import Hibernate.HibernateUtil;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hibernate.Session;
import org.hibernate.query.Query;

import Database.data.AuthUser;

public class Helper {
	private static Helper instance = null;
	
	private Logger logger = null;
	
	private Helper() {
		this.logger = LogManager.getLogger(Helper.class);
		
		this.logger.info("Module Created");
	}
	
	public static Helper getInstance() {
		if (instance == null) {
			instance = new Helper();
		}
		
		return instance;
	}
	/*
	public AuthUser getAuthUser(String username) {
		Session session = HibernateUtil.createSession();

		CriteriaBuilder cb = session.getCriteriaBuilder();
		CriteriaQuery<AuthUser> cr = cb.createQuery(AuthUser.class);
		Root<AuthUser> root = cr.from(AuthUser.class);
		
		Predicate[] predicates = new Predicate[1];
		predicates[0] = cb.equal(root.get("username"), username);
		
		cr.select(root).where(predicates);
		
		Query<AuthUser> query = session.createQuery(cr);
		try {
			AuthUser authUser = query.getSingleResult();
			return authUser;
		} catch (NoResultException ex) {
			this.logger.debug("Record not found");
			return null;
		} catch (Exception ex) {
			this.logger.error(Helper.getCompleteException(ex));
			return null;
		} finally {
			session.close();
		}
	}
	*/
	
	public static String getCompleteException(Throwable ex) {
		StringBuilder tStrException = new StringBuilder();
		tStrException.append(ex.toString());
		tStrException.append("\r\n");
		
		for (java.lang.StackTraceElement tStackTraceElement : ex.getStackTrace()) {
			tStrException.append(tStackTraceElement.toString());
			tStrException.append("\r\n");
		}
		
		return tStrException.toString();
	}
}
