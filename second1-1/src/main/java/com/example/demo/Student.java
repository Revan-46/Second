package com.example.demo;
import org.springframework.stereotype.Component;

@Component
public class Student {
	ElecDevice ref;
	
		void study() {
			System.out.println("Student is studying");
		}
		
		void useDevice() {
			ref.useDevice();
		}

		public Student(ElecDevice ref) {
			super();
			this.ref = ref;
		}
		
		
		
}