package com.medilogitech.be;

import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Stack;
import java.util.TreeSet;

public class codingTest2 {

	public static void main(String[] args) {
		
	
	//1. 배열에서 중복 제거 소스
		
	int[] arrs= {10,20,20,30,40,40,50};
	
	Set<Integer> set = new TreeSet<>();
	
	for( int arr : arrs ) {
				
		set.add(arr);
				
	}
		
     System.out.println("===1===중복배열삭제==========>" + set );		
	
    //2. 뭄자열 뒤집기
    
    String str = "AAAABBBBCCCCDDDDD";
    
    String result = new StringBuilder(str)
                               .reverse()            
                               .toString();
    
    System.out.println("===2===문자열 반대로==========>" +  result );
        
     
    //문제3 문자의 중복갯수 구하기
        
    String str2 = "JJJJJSSDFFFFFSDEEEAGGGG";
    Map<Character, Integer> map2 = new HashMap<>();

    for (char c : str2.toCharArray()) {
        map2.put(c, map2.getOrDefault(c, 0) + 1);
    }
    
    
    System.out.println("===3===문자의 중복갯수 구하기==========>"+ map2);
    
    
    //문제4 두 배열의 교집합
    
    int[] arrsA = {1,2,3,4,5,6};    
    int[] arrsB = {3,4,5,6,7,8,9};
    
     Set<Integer> hashSet = new HashSet<>();
     
     for ( int arr : arrsA ) {
    	   hashSet.add(arr);   	    	 
     }
    
     for (int arr : arrsB ) {
    	 
    	if( hashSet.contains(arr)) {
    		
    		System.out.println("===4===두 배열의 교집합==========>"+ arr);
    		
    	}
    	 
     }
    
    
  //문제5 stack 으로 괄호 계산 문베 
     
    String  calculation = "(())";
    
    Stack <Character> stack = new Stack<>();
    
    for ( Character arr : calculation.toCharArray() ) {
    	
    	if ( arr =='(' ) {
    		stack.push(arr)	;
    	} else {
    		
    		if( stack.empty() ) { 
    			                  System.out.println("===5===잘못된 계산식==========>");
    			                  return;  
    			                }
    		
    		stack.pop()	;
    	}
    	
    }
    
    if ( stack.empty() == false ) {
    	
    	 System.out.println("===5===잘못된 계산식==========>"   );
    } else {
    	
    	System.out.println("===5===정상적인 계산식==========>"   );
    }
     
    
    

    //문제6  stream 컬렉션 
     
   
     List<Integer>  list =  Arrays.asList(10,20,30,40,50,60);
    
    int sum = list.stream()
           .filter(n -> n>= 20)
           .mapToInt(Integer::intValue)
           .sum();
    
    System.out.println("===문제6===stream 컬렉션==========>" +sum  );
    
    
    /* @RequestParam  와 @PathVariable
    
      
      /products?category=CAT001
      @GetMapping("/products")
       public List<Product> list(
        @RequestParam String category)
      
      /products/P001
      @GetMapping("/products/{prodCd}")
        public Product detail(
        @PathVariable String prodCd) 
      
      */
    
    //문제7  이진검색트리 
    
    int[] arr= {1,2,3,4,5,6,7,8,9};
    
    int target = 7;
    
    int left = 0;
    
    int right = arr.length-1;
    
    while ( left < right ) {
    	
     	int mid =  (left+ right)/2 ;
    	
     	
     	if (  arr[mid]  ==  target ) {
     		
     		 System.out.println(mid);
     		 break;
     	}
    	
     	if (  arr[mid]  < target) {
     		
     		left = mid +1; 
     	} else {
     		
     		right = mid -1;
     	}
     	    	
     	
    }
    
    //문제8 피보나치 수열
    
    int n = 10;
    
    int first = 0;
    
    int second = 1;
    
    for(  int i = 2 ; i < n ; i++) {
    	
    	int next = first + second;
    	
    	System.out.println("===문제8===피보나치 수열=====" + i +"=====>" +next  );
    	
    	first = second;
 
    	second = next;
    	
    	
    }
    
    
    
    
    
    
    
	}
}
