package com.tech.app;

import java.util.List;

import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.hibernate.exception.ConstraintViolationException;
import org.hibernate.query.Query;

import com.tech.model.Student;

import jakarta.persistence.EntityExistsException;

public class HQLLaunchApp3 {

	public static void main(String[] args) {
		SessionFactory sessionFactory=null;
		Session session=null;
		try {
			sessionFactory=new Configuration().addAnnotatedClass(Student.class).buildSessionFactory();
			session=sessionFactory.openSession();
			
			 Query<Student> query = session.createQuery("FROM Student WHERE scity=:city",Student.class).setParameter("city", "Hyderabad");
			 
			 List<Student> slitList=query.list();
			 for(Student s:slitList) {
				 System.out.println(s);
			 }
			System.out.println("Data retrived succesfully...........");
			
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
