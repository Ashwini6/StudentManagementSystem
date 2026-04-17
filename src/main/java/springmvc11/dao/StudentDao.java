package springmvc11.dao;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import javax.persistence.Query;

import springmvc11.dto.Student;

public class StudentDao {
	EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev1");
	EntityManager em = emf.createEntityManager();
	EntityTransaction et = em.getTransaction();
	
	
	public void insert(Student student) {
		et.begin();
		em.persist(student);
		et.commit();
	}
	
	//for fetching id
	public Student fetchById(long id) {
		Student student = em.find(Student.class, id);
		return student;	
	}
	 
	
	//for delete id
	public  String deleteById(long id) {
		Student student = em.find(Student.class, id);
		
		if(student==null) {
			return "no found data";
		}
		else {
			et.begin();
			em.remove(student);
			et.commit();
			return "data is deleted";
		}
	}
	
	
	public List<Student> fetchAll()
	{
		Query q = em.createQuery("select a from Student a");
		List<Student> list = q.getResultList();
		if(list.isEmpty())
		{
		return null;	
		}
		else {
			return list;
		}
	}
	
	
	public String deleteAll()
	{
		Query q = em.createQuery("select a from Student a");
		List<Student> list = q.getResultList();
		
		if(!list.isEmpty())
		{
			et.begin();
			for (Student s : list) {
				em.remove(s);
			}
			
			et.commit();
			return "data deleted";
		}
		else {
			return "no data";
		}
	}
	
	public void edit(Student student) {
		et.begin();
		em.merge(student);
		et.commit();
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}




