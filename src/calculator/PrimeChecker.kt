package com.wacanabelaka.coba_app.calculator

import kotlin.math.sqrt

class PrimeChecker(var number: Int) {
    /**
     * Function for checking whether a number is prime number or not
     *
     * @return Boolean
     */
    fun isPrime(): Boolean {
        if (number <= 1) {
            return false
        }

        if (number <= 3) {
            return true
        }

        if (number % 2 == 0 || number % 3 == 0) {
            return false
        }

        val limit: Int = sqrt(number.toDouble()).toInt()
        var i = 5

        while (i <= limit) {
            if (number % i == 0 || number % (i+2) == 0 ) {
                return false
            }

            i += 6
        }

        return true
    }
}