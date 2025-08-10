package com.wacanabelaka.coba_app.handlers

import com.wacanabelaka.coba_app.calculator.PrimeChecker
import com.wacanabelaka.coba_app.*
import com.wacanabelaka.coba_app.interfaces.HandlerInterface

class PrimeCheckerHandler : HandlerInterface {
    var number: Int? = null

    override fun handle(): Unit {
        println("${yellow}This is prime checker. Please input a number then enter to check.")


        val input = readln()

        number = input.toIntOrNull()

        if (number === null) {
            println("${bold}${red}Your input was not a number!${reset}")
            return
        }

        val checker = PrimeChecker(number!!)
        val isPrime: Boolean = checker.isPrime()

        if (isPrime) {
            println("${bold}${green}$number is prime number!${reset}")
            return
        }

        println("${bold}${red}$number is not prime number!${reset}")
    }
}