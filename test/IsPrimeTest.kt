import com.wacanabelaka.coba_app.calculator.PrimeChecker
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test

class IsPrimeTest {

    private val checker = PrimeChecker(1)

    @Test
    fun `Test 1 in not prime`() {
        val result = checker.isPrime()

        assertFalse(result)
    }

    @Test
    fun `Test 2 is prime`() {
        checker.number = 2
        val result = checker.isPrime()

        assertTrue(result)
    }

    @Test
    fun `Test 3 is prime`() {
        checker.number = 3
        val result = checker.isPrime()

        assertTrue(result)
    }

    @Test
    fun `Test 4 is not prime`() {
        checker.number = 4
        val result = checker.isPrime()

        assertFalse(result)
    }

    @Test
    fun `Test 37 is prime`() {
        checker.number = 37
        val result = checker.isPrime()

        assertTrue(result)
    }

    @Test
    fun `Test 29 is prime`() {
        checker.number = 29
        val result = checker.isPrime()

        assertTrue(result)
    }
}