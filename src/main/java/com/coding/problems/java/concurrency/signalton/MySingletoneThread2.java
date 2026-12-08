package com.coding.problems.java.concurrency.signalton;

import com.coding.problems.java.streams.Design.signalton.BillPughSingletoneClass;

public class MySingletoneThread2 extends Thread{
	
	@Override
	public void run() {
		BillPughSingletoneClass c = BillPughSingletoneClass.getInstance();
		try {
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		System.out.println("Thread Name :" +Thread.currentThread().getName() +" : "+c.hashCode());
	}
}
