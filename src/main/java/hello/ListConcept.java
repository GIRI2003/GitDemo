package hello;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ListConcept {

	public static void main(String[] args) {

		List<String> list = new ArrayList<String>();
		list.add("Apple");
		list.add("Banana");
		list.add("Mango");
		list.add("Grape");
		list.add("Banana");
		
		Collections.sort(list);
		for (String sortedFruits : list) {
			System.out.println(sortedFruits);
		}
		
//		System.out.println(list);
		System.out.println("***Default List***");
//		System.out.println("Size of List: "+list.size());
		for (String myFruits : list) {
			System.out.println(myFruits);
		}
		System.out.println("***List after removing Banana***");
		System.out.println("Is Banana removed from list? "+list.remove("Banana"));
//		System.out.println("Size of List: "+list.size());
		for (String myFruits : list) {
			System.out.println(myFruits);
		}
		list.add(2, "Strawberry");
		System.out.println("***List after adding Strawberry at index 2***");
//		System.out.println("Size of List: "+list.size());
		for (String myFruits : list) {
			System.out.println(myFruits);
		}
		list.addFirst("Avacado");
		System.out.println("***List after adding Avacado at first***");
		for (String myFruits : list) {
			System.out.println(myFruits);
		}
		list.addLast("Cherry");
		System.out.println("***List after adding Cherry at Last***");
		for (String myFruits : list) {
			System.out.println(myFruits);
		}
		/*
		 * list.clear(); System.out.println("***List after clearing***"); for (String
		 * myFruits : list) { System.out.println(myFruits); }
		 */
		boolean contains = list.contains("Strawberry");
		System.out.println(contains);
		
		System.out.println(list.get(list.size()-1));
		
		System.out.println(list.getFirst());
		
		System.out.println(list.getLast());
		
		System.out.println(list.indexOf("Cherry"));
		
		list.clear();
		System.out.println("***Remove All Function***");
		for (String myFruits : list) {
			System.out.println(myFruits);
		}
	}

}
