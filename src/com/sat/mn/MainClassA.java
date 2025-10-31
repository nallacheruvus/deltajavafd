package com.sat.mn;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class MainClassA {

	public static void main(String[] args) {
		IntStream.rangeClosed(1, 10).forEach(System.out::println);
		System.out.println("*".repeat(50));
		IntStream.range(1, 11).forEach(System.out::println);
		int[] li=IntStream.rangeClosed(1, 100).toArray();
//		List<int[]> lia=List.of(li);
//		System.out.println(lia.size());
		Stream<Integer> stra=IntStream.range(1, 100).boxed();
		stra.forEach(System.out::println);
		System.out.println("*".repeat(50));
		//100 random numbers
		IntStream.range(1, 100).forEach(MainClassA::prn);
	}
	
	
	static void prn(int i) {
		System.out.println(i);
	}

}
