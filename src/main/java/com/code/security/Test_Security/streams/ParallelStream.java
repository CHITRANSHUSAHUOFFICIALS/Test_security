package com.code.security.Test_Security.streams;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class ParallelStream {

    public static void main(String[] args) {

        List<Integer> collect = Stream.iterate(1, x -> x + 1).limit(5).toList();

        long start = System.currentTimeMillis();
        List<Long> list = collect.stream().map(ParallelStream::factorial).toList();

        long end = System.currentTimeMillis();
        System.out.println(end-start);

        start = System.currentTimeMillis();

        list = collect.parallelStream().map(ParallelStream::factorial).toList();

        end = System.currentTimeMillis();

        System.out.println(end-start);

    }

    private static long factorial(int n){
        long result = 1;
        for (int i = 2;i<=n;i++) {
            result *= i;
        }
        return  result;
    }
}
