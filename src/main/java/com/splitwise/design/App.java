package com.splitwise.design;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class App 
{
    public static void main( String[] args )
    {
    	User A = new User("userA", "A", "a@email.com");
    	User B = new User("userB", "B", "b@email.com");
    	User C = new User("userC", "C", "c@email.com");
    	
    	Group AB = new Group("Group_AB", List.of(A,B));
    	
    	Group ABC = new Group("Group_ABC", List.of(A,B,C));
    	
    	Expense expense1 = new Expense(A, "Restaurant A and B", "expenseAB", (double) 200, List.of(A, B), AB);
    	
    	addExpense(expense1);
    	
    	AB.getBalances();
    	
    	Expense expense2 = new Expense(B, "Restaurant A and B and C", "expenseABC", (double) 30, List.of(A, B, C), ABC);
    	addExpense(expense2);
    	
    	AB.getBalances();
    	ABC.getBalances();
       
    }
    
    public static void addExpense(Expense expense) {
    	User paidBy = expense.getPaidBy();
    	List<User>participantsList = expense.getParticipants();
    	Double amount = expense.getAmount();
    	Group group = expense.getGroup();
    	
    	group.addExpense(expense);
    	
    	List<Split> splits = getSplits(paidBy, participantsList, amount);
    	
    	updateBalances(paidBy, splits, group);
    }
    
    public static void updateBalances(User paidBy, List<Split> splits, Group group) {
    	Map<User, Map<User, Double>> balances = group.getBalances();
    	
    	for(Split split: splits) {
    		
			Map<User, Double> balancesOfPaidBy = balances.getOrDefault(paidBy, new HashMap<>());
			
			User splitUser = split.getUser();
			Map<User, Double> balancesOfSplitUser = balances.getOrDefault(splitUser, new HashMap<>());
			
			Double paidByOwed = balancesOfPaidBy.getOrDefault(splitUser, (double)0) + split.getAmount();
			Double splitUserOwed = balancesOfSplitUser.getOrDefault(paidBy, (double)0) - split.getAmount();
    		
			balancesOfPaidBy.put(splitUser, paidByOwed);
	        balancesOfSplitUser.put(paidBy, splitUserOwed);
			
	        balances.put(paidBy, balancesOfPaidBy);
	        balances.put(splitUser, balancesOfSplitUser);
    		
    	}
    }
    
    public static List<Split> getSplits(User paidBy, List<User>participantsList, Double amount){
    	List<Split> splits = new ArrayList<>();
    	
    	if(participantsList.isEmpty()) {
    		System.out.println("participantsList is empty in getSplits.");
    		return splits;
    	}
    	
    	Double share = amount / participantsList.size();
    	for(User participant: participantsList) {
    		if(!participant.equals(paidBy)) {
    			splits.add(new Split(participant, share));
    		}
    	}
    	
    	return splits;
    }
}
