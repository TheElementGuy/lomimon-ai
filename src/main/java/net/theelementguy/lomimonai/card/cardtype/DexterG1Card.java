package net.theelementguy.lomimonai.card.cardtype;

import net.theelementguy.lomimonai.card.Action;
import net.theelementguy.lomimonai.card.ActionComposition;
import net.theelementguy.lomimonai.card.Card;
import net.theelementguy.lomimonai.card.actiontype.ForfeitTurnAction;
import net.theelementguy.lomimonai.card.actiontype.HealAction;
import net.theelementguy.lomimonai.card.actiontype.MimicAction;

import java.util.List;

public class DexterG1Card extends HumanCard {

	public DexterG1Card(int id) {
		super(id, "Dexter", List.of(new MimicAction<>("Tag Along"), new ActionComposition("Sit Back", new HealAction<>("Sit Back - Heal", 50), new ForfeitTurnAction<>("Sit Back - Forfeit Turn"))), 100);
	}

}
