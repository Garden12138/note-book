package com.tentcoo.ssm.dao.test;

import static org.junit.Assert.*;

import javax.annotation.Resource;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

import com.tentcoo.ssm.dao.UserDao;
import com.tentcoo.ssm.entity.UserEntity;
@RunWith(SpringJUnit4ClassRunner.class)
@ContextConfiguration(value = { "classpath:config/SpringMVC.xml" ,"classpath:config/SpringDatasource.xml"})
public class UserDaoJUnit {

	@Resource
	private UserDao userDao;
	
	@Test
	public void test() {
		System.out.println("UserDaoJUnit...");
	}
	
	@Test
	public void addUserTest(){
		UserEntity user = new UserEntity();
		user.setUserName("曾佳达");
		user.setPassword("123456");
		userDao.addUser(user);
	}
	
	@Test
	public void findUserByNameTest(){
		String userName = "曾佳达";
		System.out.println(userDao.findUserByName(userName));
	}
	
	@Test
	public void findUserByIdTest(){
		String userId = "8a8b834e60ab5ccc0160ab5ccf820000";
		System.out.println(userDao.findUserById(userId));
	}
	
	@Test
	public void updateUserTest(){
		String userName = "曾佳达";
		UserEntity user = userDao.findUserByName(userName);
		user.setPassword("456789");
		userDao.updateUser(user);
	}

}
