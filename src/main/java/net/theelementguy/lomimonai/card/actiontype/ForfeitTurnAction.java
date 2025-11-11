package net.theelementguy.lomimonai.card.actiontype;

import net.theelementguy.lomimonai.card.Action;
import net.theelementguy.lomimonai.card.ActionContext;
import net.theelementguy.lomimonai.card.Card;

public class ForfeitTurnAction<T extends Card> extends Action<T> {

	public ForfeitTurnAction(String name) {
		super(name);
	}

	@Override
	public ActionContext use(ActionContext context) {
		context.game.skipNextTurnOf(context.turn);
		return context;
	}
}
