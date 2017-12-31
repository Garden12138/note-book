package com.tentcoo.ssm.dao;

import java.util.Map;

import com.tentcoo.ssm.entity.AuthEntity;

/**
 * 权限表数据操作层接口
 * @author Garden
 * 2017年12月31日
 */
public interface AuthDao {
	
	public Map<String,String> addAuth(AuthEntity auth);
	public AuthEntity findAuthByUserId(String userId);
	public String updateAuth(AuthEntity auth);
}
