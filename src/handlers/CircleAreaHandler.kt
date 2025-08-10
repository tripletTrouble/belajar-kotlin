package com.wacanabelaka.coba_app.handlers

import com.wacanabelaka.coba_app.calculator.CircleArea
import com.wacanabelaka.coba_app.green
import com.wacanabelaka.coba_app.interfaces.HandlerInterface
import com.wacanabelaka.coba_app.reset
import com.wacanabelaka.coba_app.yellow

class CircleAreaHandler: HandlerInterface {
    var radius: Number = 0
    override fun handle() {
        println("${yellow}This is circle area calculator. Please input the radius then enter to check.")


        val input = readln().toIntOrNull()

        if (input === null) {
            println("Please input a valid radius")
        }

        radius = input!!.toDouble()

        val areaCalculator = CircleArea(radius)
        val result = areaCalculator.calculate()

        println("${green}The area of your circle is $result${reset}")
        return
    }
}