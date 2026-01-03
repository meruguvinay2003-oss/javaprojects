package com.college.model;

public class Person {
      private String name;
      private int age;
      private long num;
      // to break down complex projects into manageable accountable, and 
     // trackable units of work
      public Person() {
    	  
      }
      
      public Person(String name, int age, long num) {
    	  this.name=name;
    	  this.age=age;
    	  this.num=num;
      }

	public String getname() {
		return name;
	}

	public void setname(String name) {
		this.name = name;
	}

	public int getage() {
		return age;
	}

	public void setage(int age) {
		this.age = age;
	}

	public long getnum() {
		return num;
	}

	public void setnum(long num) {
		this.num = num;
	}
      
    //feilds must be private for data hiding,
	//control over data
	//flexibility and maintainability
	//real world object desgin
	
	//getters and setters provide controlled access to private feilds

}
