package net.theelementguy.lomimonai.card.actiontype;

import net.theelementguy.lomimonai.card.ActionContext;
import net.theelementguy.lomimonai.card.Card;
import net.theelementguy.lomimonai.card.IAttackable;
import net.theelementguy.lomimonai.card.cardtype.HumanCard;

public class StunCardAction<T extends HumanCard> extends StunAction<T> {

	public StunCardAction(String name, int stunDuration) {
		super(name, stunDuration);
	}

	public void stun(IAttackable target) {
		target.setStunDuration(STUN_DURATION);
	}

	public void unstun(IAttackable target) {
		target.setStunDuration(0);
	}

	@Override
	public ActionContext use(ActionContext context) {
		context.target.stun(this);
		return context;
	}
}
