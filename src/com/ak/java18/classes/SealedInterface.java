package com.ak.java18.classes;

import com.ak.java18.classes.ExhaustiveSwtichDemo.Circle;
import com.ak.java18.classes.ExhaustiveSwtichDemo.Square;

public sealed interface SealedInterface permits ExhaustiveSwtichDemo, Circle, Square {

}
