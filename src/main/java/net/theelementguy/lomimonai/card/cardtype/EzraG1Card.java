package net.theelementguy.lomimonai.card.cardtype;

import net.theelementguy.lomimonai.card.ActionComposition;
import net.theelementguy.lomimonai.card.ActionLike;
import net.theelementguy.lomimonai.card.actiontype.ChooseNextCardAction;
import net.theelementguy.lomimonai.card.actiontype.StraightDamageAction;

import java.util.List;

public class EzraG1Card extends HumanCard {

	public EzraG1Card(int id) {
		super(id, "Ezra", List.of(new ActionComposition("Bossy", new StraightDamageAction<>("Bossy - Damage", 25), new ChooseNextCardAction<>("Bossy - Choose Card"))), 100);
	}

}
