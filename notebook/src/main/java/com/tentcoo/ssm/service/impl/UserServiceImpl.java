package com.tentcoo.ssm.service.impl;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.tentcoo.ssm.dao.AuthDao;
import com.tentcoo.ssm.dao.UserDao;
import com.tentcoo.ssm.entity.AuthEntity;
import com.tentcoo.ssm.entity.UserEntity;
import com.tentcoo.ssm.request.param.RegisterAndDisplayLoginParam;
import com.tentcoo.ssm.request.param.SecretLoginParam;
import com.tentcoo.ssm.service.UserService;
import com.tentcoo.ssm.utils.RandomTokenGenrator;


@Service
public class UserServiceImpl implements UserService{

	@Resource
	private UserDao userDao;
	@Resource
	private AuthDao authDao;
	@Resource
	private RandomTokenGenrator randomTokenGenrator;
	
	@Override
	@Transactional
	public boolean register(RegisterAndDisplayLoginParam param) {
		// TODO Auto-generated method stub
		UserEntity user = userDao.findUserByName(param.getUserName());
		if(null == user){
			user = new UserEntity();
			user.setUserName(param.getUserName());
			user.setPassword(param.getPassword());
			userDao.addUser(user);
			return true;
		}
		return false;
	}

	@Override
	@Transactional
	public Map<Object, Object> displayLogin(RegisterAndDisplayLoginParam param) {
		// TODO Auto-generated method stub
		Map<Object,Object> res = new HashMap<Object,Object>(); 
		/*检验登录信息*/
		UserEntity user = userDao.findUserByName(param.getUserName());
		if(null == user){
			res.put("status", "error");
			res.put("message", "用户不存在qwq");
			return res;
		}
		if(!param.getPassword().equals(user.getPassword())){
			res.put("status", "error");
			res.put("message", "用户密码错误qaq");
			return res;
		}
		/*重置token*/
		/*若未授权*/
		String token = "";
		if(null == user.getAuthId()){    
			AuthEntity auth = new AuthEntity();
			auth.setToken(randomTokenGenrator.doGen(32));           /*token生成器生成*/
			auth.setCreateTime(new Date());
			auth.setUser(user);
			Map<String, String> authorize = authDao.addAuth(auth);
			String authId = authorize.get("authId");
			token = authorize.get("token");
			user.setAuthId(authId);
			userDao.updateUser(user);
			res.put("status", "accept");
			res.put("token", token);
			return res;
		}
		/*若已授权*/
		AuthEntity auth = authDao.findAuthByUserId(user.getUserId());
		if(null == auth){
			res.put("status", "error");
			res.put("message", "授权信息异常,请联系管理员0.0");
			return res;
		}
		auth.setToken(randomTokenGenrator.doGen(32));    /*token生成器生成*/
		auth.setCreateTime(new Date());
		token = authDao.updateAuth(auth);
		res.put("status", "accept");
		res.put("token", token);
		return res;
	}

	@Override
	@Transactional
	public Map<Object, Object> secretLogin(SecretLoginParam param) {
		// TODO Auto-generated method stub
		Map<Object,Object> res = new HashMap<Object,Object>();
		UserEntity user = userDao.findUserByName(param.getUserName());
		if(null == user){
			res.put("status", "error");
			res.put("message", "用户不存在oao");
			return res;
		}
		if(null == user.getAuthId()){
			res.put("status", "error");
			res.put("message", "用户未授权，请使用账号密码登录030");
			return res;
		}
		AuthEntity auth = authDao.findAuthByUserId(user.getUserId());
		if(null == auth){
			res.put("status", "error");
			res.put("message", "授权信息出错，请联系管理员~.~");
			return res;
		}
		if(!param.getToken().equals(auth.getToken())){
			res.put("status", "error");
			res.put("message", "token不正确，请使用账号密码登录qwq");
			return res;
		}
		if(!param.getPassword().equals(user.getPassword())){
			res.put("status", "error");
			res.put("message", "密码错误，登录失败=。=");
			return res;
		}
		res.put("status", "accept");
		return res;
	}

	@Override
	@Transactional
	public Map<Object, Object> logout(String userName) {
		// TODO Auto-generated method stub
		Map<Object,Object> res = new HashMap<Object,Object>();
		UserEntity user = userDao.findUserByName(userName);
		if(null == user){
			res.put("status", "error");
			res.put("message", "退出失败，用户信息失效，请联系管理员qaq");
			return res;
		}
		AuthEntity auth = authDao.findAuthByUserId(user.getUserId());
		if(null == auth){
			res.put("status", "error");
			res.put("message", "退出失败，授权信息失效，请联系管理员pwq");
			return res;
		}
		auth.setToken("");
		authDao.updateAuth(auth);
		res.put("status", "accept");
		return res;
	}
}
