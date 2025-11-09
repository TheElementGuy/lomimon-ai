package net.theelementguy.lomimonai.card;

import java.util.List;

public class Card {

	public final String NAME;
	public final int MAX_HP;

	public int hp;

	public List<Action> ACTIONS;

	public Card(String name, int max_hp, List<Action> actions) {

		NAME = name;
		MAX_HP = max_hp;
		hp = max_hp;
		ACTIONS = actions;

	}

}
