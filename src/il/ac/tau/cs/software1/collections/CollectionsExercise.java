package il.ac.tau.cs.software1.collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class CollectionsExercise {

	/*
	 * @pre: mapsList != null && mapsList.size() > 0
	 * @post: the given list and the maps in it are not changed
	 */
	public static Map<Character, Integer> processDicts(List<Map<Character, Set<String>>> mapsList) { // Question 14
		Map<Character, Map<String, Integer>> dMap = new HashMap<>();
		
		
		

		for(int i = 0; i< mapsList.size();i++){
			Set<Character> keys = new HashSet<>(mapsList.get(i).keySet());
			for(Character c : keys){
				dMap.putIfAbsent(c , new HashMap<>());
			}
		}

		for(int i = 0; i< mapsList.size();i++){
			Map<Character, Set<String>> m = mapsList.get(i);
			for(Character c : m.keySet()){
				Map<String, Integer> counts = dMap.get(c);
				for(String s : m.get(c)){
					counts.put(s, counts.getOrDefault(s, 0) + 1);
			}
		}
	}

		Map<Character, Integer> result = new HashMap<>();
		for(Character c : dMap.keySet()){
			int max = 0;
			for(Integer count : dMap.get(c).values()){
				if(count > max)
					max = count;
				}
			result.put(c, max);
}			
		return result;

	}

	/*
	 * @pre: p is a prime number
	 * @pre: the numbers in lst are not negative
	 * @post: lst is not changed
	 */
	public static List<Integer> weirdSort(List<Integer> lst, int p) { // Question 15
		// TODO: implement
		List <Integer> copyList = new ArrayList<>();

		for(int i = 0 ; i< lst.size();i++)
			copyList.add(lst.get(i));

		Comparator<Integer> c = (a, b) -> Double.compare(Math.cos(a % p), Math.cos(b % p));
		
		Collections.sort(copyList, c);




		return copyList;
	}
}
