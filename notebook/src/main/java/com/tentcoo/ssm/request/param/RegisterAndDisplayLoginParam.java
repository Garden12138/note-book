package com.tentcoo.ssm.request.param;
/**
 * 注册接口参数
 * @author Garden
 * 2017年12月31日
 */
public class RegisterAndDisplayLoginParam {
	
	private String userName;
	private String password;
	
	public RegisterAndDisplayLoginParam() {
		super();
	}
	public RegisterAndDisplayLoginParam(String userName, String password) {
		super();
		this.userName = userName;
		this.password = password;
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
	
	@Override
	public String toString() {
		return "RegisterParam [userName=" + userName + ", password=" + password + "]";
	}
}
