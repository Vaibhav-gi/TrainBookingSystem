package com.pack1;

import java.io.Serializable;

public class UserBean implements Serializable 
{
	public String u_name, u_pass;
	
	public UserBean() {}

	public String getU_name() {
		return u_name;
	}

	public void setU_name(String u_name) {
		this.u_name = u_name;
	}

	public String getU_pass() {
		return u_pass;
	}

	public void setU_pass(String u_pass) {
		this.u_pass = u_pass;
	}
	
	
}
