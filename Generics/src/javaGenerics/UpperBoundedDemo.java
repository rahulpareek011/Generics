package javaGenerics;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class UpperBoundedDemo {
	// 2. UPPER BOUNDED WILDCARD (? extends Number)
	public static void readNumbers(List<? extends Number> nm) {
		
		// Safe to read as a Number because everything extends Number
		for(Number num : nm) {
			System.out.println(num);
		}
		
		// nm.add(100); // Compile-time error
		// nm.add(100.5); // Compile-time error
		//You cannot add new elements (writing is restricted)
	}

	public static void main(String[] args) {
		List<Integer> li = Arrays.asList(1,2,3,4);
		List<Double> ld = Arrays.asList(10.2,102.30,207.34);
		//List<Boolean> lb = Arrays.asList(true,false,true,false);
		
		readNumbers(li);
		readNumbers(ld);
		//readNumbers(lb);
	}

}
