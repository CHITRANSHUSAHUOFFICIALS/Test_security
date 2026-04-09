package com.code.security.Test_Security.streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class IntermediateOpe {

	public static void main(String[] args) {

		List<String> list1 = Arrays.asList("ram", "shyaam", "sundar", "rahul", "ram");

		// 1.Filter
		// get count of name starts with r
		Stream<String> filter = list1.stream().filter(x -> x.startsWith("r"));
		long count = filter.count();
		System.out.println(count);

		// 2. Map
		List<String> collect = list1.stream().map(x -> x.toUpperCase()).collect(Collectors.toList());
		// Or Direct toList(); - depends on java version
		System.out.println(collect);

		// 3. Sorted

		List<String> collect2 = list1.stream().sorted().collect(Collectors.toList());
		System.out.println(collect2);

		// sort by length
		List<String> collect3 = list1.stream().sorted((a, b) -> a.length() - b.length()).collect(Collectors.toList());
		System.out.println(collect3);

		// 4. Distinct
		List<String> collect4 = list1.stream().distinct().collect(Collectors.toList());
		System.out.println(collect4);

		// 5.Count
		System.out.println(list1.stream().distinct().count());

		System.out.println(Stream.iterate(1, x -> x + 1).skip(10).limit(100).count());

	}
}
