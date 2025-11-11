package net.theelementguy.lomimonai.card.cardtype;

import net.theelementguy.lomimonai.card.actiontype.DamageWithBonusHealthCheckAction;
import net.theelementguy.lomimonai.card.actiontype.StunActionAction;

import java.util.List;

public class AndersG1Card extends HumanCard {

	public AndersG1Card(int id) {
		super(id, "Anders (Gen 1)", null, 85);
		this.ACTIONS = List.of(new DamageWithBonusHealthCheckAction<>("Pessimism", 20, 10, 50, this), new StunActionAction<AndersG1Card>("Checkmate", 3));
	}

	//TODO: checkmate limit of 1

}
