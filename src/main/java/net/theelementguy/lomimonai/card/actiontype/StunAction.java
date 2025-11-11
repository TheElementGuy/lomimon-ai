package net.theelementguy.lomimonai.card.actiontype;

import net.theelementguy.lomimonai.card.Action;
import net.theelementguy.lomimonai.card.Card;
import net.theelementguy.lomimonai.card.IAttackable;

public abstract class StunAction<T extends Card> extends Action<T> {

	public StunAction(String name, int stunDuration) {
		super(name);
		STUN_DURATION = stunDuration;
	}

	public final int STUN_DURATION;

}
