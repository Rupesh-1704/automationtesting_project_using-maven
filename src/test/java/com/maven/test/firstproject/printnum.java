package com.maven.test.firstproject;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class printnum {

@Parameters({"S"})	
@Test(groups="smoketesting")
void display(int num) {
	System.out.println("Num is : "+num);
}
}
