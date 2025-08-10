package com.wacanabelaka.coba_app.calculator

import com.wacanabelaka.coba_app.interfaces.AreaCalculator
import kotlin.math.PI

class CircleArea(val radius: Number): AreaCalculator {

    override fun calculate(): Number {
        return PI * radius.toDouble() * radius.toDouble();
    }
}