package com.tentcoo.ssm.entity;

import org.apache.ibatis.type.Alias;

/**
 * 用户实体
 * @author Garden
 * 2017年12月29日
 */
@Alias("UserEntity")
public class UserEntity {
	
	private String userId;
	private String userName;
	private String password;
	private String authId;
	public UserEntity() {
		super();
	}
	public UserEntity(String userId, String userName, String password, String authId) {
		super();
		this.userId = userId;
		this.userName = userName;
		this.password = password;
		this.authId = authId;
	}
	public String getUserId() {
		return userId;
	}
	public void setUserId(String userId) {
		this.userId = userId;
	}
	public String getUserName() {
		return userName;
	}
	public void setUserName(String userName) {
		this.userName = userName;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public String getAuthId() {
		return authId;
	}
	public void setAuthId(String authId) {
		this.authId = authId;
	}
	@Override
	public String toString() {
		return "UserEntity [userId=" + userId + ", userName=" + userName + ", password=" + password + ", authId="
				+ authId + "]";
	}
}
