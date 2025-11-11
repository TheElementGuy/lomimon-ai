package net.theelementguy.lomimonai.card.actiontype;

import net.theelementguy.lomimonai.card.Action;
import net.theelementguy.lomimonai.card.ActionComposition;
import net.theelementguy.lomimonai.card.ActionContext;
import net.theelementguy.lomimonai.card.Card;
import net.theelementguy.lomimonai.game.ChoiceChooser;

import java.util.ArrayList;
import java.util.List;

public class ReshuffleDeckAction<T extends Card> extends Action<T> {

	public final int SEES;

	public ReshuffleDeckAction(String name, int sees) {
		super(name);
		SEES = sees;
	}

	@Override
	public ActionContext use(ActionContext context) {

		System.out.println("Top 3 cards of deck:");
		List<Card> top3 = context.ownDeck.stillInDeck();
		if (top3.size() < 3) {
			for (Card c : top3) {
				System.out.println(c.toString());
			}
		} else {
			top3 = top3.stream().limit(3).toList();
			for (Card c : top3) {
				System.out.println(c.toString());
			}
		}
		ArrayList<Card> newTop3 = new ArrayList<>(3);
		ArrayList<Card> oldTop3 = (ArrayList<Card>) top3;
		System.out.println("Now, put new order. (First cards first.)");
		ChoiceChooser<Card> choice = new ChoiceChooser<>();
		for (int i = 0; i < top3.size(); i++) {
			Card cardChoice = choice.getChoice(oldTop3, context.playerType);
			newTop3.add(cardChoice);
			oldTop3.remove(cardChoice);
		}



		return context;
	}
}
