package net.theelementguy.lomimonai.card.actiontype;

import net.theelementguy.lomimonai.card.Action;
import net.theelementguy.lomimonai.card.ActionContext;
import net.theelementguy.lomimonai.card.ActionLike;
import net.theelementguy.lomimonai.card.Card;
import net.theelementguy.lomimonai.game.ChoiceChooser;

import java.util.List;

public class MimicAction<T extends Card> extends Action<T> {

	public MimicAction(String name) {
		super(name);
	}

	@Override
	public ActionContext use(ActionContext context) {
		ChoiceChooser<Card> cardChoice = new ChoiceChooser<>();
		List<Card> cards = List.of((Card) context.target, context.enemy1, context.enemy2);
		ChoiceChooser<ActionLike> actionChoice = new ChoiceChooser<>();
		return actionChoice.getChoice(cardChoice.getChoice(cards, context.playerType).ACTIONS, context.playerType).use(context);
	}
}
