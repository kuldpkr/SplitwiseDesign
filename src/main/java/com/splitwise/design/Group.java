package com.splitwise.design;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class Group{
	String id;
	List<User> users;
	List<Expense> expenses;
	Map<User, Map<User, Double>> balances; // A is owed by B by the amount if amount is > 0 else A owes B
	
	Group(String id, List<User> users){
		this.id = id;
		this.users = users;
		
		for(User user: users) {
			user.addGroupId(id);
		}
		
		expenses = new ArrayList<>();
		balances = new HashMap<>();
	}

	public Map<User, Map<User, Double>> getBalances() {
		for (Map.Entry<User, Map<User, Double>> outerEntry : balances.entrySet()) {
            User userFrom = outerEntry.getKey();
            Map<User, Double> innerMap = outerEntry.getValue();

            System.out.println("Balances for user: " + userFrom.getName());
            
            for (Map.Entry<User, Double> innerEntry : innerMap.entrySet()) {
                User userTo = innerEntry.getKey();
                Double balance = innerEntry.getValue();
                System.out.println("  " + userTo.getName() + " owes " + balance);
            }
        }
		System.out.println();
		return balances;
	}

	public void setBalances(Map<User, Map<User, Double>> updatedBalances) {
		balances = updatedBalances;
	}

	public void addExpense(Expense expense) {
		expenses.add(expense);
	}
	
	
}