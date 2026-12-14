package il.ac.tau.cs.software1.collections;

import java.util.ArrayList;
import java.util.Comparator;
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
		Map<Character, Integer> map = new HashMap<>();
		Map<Character,Map<String,Integer>> counts = new HashMap<>();
		int n = mapsList.size();
		for (int i = 0; i < n; i++){
			Map<Character, Set<String>> _dict = mapsList.get(i);	
			for (Character c : _dict.keySet()) {
				Set<String> strings = _dict.get(c);
				if (!counts.containsKey(c)) {
					counts.put(c, new HashMap<>());
				}	
				Map<String,Integer> dict_of_strings = counts.get(c);
				for (String str : strings) {
					if (!dict_of_strings.containsKey(str)) {
						dict_of_strings.put(str,1);
					}
					else {
						int count = dict_of_strings.get(str);
						dict_of_strings.put(str,count+1);
					}	
				}	

			}
		}	
		for (Character c : counts.keySet()) {
			Map<String,Integer> inner = counts.get(c);
			int max = 0;
			for (Integer value : inner.values()) {
				if (value > max) {
					max = value;
				}
			} 
			map.put(c,max);
		}
		return map;
	}

	/*
	 * @pre: p is a prime number
	 * @pre: the numbers in lst are not negative
	 * @post: lst is not changed
	 */
	public static List<Integer> weirdSort(List<Integer> lst, int p) { // Question 15
		List<Integer> result = new ArrayList<>(lst);
		Comparator<Integer> comp = new Comparator<Integer>() {
			public int compare(Integer a,  Integer b) {
				double x = Math.cos(a%p);
				double y = Math.cos(b%p);
				if (x < y) {
					return -1;
				}
				if (x > y){
					return 1;
				}
				return 0;
				
			}
		};
		java.util.Collections.sort(result, comp);
		return result;
	}
}
