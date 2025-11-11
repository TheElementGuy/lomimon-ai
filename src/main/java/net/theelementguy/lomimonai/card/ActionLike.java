package net.theelementguy.lomimonai.card;

import net.theelementguy.lomimonai.game.IClassNameStringable;

public interface ActionLike extends IClassNameStringable {

	ActionContext use(ActionContext context);

	String getName();

}
