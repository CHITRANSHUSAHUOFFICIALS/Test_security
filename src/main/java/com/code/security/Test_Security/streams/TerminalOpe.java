package com.code.security.Test_Security.streams;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class TerminalOpe {

	public static void main(String[] args) {

		List<Integer> list1 = Arrays.asList(1, 2, 3, 4);

		// 1. collect
		list1.stream().skip(1).collect(Collectors.toList());

		// 2. forEach
		list1.stream().forEach(x -> System.out.println(x));


		// 3. reduce
		Optional<Integer> reduce = list1.stream().reduce((x, y) -> x + y);
		System.out.println(reduce.get());

		// 4.count

		// 5.anyMatch(), allMatch(),  noneMatch()

		// 6. findFirst(), findAny()



		// Examples

		// Question 1: Filtering and Collecting Names
		List<String> names = Arrays.asList("Anna", "Bob", "Charlie", "David");

		List<String> collect = names.stream().filter(x -> x.length() > 3).collect(Collectors.toList());
		System.out.println(collect);

		// Question 2: Squaring and Sorting Numbers

		List<Integer> numbers = Arrays.asList(5, 2, 9, 1, 6);

		List<Integer> collect1 = numbers.stream().map(x -> x * x).sorted().collect(Collectors.toList());
		System.out.println(collect1);

		// Question 3: Counting occurrences of a Character

		String sentence = "Hello World";
		System.out.println(sentence.chars().filter(x->x == 'l').count());

	}
}