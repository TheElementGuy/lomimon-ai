package net.theelementguy.lomimonai.card.actiontype;

import net.theelementguy.lomimonai.card.Action;
import net.theelementguy.lomimonai.card.ActionContext;
import net.theelementguy.lomimonai.card.Card;
import net.theelementguy.lomimonai.card.IHealthPossessing;
import net.theelementguy.lomimonai.card.cardtype.HumanCard;

public class HealAction<T extends HumanCard> extends Action<T> {

	public final int HEAL_AMOUNT;

	public HealAction(String name, int healAmount) {
		super(name);
		HEAL_AMOUNT = healAmount;
	}

	@Override
	public ActionContext use(ActionContext context) {
		IHealthPossessing healer = (IHealthPossessing) context.user;
		healer.heal(HEAL_AMOUNT);
		return context;
	}
}
