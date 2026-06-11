package one_to_one.util;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class Create_Sessionfactory {
	
	private static SessionFactory sessionFactory=new Configuration().configure().buildSessionFactory();
	
	public static SessionFactory getsessionFactory()
	{
		return sessionFactory;
	}

}
