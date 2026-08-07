package com.office.example;

public class Person {
	
	// 속성
	String name;		// 멤버 변수 or 멤버 필드(전역변수)
	int regNum;			// 멤버 변수 or 멤버 필드(전역변수)
	int setAtrribute  = setData();
			
	int setData() {
		name = "홍길동";
		regNum = 1000;
		
		return 0;
	}
	
	// 기능
	void walk() {
		System.out.println("걷다.");
		
		int regNum;		// 함수 내에서만 쓰는변수(지역변수)
	}
	
	void walkForEng() {
		System.out.println("walk");
	}
	
	void run() {
		
	}

}
