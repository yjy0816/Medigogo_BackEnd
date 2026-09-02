package com.medilogitech.be;

import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Stack;
import java.util.TreeSet;

import ch.qos.logback.core.net.SyslogOutputStream;

public class codingTEST {

	public static void main(String[] args) {
	
  // 문제 1		
		
	int[] arrs=  {2 ,5 ,2 ,1 , 4, 7, 8, 9, 0};	

	 Set<Integer> set = new TreeSet<>();
	 
	  for( int arr  :  arrs ) {
		   
		  set.add(arr);
		  
	  } 
	  
	  System.out.println( " ======set=======> " + set);
	 
  //문제2	  
	  
	String str = "HELLOW world";   
	
	String result = new StringBuilder(str)		
		                .reverse()
		                .toString();
		               
		               
	
	   System.out.println(" ======StringBuilder=======> " + result);

	
	   
	 //문제3 문자의 중복갯수 구하기
		
		String str1 ="sddfgggggfdddds";
		
		
		Map<Character, Integer> map = new HashMap<>();
		
		for( char c : str1.toCharArray()) 
		    {		
			  map.put(c, map.getOrDefault(c, 0)+1);
		    }
		
		 System.out.println(" ======map=======> " + map); 
	   
      //두 배열의 교집합	
		 
		 int[] A = {1, 2, 3, 4, 5};
	     int[] B = {3, 4, 5, 6, 7}; 
	
		 Set<Integer>  setA = new HashSet<Integer>();
		 
		 for( Integer elementA : A ) {
			 
			 setA.add(elementA);
		 }
		 
		 for(Integer elementB : B ) {
		 
			if ( setA.contains(elementB) )
			{
				
				System.out.println( "=========elementB============>"  + elementB  );
				
			}
			 
		 }
		 
	// stack 으로 괄호 계산 문베 
		 
		 String str2 = "((())";
	  
		 Stack<Character> stack = new Stack<>();
		 
		 for ( Character element :  str2.toCharArray()  ) {
			 
			if  ( element == '(' ) { 
				 
				stack.push(element);  
				 
			} else {
			
				if ( stack.empty() ) { 
					System.out.println("==========비정상으로 시작된 경우 에:)(((()))==========>" );
					return; 
				   }
				
				stack.pop();
			}
			
			 
		 }
		
		 
		 if  ( stack.empty() == false ) {
		 
		 System.out.println("==========비정상종료2==========>"   );
		 }

		 
		 
	// stream 컬렉션
	
	 
	List<Integer> list =  
			  Arrays.asList(10, 20, 30, 40,50);
	
	int sum = list.stream()
			      .filter(n -> n >= 20 )
			      .mapToInt(Integer::intValue)
			      .sum();
			      
	 System.out.println("==========sum==========>" +sum  );
	
	
	
	
	
	
	
	}
	
 }
