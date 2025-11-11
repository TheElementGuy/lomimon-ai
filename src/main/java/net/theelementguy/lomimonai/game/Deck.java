package net.theelementguy.lomimonai.game;

import net.theelementguy.lomimonai.card.Card;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.IntStream;

public class Deck {

	public ArrayList<Card> CARDS;

	public HashMap<Card, CardStatus> CARD_STATUS;

	public List<Card> stillInDeck() {
		return CARDS.stream().filter(card -> CARD_STATUS.get(card) == CardStatus.IN_DECK).toList();
	}

	public void shuffleInDeck() {

	}

	public void orderInDeck(List<Card> newOrder) {
		int startsAt = IntStream.range(0, CARDS.size()).filter((e) -> (CARD_STATUS.get(CARDS.get(e)) == CardStatus.IN_DECK)).findFirst().orElse(-1);
	}

}
