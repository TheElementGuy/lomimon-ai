package net.theelementguy.lomimonai.card;

import net.theelementguy.lomimonai.game.Deck;
import net.theelementguy.lomimonai.game.Game;
import net.theelementguy.lomimonai.game.PlayerType;
import net.theelementguy.lomimonai.game.Turn;

public class ActionContext {

	public Card user;
	public Card ally1;
	public Card ally2;

	public Deck ownDeck;

	public IAttackable target;
	public Card enemy1;
	public Card enemy2;

	public PlayerType playerType;

	public Turn turn;
	public Game game;

	public ActionContext(Card user, Card ally1, Card ally2, Deck ownDeck, IAttackable target, Card enemy1, Card enemy2, PlayerType playerType) {
		this.user = user;
		this.ally1 = ally1;
		this.ally2 = ally2;
		this.ownDeck = ownDeck;
		this.target = target;
		this.enemy1 = enemy1;
		this.enemy2 = enemy2;
		this.playerType = playerType;
	}

}
