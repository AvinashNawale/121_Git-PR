package com.tka.config;




import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.tka.entity.Employee;


public class Hibernate_Config {
	
	public static SessionFactory getsessionfactory() {
		
		Configuration cfg = new Configuration();
		
		cfg.configure();
		cfg.addAnnotatedClass(Employee.class);
		
		SessionFactory sf = cfg.buildSessionFactory();
		
		
		
		return sf;
		
		
		
	}

}
