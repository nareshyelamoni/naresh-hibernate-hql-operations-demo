package com.tech.app;


import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.exception.ConstraintViolationException;


import com.tech.model.Student;

import jakarta.persistence.EntityExistsException;

public class HQLDeleteOperationApp {

	public static void main(String[] args) {
		SessionFactory sessionFactory=null;
		Session session=null;
		Transaction transaction=null;
		int count=0;
		boolean flag=false;
		try {
			sessionFactory=new Configuration().addAnnotatedClass(Student.class).buildSessionFactory();
			session=sessionFactory.openSession();
			transaction=session.beginTransaction();
			count=session.createMutationQuery("DELETE FROM Student WHERE sid=:id").setParameter("id",2).executeUpdate();
			transaction.commit();
			flag=true;
		}catch (EntityExistsException e) {
			System.out.println("Entity already exists: "+e.getMessage());
		}catch (ConstraintViolationException e) {
			System.out.println("Constraint violation: "+e.getMessage());
		}catch (HibernateException e) {
			System.out.println("Hibernate Exception: "+e.getMessage());
		}catch (Exception e) {
			System.out.println("Unexpected exception: "+e.getMessage());
		}finally {
			if(!flag) {
				if(transaction!=null) {
					transaction.rollback();
					System.out.println("Transaction rolled back");
				}
			}
			if(count<=0) {
				System.out.println("record is not delete");
			}else {
				System.out.println("record deleted succesfully ");
			}
			if(session!=null) {
				session.close();
			}
			if(sessionFactory!=null) {
				sessionFactory.close();
			}
		}


	}

}
