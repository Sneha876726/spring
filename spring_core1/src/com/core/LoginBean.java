package com.core;

public class LoginBean {
private String username;
private String userpwd;

public LoginBean() {
	super();
	// TODO Auto-generated constructor stub
}

public String getUsername() {
	return username;
}
public void setUsername(String username) {
	this.username = username;
}
public String getUserpwd() {
	return userpwd;
}
public void setUserpwd(String userpwd) {
	this.userpwd = userpwd;
}
@Override
public String toString() {
	return "LoginBean [username=" + username + ", userpwd=" + userpwd + "]";
}

}
