package net.theelementguy.lomimonai.card.actiontype;

import net.theelementguy.lomimonai.card.ActionContext;
import net.theelementguy.lomimonai.card.Card;

public abstract class DamageWithBonusAction<T extends Card> extends DamageAction<T> {

	public int BASE_DAMAGE;
	public int BONUS_DAMAGE;

	public abstract boolean useBonus();

	public DamageWithBonusAction(String name, int baseDamage, int bonusDamage) {
		BASE_DAMAGE = baseDamage;
		BONUS_DAMAGE = bonusDamage;
		super(name);
	}

	@Override
	public int getDamage() {
		return (useBonus()) ? BASE_DAMAGE + BONUS_DAMAGE : BASE_DAMAGE;
	}
}
