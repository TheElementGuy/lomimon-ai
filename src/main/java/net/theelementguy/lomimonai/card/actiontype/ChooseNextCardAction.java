package net.theelementguy.lomimonai.card.actiontype;

import net.theelementguy.lomimonai.card.Action;
import net.theelementguy.lomimonai.card.ActionContext;
import net.theelementguy.lomimonai.card.Card;
import net.theelementguy.lomimonai.game.ChoiceChooser;

import java.util.List;

public class ChooseNextCardAction<T extends Card> extends Action<T> {

	public ChooseNextCardAction(String name) {
		super(name);
	}

	@Override
	public ActionContext use(ActionContext context) {
		ChoiceChooser<Card> choice = new ChoiceChooser<>();
		List<Card> cards = List.of((Card) context.target, context.enemy1, context.enemy2);
		context.game.chooseNextCard(choice.getChoice(cards, context.playerType));
		return context;
	}
}
