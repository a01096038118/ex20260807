package com.office.example;

import java.lang.reflect.Array;
import java.util.Arrays;

public class ArrayClass {
	
	public static void main(String[] args) {
		
		// 초기화 하지 않은 배열
		int[] nums = new int[5];
		System.out.println("nums: " + nums[0]);
		System.out.println("nums: " + nums[1]);
		System.out.println("nums:ㄴ " + nums[2]);
		
		for (int num: nums) {
			System.out.println("num: " + num);
		}
		
		float[] floats = new float[3];
		for (float f: floats) {
			System.out.println("f: " +f);
		}
		
		boolean[] flags = new boolean[3];
		for (boolean b: flags) {
			System.out.println("b: " + b);
		}
		
		// 배열 복사
		int number1 = 10;
		int number2= 20;
		
		System.out.println("number1: " + number1);
		System.out.println("number2: " + number2);
		
		number2 = number1;
		System.out.println("number2: " + number2);
		
		int[] numbers1 = {10, 20, 30};
		int[] numbers2 = {100, 200, 300};
		System.out.println("numbers1: " + Arrays.toString(numbers1));
		System.out.println("numbers2: " + Arrays.toString(numbers2));
		
		numbers2 = numbers1;
		System.out.println("numbers2: " + Arrays.toString(numbers2));
		System.out.println("numbers1 ADDR: " + numbers1);
		System.out.println("numbers2 ADDR: " + numbers2);
		
		numbers2[2] = 999;
		System.out.println(numbers1[2]);
		
		// 배열삭제
		int[] scores = {80, 90, 100};
		System.out.println(Arrays.toString(scores));		// [80, 90, 100]
		System.out.println(scores);							// [I@b065c63 -> 메모리주소

		scores = null;
		System.gc();										// 강제 실행 요청
		System.out.println(scores);							// null
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
