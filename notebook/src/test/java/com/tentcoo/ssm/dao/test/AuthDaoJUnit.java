package com.tentcoo.ssm.dao.test;

import static org.junit.Assert.*;

import java.util.Date;
import java.util.Map;

import javax.annotation.Resource;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

import com.tentcoo.ssm.dao.AuthDao;
import com.tentcoo.ssm.dao.UserDao;
import com.tentcoo.ssm.entity.AuthEntity;
@RunWith(SpringJUnit4ClassRunner.class)
@ContextConfiguration(value = { "classpath:config/SpringMVC.xml" ,"classpath:config/SpringDatasource.xml"})
public class AuthDaoJUnit {
	
	@Resource
	private UserDao userDao;
	@Resource
	private AuthDao authDao;
	

	@Test
	public void test() {
		System.out.println("AuthDaoJUnit...");
	}
	
	@Test
	public void addAuthTest(){
		AuthEntity auth = new AuthEntity();
		auth.setToken("token123");
		auth.setCreateTime(new Date());
		auth.setUser(userDao.findUserByName("曾佳达"));
		Map<String, String> res = authDao.addAuth(auth);
		System.out.println(res.get("authId")+"  "+res.get("token"));
	}
	
	@Test
	public void findAuthByUserIdTest(){
		String userId = "8a8b834e60ab5ccc0160ab5ccf820000";
		System.out.println(authDao.findAuthByUserId(userId));
	}
	
	@Test
	public void updateAuthTest(){
		String userId = "8a8b834e60ab5ccc0160ab5ccf820000";
		AuthEntity auth = authDao.findAuthByUserId(userId);
		auth.setToken("token456");
		System.out.println(authDao.updateAuth(auth));
	}

}
