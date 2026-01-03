package com.college.model;

public class Course {
         private int coursecode;
         private String coursetitle;
         private double coursefee;
         
         public Course(int coursecode, String coursetitle, double coursefee) {
        	   this.coursecode=coursecode;
        	   this.coursetitle=coursetitle;
        	   this.coursefee=coursefee;
         }

		public int getcoursecode() {
			return coursecode;
		}

		public void setcoursecode(int coursecode) {
			this.coursecode = coursecode;
		}

		public String getcoursetitle() {
			return coursetitle;
		}

		public void setcoursetitle(String coursetitle) {
			this.coursetitle = coursetitle;
		}

		public double getcoursefee() {
			return coursefee;
		}

		public void setcoursefee(double coursefee) {
			this.coursefee = coursefee;
		}
                
}
