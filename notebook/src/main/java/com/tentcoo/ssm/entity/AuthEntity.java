package com.tentcoo.ssm.entity;

import java.util.Date;

import org.apache.ibatis.type.Alias;

/**
 * 权限实体
 * @author Garden
 * 2017年12月29日
 */
@Alias("AuthEntity")
public class AuthEntity {
	
	private String authId;
	private String token;
	private Date createTime;
	private UserEntity user;
	public AuthEntity() {
		super();
	}
	public AuthEntity(String authId, String token, Date createTime, UserEntity user) {
		super();
		this.authId = authId;
		this.token = token;
		this.createTime = createTime;
		this.user = user;
	}
	public String getAuthId() {
		return authId;
	}
	public void setAuthId(String authId) {
		this.authId = authId;
	}
	public String getToken() {
		return token;
	}
	public void setToken(String token) {
		this.token = token;
	}
	public Date getCreateTime() {
		return createTime;
	}
	public void setCreateTime(Date createTime) {
		this.createTime = createTime;
	}
	public UserEntity getUser() {
		return user;
	}
	public void setUser(UserEntity user) {
		this.user = user;
	}
	@Override
	public String toString() {
		return "AuthEntity [authId=" + authId + ", token=" + token + ", createTime=" + createTime + ", user=" + user
				+ "]";
	}
}
