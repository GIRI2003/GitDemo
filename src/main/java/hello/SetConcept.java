package hello;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

public class SetConcept {

	public static void main(String[] args) {

		Set<String> mySet = new LinkedHashSet<String>();
		mySet.add("Apple");
		mySet.add("Cherry");
		mySet.add("Apple");
		mySet.add("Dragon fruit");
		mySet.add("Banana");
		System.out.println(mySet.size());
		for (String fruits : mySet) {
			System.out.println(fruits);
		}
		
		List<String> myList = new ArrayList<String>(mySet);
		System.out.println(myList.get(myList.size()-1));
		System.out.println(myList.size());
		
//		System.out.println(mySet);
	}

}
