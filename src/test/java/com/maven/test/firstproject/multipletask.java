package com.maven.test.firstproject;

import org.testng.annotations.Test;

public class multipletask {
@Test(groups="smoketesting")
void food() {
	System.out.println("Eat the delicious food ");
}
@Test
void fashion() {
	System.out.println("Trends are always fashionable");
}
@Test
void stationary() {
	System.out.println("books at stationary");
}
}
