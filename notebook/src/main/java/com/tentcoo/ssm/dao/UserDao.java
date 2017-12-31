package com.tentcoo.ssm.dao;

import com.tentcoo.ssm.entity.UserEntity;

/**
 * 用户表数据操作层接口
 * @author Garden
 * 2017年12月31日
 */
public interface UserDao {
	
	public void addUser(UserEntity user);
	public UserEntity findUserByName(String userName);
	public UserEntity findUserById(String userId);
	public void updateUser(UserEntity user);
}
