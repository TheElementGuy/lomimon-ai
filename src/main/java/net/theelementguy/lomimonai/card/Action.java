package net.theelementguy.lomimonai.card;

import net.theelementguy.lomimonai.game.IClassNameStringable;

public abstract class Action<T extends Card> implements IClassNameStringable, ActionLike {

	public String NAME;

	public abstract ActionContext use(ActionContext context);

	public Action(String name) {
		NAME = name;
	}

	@Override
	public String humanizedClassName() {
		return "action";
	}

	@Override
	public String toString() {
		return NAME;
	}

	@Override
	public String getName() {
		return NAME;
	}
}
