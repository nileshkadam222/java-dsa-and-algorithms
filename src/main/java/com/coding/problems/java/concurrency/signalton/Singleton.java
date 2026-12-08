package com.coding.problems.java.concurrency.signalton;


//Egar initalization
public class Singleton {
	private static Singleton instance = new Singleton();
	
	private Singleton() {
	}
	
	public static Singleton getInstance() {
		return instance;
	}
}
