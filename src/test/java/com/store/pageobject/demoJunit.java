package com.store.pageobject;

import static org.testng.Assert.assertEquals;

import org.junit.jupiter.api.Test;

public class demoJunit {

	@Test
	public void demo()
	{
		int a=30;
		int b=30;
//		int c=a+b;
//		
//		System.out.println(c);
	
		assertEquals(a,b,"Pass");
		 
	} 	
}
