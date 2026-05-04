package myProjects;

public class Student extends Person {
	
	String major;
	String classRank;
	String studentEmail;
	
	void eat() {
		System.out.println(firstName + " goes to the dining hall and gets a burger to eat.");
	}
	
	void goToClass() {
		System.out.println(firstName + " heads to " + major + " class.");
	}
}
