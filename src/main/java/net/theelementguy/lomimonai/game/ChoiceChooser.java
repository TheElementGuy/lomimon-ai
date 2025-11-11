package net.theelementguy.lomimonai.game;

import java.util.List;
import java.util.Scanner;

public class ChoiceChooser<T extends IClassNameStringable> {

	public ChoiceChooser() {

	}

	public T getChoice(List<T> options, PlayerType type) {
		if (type == PlayerType.HUMAN) {
			System.out.println("Please choose a: " + options.getFirst().humanizedClassName());
			int i = 0;
			for (T t : options) {
				System.out.println("[" + i + "] " + t.toString());
				i++;
			}
			System.out.println("Type in the number of your choice.");
			Scanner scanner = new Scanner(System.in);
			String choiceAttempt = scanner.next();
			while (!isNumeric(choiceAttempt)) {
				System.out.println("Not a number...");
				choiceAttempt = scanner.next();
			}
			int choice = Integer.parseInt(choiceAttempt);
			while (choice < 0 || choice >= options.size()) {
				while (!isNumeric(choiceAttempt)) {
					System.out.println("Not a number...");
					choiceAttempt = scanner.next();
				}
				choice = Integer.parseInt(choiceAttempt);
			}
			return options.get(choice);
		} else {
			//TODO: implement
			return options.getFirst();
		}
	}

	private boolean isNumeric(String possibleNumber) {
		return possibleNumber.matches("^[+-]?\\d+$");
	}

}
