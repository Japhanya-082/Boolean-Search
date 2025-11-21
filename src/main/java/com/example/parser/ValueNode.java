package com.example.parser;

import java.util.function.Predicate;

public class ValueNode  extends Node{
	
	
	private final String value;
	
	public ValueNode(String value) {
		this.value = value;
	}

	@Override
	public boolean evaluate(Predicate<String> check) {
	
		return check.test(value);
	}

}
