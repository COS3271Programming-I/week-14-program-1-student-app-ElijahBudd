package myProjects;

public class Student_App {
	
	public static void main (String[] args){
 
		// Gather person information
		Student student = new Student();
		System.out.println("________Person Information________");
		System.out.print("First name: ");
		student.firstName = Person.userinput.nextLine();
		System.out.print("Last name: ");
		student.lastName = Person.userinput.nextLine();
		System.out.print("Gender: ");
		student.gender = Person.userinput.nextLine();
		System.out.print("Age: ");
		student.age = Person.userinput.nextInt();
		System.out.print("Weight (lbs): ");
		student.weight = Person.userinput.nextDouble();
		System.out.print("Height (in): ");
		student.height = Person.userinput.nextDouble();
		Person.userinput.nextLine();
		System.out.print("Ethnic Group: ");
		student.ethnicGroup = Person.userinput.nextLine();
		System.out.print("Religion: ");
		student.religion = Person.userinput.nextLine();
		
		System.out.print("Major: ");
		student.major = Person.userinput.nextLine();
		System.out.print("Class Rank: ");
		student.classRank = Person.userinput.nextLine();
		System.out.print("Student Email: ");
		student.studentEmail = Person.userinput.nextLine();
 
		// Loop through activities
		int choice = -1;
		while (choice != 0) {
			System.out.println("___Actions___");
			System.out.println("1. Say a greeting");
			System.out.println("2. Say a prayer");
			System.out.println("3. Take a nap");
			System.out.println("4. Eat something");
			System.out.println("5. See name");
			System.out.println("6. Change religion");
			System.out.println("7. Go to class");
			System.out.print("Select an activity for your person (type 0 to exit): ");
			
			choice = Person.userinput.nextInt();
			Person.userinput.nextLine(); // flush newline after nextInt()
 
			switch (choice) {
				case 1:
					student.sayGreeting();
					break;
				case 2:
					student.sayPrayer();
					break;
				case 3:
					student.takeNap();
					break;
				case 4:
					student.eat();
					break;
				case 5:
					student.getName();
					break;
				case 6:
					student.changeReligion();
					break;
				case 7:
					student.goToClass();
					break;
				case 0:
					System.out.println("Goodbye!");
					break;
				default:
					System.out.println("Invalid choice. Please enter 0-7.");
			}
		}
	}
}
