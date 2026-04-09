package com.code.security.Test_Security.config;

import java.util.function.Function;
import java.util.function.Predicate;

public class Test {

    public static void main(String[] args) {

        // Predicate
        Predicate<String> startsWithA = s->s.startsWith("A");
        Predicate<String> endsWithB = s->s.endsWith("B");
        boolean AABB = startsWithA.and(endsWithB).test("AAAABBBa");
        System.out.println(AABB);

        //Function

        Function<Integer,Integer> doubleIt = s->s*2;
        Function<Integer,Integer> tripleIt = s->s*3;
        Integer apply = doubleIt.andThen(tripleIt).apply(20);
        System.out.println(apply);

    }
}
