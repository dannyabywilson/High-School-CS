import java.util.*;

public class Name {

	String firstName;
	String lastName;
	String title;

	public void getFirst() {

		Scanner readInput = new Scanner(System.in);
		System.out.println("Please enter first name: ");
		firstName = readInput.nextLine();

		// readInput.close();
	}

	public void getLast() {
		Scanner readInput = new Scanner(System.in);
		System.out.println("Please enter last name: ");
		lastName = readInput.nextLine();
		// readInput.close();
	}

	public void getTitle() {
		Scanner readInput = new Scanner(System.in);
		System.out.println("Please enter title: ");
		title = readInput.nextLine();
		// readInput.close();
	}

	public void getInitials() {
		System.out.println(firstName.substring(0, 1) + ". " + lastName.substring(0, 1) + ".");
	}

	public String setTitle(String prefix) {

		return prefix;
	}

	public String changeFirst(String first) {

		return first;
	}

	public String changeLast(String last) {

		return last;
	}

}
