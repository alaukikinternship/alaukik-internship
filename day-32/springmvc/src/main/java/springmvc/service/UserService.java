package springmvc.service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import springmvc.dao.*;
import springmvc.entities.*;
@Service
public class UserService {
	@Autowired
	private UserDAO userDAO;
	@Transactional
	public int add(User user)
	{
		
		int result=userDAO.add(user);
		return result;
	}

}
