package com.wacanabelaka.coba_app

import com.wacanabelaka.coba_app.handlers.CircleAreaHandler
import com.wacanabelaka.coba_app.handlers.PrimeCheckerHandler
import com.wacanabelaka.coba_app.interfaces.HandlerInterface

const val red = "\u001B[31m"
const val green = "\u001B[32m"
const val yellow = "\u001B[33m"
const val reset = "\u001B[0m"
const val bold = "\u001B[1m"
var isRunning = true

fun main() {
    var handler: HandlerInterface

    while (isRunning) {
        println("Math calculator, what I should calculate?")
        println("   1. Prime number checker")
        println("   2. Circle area calculator")
        println("Type number from list above or type q to quit.")

        val input = readln()

        when (input) {
            "q" -> close()
            "1" -> {
                handler = PrimeCheckerHandler()
                handler.handle()
            }
            "2" -> {
                handler = CircleAreaHandler()
                handler.handle()
            }
            else -> {
                println("${red}${bold}Please input based on options above!${reset}")
                continue
            }
        }
    }
}

fun close() {
    isRunning = false
}