package net.theelementguy.lomimonai.card.actiontype;

import net.theelementguy.lomimonai.card.Card;
import net.theelementguy.lomimonai.card.IHealthPossessing;
import net.theelementguy.lomimonai.card.cardtype.HumanCard;

public class DamageWithBonusHealthCheckAction<T extends HumanCard> extends DamageWithBonusAction<T> {

	public int HEALTH_CUTOFF;
	public T CARD;

	public DamageWithBonusHealthCheckAction(String name, int base, int bonus, int healthCutoff, T card) {
		HEALTH_CUTOFF = healthCutoff;
		CARD = card;
		super(name, base, bonus);
	}

	@Override
	public boolean useBonus() {
		return CARD.getHealth() < HEALTH_CUTOFF;
	}
}
