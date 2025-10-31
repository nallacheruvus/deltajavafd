package com.sat.mn;

import java.util.stream.IntStream;
import java.util.stream.Stream;

import com.sa.db.DbCls;
import com.sa.recs.Dish;

public class MainClass {
    public static void main(String[] args) {
    	DbCls cls=new DbCls();
    	//select sum(calories) from dish where veg=true
    	IntStream iStreama=cls.retDishes().stream().filter(n->n.veg()==true).mapToInt(Dish::calories);
    	int totCalsb=iStreama.sum();
    	System.out.println("Total calories for veg :"+totCalsb);
    	IntStream iStreamaa=cls.retDishes().stream().filter((n->n.veg()==false)).mapToInt(Dish::calories);
    	int totCalsba=iStreamaa.sum();
    	System.out.println("Total calories for veg :"+totCalsba);
    }

	private static void garA(DbCls cls) {
		int totCals=cls.retDishes().stream().map(Dish::calories)
    			.reduce(0, Integer::sum);
    	System.out.println(totCals);
//    	IntStream iStream=cls.retDishes().stream().mapToInt(Dish::calories);
////    	Stream<Integer> stra=iStream.boxed();//convert a IntStream to normal stream
//    	int totCalsa=iStream.sum();
//    	System.out.println(totCalsa);
    	
    	
	}
}
