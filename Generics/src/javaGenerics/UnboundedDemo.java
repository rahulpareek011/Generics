package javaGenerics;

import java.util.Arrays;
import java.util.List;

public class UnboundedDemo {

    // 1. UNBOUNDED WILDCARD (?)
    // Can read any type, but cannot add anything (except null).
    public static void printAnyList(List<?> list) {
        for (Object element : list) { // Elements are treated as Object
            System.out.println("- " + element);
        }

        // list.add("New Item"); // Compile-time error
        //Adding new elements is not allowed for type safety.");
    }

    public static void main(String[] args) {
        List<String> stringList = Arrays.asList("Hello", "World");
        List<Integer> integerList = Arrays.asList(1, 2, 3);
        
        printAnyList(stringList);
        printAnyList(integerList);
    }
}