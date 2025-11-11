package net.theelementguy.lomimonai.card.actiontype;

import net.theelementguy.lomimonai.card.*;
import net.theelementguy.lomimonai.game.ChoiceChooser;

public class StunActionAction<T extends Card> extends StunAction<T> {

	public StunActionAction(String name, int stunDuration) {
		super(name, stunDuration);
	}

	@Override
	public ActionContext use(ActionContext context) {
		ChoiceChooser<ActionLike> choice = new ChoiceChooser<>();
		context.target.stunAction(this, choice.getChoice(context.target.getActions(), context.playerType));
		return context;
	}

}
