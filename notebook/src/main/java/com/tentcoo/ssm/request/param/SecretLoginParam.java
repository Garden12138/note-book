package com.tentcoo.ssm.request.param;
/**
 * 隐示登录接口参数
 * @author Garden
 * 2018年1月1日
 */
public class SecretLoginParam {
	
	private String userName;
	private String password;
	private String token;
	
	public SecretLoginParam() {
		super();
	}
	public SecretLoginParam(String userName, String password, String token) {
		super();
		this.userName = userName;
		this.password = password;
		this.token = token;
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
	public String getToken() {
		return token;
	}
	public void setToken(String token) {
		this.token = token;
	}
	
	@Override
	public String toString() {
		return "SecretLoginParam [userName=" + userName + ", password=" + password + ", token=" + token + "]";
	}
}
