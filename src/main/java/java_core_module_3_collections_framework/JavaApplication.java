/**
 * 
 */
package java_core_module_3_collections_framework;


import java.util.*;

import java.util.ArrayList;
import java.util.PriorityQueue;
import java.util.HashSet;
import java.util.HashMap;

/**
 * 
 */
public interface JavaApplication {
//	public static void list() {
//		ArrayList<Integer> al1 =  new ArrayList<Integer>();
//		al1.add(-10); al1.add(2); al1.add(-3); al1.add(9);
//		System.out.println(al1);
//		
//		ArrayList<Integer> al2 =  new ArrayList<Integer>();
//		al2.add(-1); al2.add(2); al2.add(-3); al2.add(9);
//		System.out.println(al2);
//		
//		System.out.println(al1.equals(al2));
//		
//		System.out.println(al1.hashCode());
//		System.out.println(al2.hashCode());
//	}
//	
//	public static void queue() {
//		PriorityQueue<Double> pq1 =  new PriorityQueue<Double>();
//		pq1.add(11.11); pq1.add(-22.22); pq1.add(33.33); pq1.add(-44.44);
//		System.out.println(pq1);
//		
//		PriorityQueue<Double> pq2 =  new PriorityQueue<Double>();
//		pq2.add(11.11); pq2.add(-22.22); pq2.add(33.33); pq2.add(-44.44);
//		System.out.println(pq2);
//		
//		System.out.println(pq1.equals(pq2));
//		
//		System.out.println(pq1.hashCode());
//		System.out.println(pq2.hashCode());
//	}
//	
//	public static void set() {
//		HashSet<Character> hs1 =  new HashSet<Character>();
//		hs1.add('q'); hs1.add('R'); hs1.add('5'); hs1.add('*');
//		System.out.println(hs1);
//		
//		HashSet<Character> hs2 =  new HashSet<Character>();
//		hs2.add('q'); hs2.add('R'); hs2.add('5'); hs2.add('*');
//		System.out.println(hs2);
//		
//		System.out.println(hs1.equals(hs2));
//		
//		System.out.println(hs1.hashCode());
//		System.out.println(hs2.hashCode());
//	}
//	
//	public static void map() {
//		HashMap<Integer, Double> hm1 =  new HashMap<Integer, Double>();
//		hm1.put(1,11.11); hm1.put(-2,-22.22); hm1.put(3,33.33); hm1.put(-4,-44.44);
//		System.out.println(hm1);
//		
//		HashMap<Integer, Double> hm2 =  new HashMap<Integer, Double>();
//		hm2.put(1,11.11); hm2.put(-2,-22.22); hm2.put(3,33.33); hm2.put(-4,-44.44);
//		System.out.println(hm2);
//		
//		System.out.println(hm1.equals(hm2));
//		
//		System.out.println(hm1.hashCode());
//		System.out.println(hm2.hashCode());
//	}
	
	

//	public static void list() {
//		ArrayList al = new ArrayList();
//		al.add(10); al.add(12.34); al.add('j');
//		al.add(true); al.add("Javarani"); al.add(new Product());
//		System.out.println(al);
//	}
//	public static void queue() {
//		PriorityQueue pq = new PriorityQueue(); //NotAllowed for heterogeneous
//		pq.add(10); pq.add(12);pq.add(new Product());
//		System.out.println(pq);
//	}
//	public static void set() {
//		HashSet hs = new HashSet();
//		hs.add('Q'); hs.add('R'); hs.add(new Product());
//		System.out.println(hs);
//	}
//	
//	public static void map() {
//		HashMap hm = new HashMap();
//		hm.put(1,11.11); hm.put(2,22.22); hm.put(3, new Product());
//		System.out.println(hm);
//	}
	
	
//	public static void list() {
//		ArrayList<Integer> al = new ArrayList<Integer>();
//		al.add(1); al.add(-2); al.add(3); al.add(-4); al.add(5);
//		for (int i = 0; i < al.size(); i++) {
//			System.out.print(al.get(i)+" ");
//		}
//		System.out.println();
//		for(Integer integer : al) {
//			System.out.print(integer+" ");
//		}
//		System.out.println();
//		Iterator<Integer> iterator = al.iterator();
//		while(iterator.hasNext()) {
//			System.out.print(iterator.next()+" ");
//		}
//		System.out.println();
//		ListIterator<Integer> listIterator = al.listIterator(al.size());
//		while(listIterator.hasPrevious()) {
//			System.out.print(listIterator.previous()+" ");
//		}
//		System.out.println();
//		al.set(1,273);
//		al.remove(3);
//		System.out.println(al);
//	}
	public static void queue() {

	}
	public static void set() {
		
	}
	
	public static void map() {
		HashMap<Integer, Double> hm =  new HashMap<Integer, Double>();
		hm.put(1, 11.11);
		hm.put(-2, -22.22);
		hm.put(3, 33.33);
		hm.put(-4, -44.44);
		System.out.println(hm);
		System.out.println(hm.keySet());
		System.out.println(hm.values());
		hm.replace(-2, 123.456);
		hm.remove(3);
		System.out.println(hm);
	}
	
	
	
	
}
