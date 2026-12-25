package il.ac.tau.cs.software1.collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class CollectionsExercise {

	/*
	 * @pre: mapsList != null && mapsList.size() > 0
	 * @post: the given list and the maps in it are not changed
	 */
	public static Map<Character, Integer> processDicts(List<Map<Character, Set<String>>> mapsList) { // Question 14
		Map<Character, Integer> countsMap = new HashMap<>();
		Map<Character, Map<String, Integer>> helperMap = new HashMap<>();
		for (Map<Character,Set<String>> map : mapsList) {
			for (Character character : map.keySet()) {
				countsMap.putIfAbsent(character, 0);
				helperMap.putIfAbsent(character, new HashMap<String,Integer>());
				for (String string : map.get(character)) {
					Map<String, Integer> innerMap = helperMap.get(character);
					innerMap.put(string, innerMap.getOrDefault(string, 0) + 1);
				}
			}
		}
		for (Character character : helperMap.keySet()) {
			int maxCount = 0;
			for (int val : helperMap.get(character).values()) {
				if (val > maxCount) {
					maxCount = val;
				}
			}	
			countsMap.put(character, maxCount);		
		}
		return countsMap;
	}

	/*
	 * @pre: p is a prime number
	 * @pre: the numbers in lst are not negative
	 * @post: lst is not changed
	 */
	public static List<Integer> weirdSort(List<Integer> lst, int p) { // Question 15
		List<Integer> sortedList = new ArrayList<>(lst);
		Collections.sort(sortedList, (a, b) -> Double.compare(Math.cos(a % p), Math.cos(b % p)));
		return sortedList;
	}
}