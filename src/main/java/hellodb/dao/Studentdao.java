package hellodb.dao;

import javax.transaction.SystemException;
import javax.transaction.Transaction;

import org.hibernate.Session;

import hellodb.model.Student;
import hellodb.util.HibernateUtil;

public class Studentdao {
    
	public void saveStudent(Student student) {
	    org.hibernate.Transaction transaction = null;
	    try (Session session = HibernateUtil.getSessionFactory().openSession()) {
	          transaction = session.beginTransaction(); // start transaction

	        session.save(student); // save object

	        transaction.commit(); // commit transaction
	        session.close();
	    } catch (Exception e) {
	        if (transaction != null) {
	   
				transaction.rollback();
	        }	
				
	        e.printStackTrace();
	    }
	}
}
