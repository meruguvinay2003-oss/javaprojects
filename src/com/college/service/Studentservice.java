package com.college.service;

public class Studentservice {
    public double claculatediscountedfee(double fee, String department) {
    	if(department.equals("IT")) {
    		return fee-(fee*0.10);
    	} 
    	return fee;
    }
}
