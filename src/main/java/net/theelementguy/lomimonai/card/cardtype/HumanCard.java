package net.theelementguy.lomimonai.card.cardtype;

import net.theelementguy.lomimonai.card.*;
import net.theelementguy.lomimonai.card.actiontype.StunAction;
import net.theelementguy.lomimonai.card.actiontype.StunActionAction;
import net.theelementguy.lomimonai.card.actiontype.StunCardAction;
import net.theelementguy.lomimonai.game.CardStatus;
import net.theelementguy.lomimonai.game.ChoiceChooser;

import java.util.HashMap;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class HumanCard extends Card implements IAttackable, IHealthPossessing {

	public final int MAX_HP;

	public int currentHP;

	private int currentStunDuration;

	private HashMap<ActionLike, Integer> actionStunDurations;

	public HumanCard(int id, String name, List<ActionLike> actions, int maxHP) {
		this.MAX_HP = maxHP;
		super(id, name, actions);
	}

	public HitContext takeDamage(int damage) {
		if (currentHP <= damage) {
			currentHP = 0;
			status = CardStatus.DEAD;
			return HitContext.KILLED;
		} else {
			currentHP -= damage;
			return HitContext.DAMAGED;
		}
	}

	@Override
	public int getHealth() {
		return currentHP;
	}

	@Override
	public void heal(int amount) {
		currentHP += amount;
		if (currentHP > MAX_HP) {
			currentHP = MAX_HP;
		}
	}

	public void stun(StunCardAction<? extends Card> stunner) {
		stunner.stun(this);
	}

	@Override
	public void setStunDuration(int duration) {
		currentStunDuration = duration;
	}

	@Override
	public void stunAction(StunActionAction<? extends Card> stunner, ActionLike action) {
		actionStunDurations.replace(action, stunner.STUN_DURATION);
	}

	@Override
	public List<ActionLike> getActions() {
		return ACTIONS;
	}

	@Override
	public void tick() {
		if (currentStunDuration > 0) {
			currentStunDuration--;
			status = CardStatus.STUNNED;
		} else {
			status = CardStatus.WELL;
		}
		for (ActionLike a : actionStunDurations.keySet()) {
			if (actionStunDurations.get(a) > 0) {
				actionStunDurations.replace(a, actionStunDurations.get(a) - 1);
			}
		}
	}

	@Override
	public ActionContext use(ActionContext context) {
		ChoiceChooser<ActionLike> choice = new ChoiceChooser<>();
		return choice.getChoice(ACTIONS.stream().filter(new Predicate<ActionLike>() {
			@Override
			public boolean test(ActionLike action) {
				return actionStunDurations.get(action) == 0;
			}
		}).toList(), context.playerType).use(context);
	}
}
