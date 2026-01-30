package com.institution.student;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class EmployeeAdd {

	@Id
	private int id;
	private String name;
	private String subject;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getSubject() {
		return subject;
	}
	public void setSubject(String subject) {
		this.subject = subject;
	}
	public EmployeeAdd() {
		super();
		// TODO Auto-generated constructor stub
	}
	public EmployeeAdd(int id, String name, String subject) {
		super();
		this.id = id;
		this.name = name;
		this.subject = subject;
	}
	@Override
	public String toString() {
		return "EmployeeAdd [id=" + id + ", name=" + name + ", subject=" + subject + "]";
	}
	
	
	
}
