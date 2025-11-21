package com.example.parser;

import java.util.function.Predicate;

public class OrNode extends Node{

	private final Node left;
	private final Node right;
	
	public OrNode(Node left, Node right) {
		this.left = left;
		this.right = right;
	}

	@Override
	public boolean evaluate(Predicate<String> check) {
		return left.evaluate(check) || right.evaluate(check);
	}
	
}
