package com.college.model;
 
public class Student extends Person {
       private int studentid;
       private String department;
       private String coursename;
       
       public Student() { 
    	   
       }
       public Student(int studentid, String department, String coursename) {
    	   this.studentid=studentid;
    	   this.department=department;
    	   this.coursename=coursename;
       }
       //GETTERS
       public int getstudentid() {
    	   return studentid;
       }
       public String getdepartment() {
    	   return department;
       }
       public String getcoursename() {
    	   return coursename;
       }
                   //SETTERS
	public void setstudentid(int studentid) {
		this.studentid = studentid;
	}
	public void setdepartment(String department) {
		this.department = department;
	}
	public void setcoursename(String coursename) {
		this.coursename = coursename;
	}
       public void Displaystudentdetails() {
    	   System.out.println("Sudent name : "+getname());
    	   System.out.println("Sudent Age : "+getage());
    	   System.out.println("Sudent Number : "+getnum());
    	   System.out.println("Sudent ID : "+getstudentid());
    	   System.out.println("Sudent Department : "+getdepartment());
    	   System.out.println("Sudent Course : "+getcoursename());
    	   
       }
       //by using "extends" can inherit from parent class properties to child class
}
