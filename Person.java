package myProjects;

import java.util.Scanner;

public class Person {
	static Scanner userinput = new Scanner(System.in);

	String firstName;
	String lastName;
	String gender;
	int age;
	double weight;
	double height;
	String ethnicGroup;
	String religion;

	void sayGreeting() {
		System.out.println("Hello, my name is " + firstName + " " + lastName + ".");
	}

	void sayPrayer() {
		System.out.println(firstName + " bows their head and says a prayer.");
	}

	void takeNap() {
		System.out.println(firstName + " lays on their bed and takes a nap.");
	}

	void getName() {
		System.out.println(firstName + " " + lastName);
	}

	void changeReligion() {
		System.out.print("Enter new religion: ");
		religion = userinput.nextLine();
		System.out.println("Religion updated to: " + religion);
	}
	
	void goToClass() {
		System.out.println(firstName + " heads to class.");
	}
}
