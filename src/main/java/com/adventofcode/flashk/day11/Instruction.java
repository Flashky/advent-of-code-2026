package com.adventofcode.flashk.day11;

import static java.lang.IO.println;

import module java.base;

public class Instruction {

    private static final Pattern SUM_PATTERN = Pattern.compile("acc = acc \\+ ([-]?\\d+)");
    private static final Pattern SUBSTRACT_PATTERN = Pattern.compile("acc = ([-]?\\d+) - acc");
    private static final Pattern CONDITIONAL_PATTERN = Pattern.compile("if acc ([<>]) ([-]?\\d+)");

    // Operations
    private final Operation operation;
    private final long operationValue;

    // Conditions
    private final Conditional conditional;
    private final long conditionalValue;

    public Instruction(String input) {

        // Sum
        Operation operationTmp = Operation.ADD;
        long operationValueTmp = 0;

        Matcher matcher = SUM_PATTERN.matcher(input);
        if(matcher.find()) {
            operationValueTmp = Long.parseLong(matcher.group(1));
        }

        // Substract
        matcher = SUBSTRACT_PATTERN.matcher(input);
        if(matcher.find()) {
            operationTmp = Operation.SUBSTRACT;
            operationValueTmp = Long.parseLong(matcher.group(1));
        }

        this.operation = operationTmp;
        this.operationValue = operationValueTmp;

        // Conditions
        String condition = "";
        long conditionalValueTmp = 0;
        matcher = CONDITIONAL_PATTERN.matcher(input);
        if(matcher.find()){
            condition = matcher.group(1);
            conditionalValueTmp = Long.parseLong(matcher.group(2));
        }

        conditional = Conditional.get(condition);
        conditionalValue = conditionalValueTmp;


    }

    public long execute(long acc) {
        long partialOperation = switch(operation) {
            case Operation.ADD ->  acc + operationValue;
            case Operation.SUBSTRACT -> operationValue - acc;
        };

        return switch(conditional) {
            case Conditional.NO_CONDITION -> partialOperation;
            case Conditional.GREATER_THAN -> (acc > conditionalValue) ? partialOperation : acc;
            case Conditional.LESS_THAN -> (acc < conditionalValue) ? partialOperation : acc;
        };
    }


}
