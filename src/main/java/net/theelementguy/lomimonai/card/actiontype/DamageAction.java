package net.theelementguy.lomimonai.card.actiontype;

import net.theelementguy.lomimonai.card.Action;
import net.theelementguy.lomimonai.card.ActionContext;
import net.theelementguy.lomimonai.card.Card;

public abstract class DamageAction<T extends Card> extends Action<T> {

	public DamageAction(String name) {
		super(name);
	}

	public abstract int getDamage();

	@Override
	public ActionContext use(ActionContext context) {
		context.target.takeDamage(getDamage());
		return context;
	}
}
