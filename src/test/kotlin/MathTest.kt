import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class MathTest {
    @Test
    fun givenTwoIntegers_whenAdd_thenReturnsSum() {
        assertEquals(5, add(2, 3))
    }
}
