package com.example.parser;

import java.util.*;

public class BooleanQueryParser {

    public static Node parse(String query) {
        List<String> tokens = tokenize(query);

        Stack<Node> values = new Stack<>();
        Stack<String> ops = new Stack<>();

        for (String t : tokens) {

            if (t.equals("(")) {
                ops.push(t);
            } else if (t.equals(")")) {

                while (!ops.peek().equals("(")) {
                    values.push(applyOp(ops.pop(), values.pop(), values.pop()));
                }
                ops.pop();

            } else if (t.equalsIgnoreCase("AND") || t.equalsIgnoreCase("OR")) {

                while (!ops.isEmpty() && precedence(ops.peek()) >= precedence(t)) {
                    values.push(applyOp(ops.pop(), values.pop(), values.pop()));
                }
                ops.push(t);

            } else {
                values.push(new ValueNode(t));
            }
        }

        while (!ops.isEmpty()) {
            values.push(applyOp(ops.pop(), values.pop(), values.pop()));
        }

        return values.pop();
    }

    private static int precedence(String op) {
        return op.equalsIgnoreCase("AND") ? 2 : 1;
    }

    private static Node applyOp(String op, Node right, Node left) {
        return op.equalsIgnoreCase("AND") ? new AndNode(left, right) : new OrNode(left, right);
    }

    private static List<String> tokenize(String input) {
        return Arrays.asList(input.replace("(", " ( ")
                .replace(")", " ) ")
                .trim()
                .split("\\s+"));
    }
}