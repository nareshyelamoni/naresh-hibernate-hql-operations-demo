package com.tech.app;

import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.hibernate.exception.ConstraintViolationException;
import com.tech.model.Student;

import jakarta.persistence.EntityExistsException;

public class HQLAggregateApp {

	public static void main(String[] args) {
		SessionFactory sessionFactory=null;
		Session session=null;
		try {
			sessionFactory=new Configuration().addAnnotatedClass(Student.class).buildSessionFactory();
			session=sessionFactory.openSession();
			
			Long count= session.createQuery("SELECT COUNT(*) FROM Student",Long.class).uniqueResult();
			 
			
			System.out.println("Total Students : " + count);
			
		}catch (EntityExistsException e) {
			System.out.println("Entity already exists: "+e.getMessage());
		}catch (ConstraintViolationException e) {
			System.out.println("Constraint violation: "+e.getMessage());
		}catch (HibernateException e) {
			System.out.println("Hibernate Exception: "+e.getMessage());
		}catch (Exception e) {
			System.out.println("Unexpected exception: "+e.getMessage());
		}finally {
			if(session!=null) {
				session.close();
			}
			if(sessionFactory!=null) {
				sessionFactory.close();
			}
		}


	}

}
