package com.splitwise.design;

public class Split {
	User user;
	Double amount;
	
	Split(User user, Double amount) {
		this.user = user;
		this.amount = amount;
	}

	public User getUser() {
		return user;
	}
	
	public Double getAmount() {
		return amount;
	}
}
