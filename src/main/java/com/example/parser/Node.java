package com.example.parser;

import java.util.function.Predicate;

public abstract class Node {
	
	public abstract boolean evaluate(Predicate<String> check);

}
