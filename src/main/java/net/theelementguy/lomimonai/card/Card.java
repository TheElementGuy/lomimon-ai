package net.theelementguy.lomimonai.card;

import net.theelementguy.lomimonai.game.ActionStatus;
import net.theelementguy.lomimonai.game.CardStatus;
import net.theelementguy.lomimonai.game.IClassNameStringable;

import java.util.List;
import java.util.Map;

public abstract class Card implements IClassNameStringable {

	public String NAME;

	public List<ActionLike> ACTIONS;
	public Map<Action<? extends Card>, ActionStatus> actionStatus;

	private final int ID;

	public CardStatus status;

	public Card(int id) {
		ID = id;
	}

	public Card(int id, String name, List<ActionLike> actions) {
		ID = id;
		NAME = name;
		ACTIONS = actions;
	}

	public int getID() {
		return ID;
	}

	public abstract void tick();

	public abstract ActionContext use(ActionContext context);

	@Override
	public String toString() {
		return NAME;
	}

	@Override
	public String humanizedClassName() {
		return "card";
	}
}
