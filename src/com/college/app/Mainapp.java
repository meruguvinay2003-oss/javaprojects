package com.college.app;
import java.util.Scanner;
import com.college.model.Person;
import com.college.model.Student;
import com.college.model.Course;
import com.college.service.Studentservice;
public class Mainapp {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
             System.out.println("Enter Student name ");
             String name=sc.next();
             System.out.println("Enter Age");
             int age=sc.nextInt();
             System.out.println("Enter Contact number ");
             long num=sc.nextLong();
             System.out.println("Enter Student id");
             int studentid=sc.nextInt();
             System.out.println("Enter Department name ");
             String department=sc.next();
             System.out.println("Enter Course name ");
             String coursename=sc.next();
             System.out.println("Enter  Course Fee ");
             double fee=sc.nextDouble();
             Student std=new Student(studentid,department,coursename);
             std.setname(name);
             std.setage(age);
             std.setnum(num);
             
             Studentservice ser=new Studentservice();
             double finalfee=ser.claculatediscountedfee(fee,department);
             double discount=fee-finalfee;
             System.out.println("------Student Details------");
             std.Displaystudentdetails();
             System.out.println("original fee "+fee);
             System.out.println("Discount applied "+discount);
             System.out.println("final payable fee "+finalfee);
             sc.close();
	}

}
