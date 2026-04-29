package com.javapractice;

public class PojoClass {
	
	private int id;
	private String Sname;
	private String branch;
	
	public PojoClass() {
	}
	
	public PojoClass (int id, String Sname, String branch) 
	{
		this.id = id;
		this.Sname = Sname;
		this.branch = branch;
		
	}
	public int getId () {
		return id;
		
		
	}
	public void setId(int id) {
		this.id = id;
		
	}
	public String getSname() {
		return Sname;
	}
	public void setSname(String Sname) {
		this.Sname = Sname;
		
	}
	public String getbranch() {
		return branch;
		
	}
	public void setbranch() {
		this.branch = branch;
	}

}
