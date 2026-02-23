package com.ak.java18.classes;

public non-sealed class ExhaustiveSwtichDemo implements SealedInterface{

	record Circle(double r) implements SealedInterface {}
	record Square(double s) implements SealedInterface {}

	double area(SealedInterface shape) {
	    return switch (shape) {
	        case Circle c -> Math.PI * c.r() * c.r();
	        case Square s -> s.s() * s.s();
	        case ExhaustiveSwtichDemo d -> 0.0; // no need of default because we have provided all possibilities
	    };
	}
	public static void main(String args[]) {
		
	}
}
