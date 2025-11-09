package net.theelementguy.lomimonai.card;

public abstract class Action {

	public String NAME;

	public abstract ActionContext use(ActionContext context);

}
