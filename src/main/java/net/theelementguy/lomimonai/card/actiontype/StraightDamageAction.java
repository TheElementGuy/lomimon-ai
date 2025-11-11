package net.theelementguy.lomimonai.card.actiontype;

import net.theelementguy.lomimonai.card.Card;

public class StraightDamageAction<T extends Card> extends DamageAction<T> {

	public final int DAMAGE;

	public StraightDamageAction(String name, int damage) {
		super(name);
		DAMAGE = damage;
	}

	@Override
	public int getDamage() {
		return DAMAGE;
	}

}
