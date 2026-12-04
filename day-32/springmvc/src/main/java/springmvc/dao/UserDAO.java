package springmvc.dao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.orm.hibernate5.HibernateTemplate;
import org.springframework.stereotype.Repository;
import springmvc.entities.*;
@Repository
public class UserDAO {
	private HibernateTemplate hibernateTemplate;
	
	
	public HibernateTemplate getHibernateTemplate() {
		return hibernateTemplate;
	}
	@Autowired
	
	public void setHibernateTemplate(HibernateTemplate hibernateTemplate) {
		this.hibernateTemplate = hibernateTemplate;
		System.out.println(hibernateTemplate);
	}
	public UserDAO()
	{
		System.out.println("User DAO Constructor called");
		System.out.println("HibernateTemplate: " + hibernateTemplate);
	}
	public int add(User user)
	{
	    System.out.println("Inside add method");
	    System.out.println(hibernateTemplate);

		int result=(int)hibernateTemplate.save(user);
		return result;
		
		
	}
	
	
	

}
