package net.theelementguy.lomimonai.card;

import net.theelementguy.lomimonai.card.actiontype.StunAction;
import net.theelementguy.lomimonai.card.actiontype.StunActionAction;
import net.theelementguy.lomimonai.card.actiontype.StunCardAction;

import java.util.List;

public interface IAttackable {

	HitContext takeDamage(int damage);

	void stun(StunCardAction<? extends Card> stunner);

	void setStunDuration(int duration);

	void stunAction(StunActionAction<? extends Card> stunner, ActionLike action);

	List<ActionLike> getActions();

}
