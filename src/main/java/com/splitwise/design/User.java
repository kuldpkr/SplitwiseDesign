package com.splitwise.design;

import java.util.ArrayList;
import java.util.List;

class User {
	private String userId;
	private String name;
	private String email;
	private List<String> groupIds;

	User(String userId, String name, String email) {
		this.userId = userId;
		this.name = name;
		this.email = email;
		groupIds = new ArrayList<>();
	}

	String getName() {
		return name;
	}

	String getUserId() {
		return userId;
	}

	String getEmail() {
		return email;
	}

	void addGroupId(String groupId) {
		groupIds.add(groupId);
	}
}