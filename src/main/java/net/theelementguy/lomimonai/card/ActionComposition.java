package net.theelementguy.lomimonai.card;

import net.theelementguy.lomimonai.game.IClassNameStringable;

public class ActionComposition implements ActionLike, IClassNameStringable {

	public ActionLike action1;
	public ActionLike action2;

	public String NAME;

	@Override
	public ActionContext use(ActionContext context) {
		return action2.use(action1.use(context));
	}

	@Override
	public String getName() {
		return NAME;
	}

	@Override
	public String humanizedClassName() {
		return "action";
	}

	public ActionComposition(String name, ActionLike action2, ActionLike action1) {
		this.NAME = name;
		this.action2 = action2;
		this.action1 = action1;
	}
}
