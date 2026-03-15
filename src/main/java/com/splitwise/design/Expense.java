package com.splitwise.design;

import java.util.List;

class Expense{
	User paidBy;
	String description;
	String expenseId;
	Double amount;
	List<User> participants;
	Group group;
	
	Expense(User paidBy, String description, String expenseId, Double amount, List<User> participants, Group group){
		this.paidBy = paidBy;
		this.description = description;
		this.expenseId = expenseId;
		this.amount = amount;
		this.participants = participants;
		this.group = group;
	}
	
	User getPaidBy() {
		return paidBy;
	}
	
	List<User> getParticipants(){
		return participants;
	}
	
	Double getAmount() {
		return amount;
	}

	public Group getGroup() {
		return group;
	}
	
}