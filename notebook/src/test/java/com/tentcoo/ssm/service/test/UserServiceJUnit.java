package com.tentcoo.ssm.service.test;

import static org.junit.Assert.*;

import javax.annotation.Resource;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

import com.tentcoo.ssm.request.param.RegisterAndDisplayLoginParam;
import com.tentcoo.ssm.request.param.SecretLoginParam;
import com.tentcoo.ssm.service.UserService;
@RunWith(SpringJUnit4ClassRunner.class)
@ContextConfiguration(value = { "classpath:config/SpringMVC.xml" ,"classpath:config/SpringDatasource.xml"})
public class UserServiceJUnit {
	
	@Resource
	private UserService userService;

	@Test
	public void test() {
		System.out.println("UserServiceJUnit...");
	}
	
	@Test
	public void registerTest(){
		RegisterAndDisplayLoginParam param = new RegisterAndDisplayLoginParam("曾佳","123456");
		System.out.println(userService.register(param));
	}
	
	@Test
	public void displayLoginTest(){
		RegisterAndDisplayLoginParam param = new RegisterAndDisplayLoginParam("曾佳","123456");
		System.out.println(userService.displayLogin(param));
	}
	
	@Test
	public void secretLoginTest(){
		SecretLoginParam param = new SecretLoginParam();
		param.setUserName("曾佳达");
		param.setPassword("456789");
		param.setToken("token456");
		System.out.println(userService.secretLogin(param));
	}
	
	@Test
	public void logoutTest(){
		System.out.println(userService.logout("曾佳达"));
	}
}
