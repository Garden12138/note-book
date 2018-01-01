package com.tentcoo.ssm.service;

import java.util.Map;

import com.tentcoo.ssm.request.param.RegisterAndDisplayLoginParam;
import com.tentcoo.ssm.request.param.SecretLoginParam;

/**
 * 用户服务层接口
 * @author Garden
 * 2017年12月31日
 */
public interface UserService {

	/**
	 * 用户注册服务
	 * @param param
	 * @return
	 */
	public boolean register(RegisterAndDisplayLoginParam param);
	
	/**
	 * 显示登录服务
	 * @param param
	 * @return
	 */
	public Map<Object,Object> displayLogin(RegisterAndDisplayLoginParam param);
	
	/**
	 * 隐示登录服务
	 * @param param
	 * @return
	 */
	public Map<Object,Object> secretLogin(SecretLoginParam param);
	
	/**
	 * 登出服务
	 * @param userName
	 * @return
	 */
	public Map<Object,Object> logout(String userName);
	
}
