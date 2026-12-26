package lessons.lesson31.homework

import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.Arguments
import org.junit.jupiter.params.provider.MethodSource

class PhoneNumberFormatterTest {

    @ParameterizedTest
    @MethodSource("phoneNumbers")
    fun shouldFormatPhoneNumber(actual: String, expected: String) {
        val entity = PhoneNumberFormatter()
        assertEquals(expected, entity.formatPhoneNumber(actual))
    }

    @ParameterizedTest
    @MethodSource("invalidPhoneNumbers")
    fun shouldNotFormatInvalidPhoneNumber(number: String) {
        val entity = PhoneNumberFormatter()
        assertThrows<IllegalArgumentException> {
            entity.formatPhoneNumber(number)
        }
    }

    companion object {
        @JvmStatic
        fun phoneNumbers() = listOf(
                arrayOf("8 (922) 941-11-11", "+7 (922) 941-11-11"),
                arrayOf("79229411111", "+7 (922) 941-11-11"),
                arrayOf("+7 922 941 11 11", "+7 (922) 941-11-11"),
                arrayOf("9229411111", "+7 (922) 941-11-11"),
                arrayOf("abc +7 922 941 11 11", "+7 (922) 941-11-11"),
            )

        @JvmStatic
        fun invalidPhoneNumbers() = listOf(
                arrayOf("12345"),
                arrayOf("+1 (922) 941-11-11"),
            )
    }
}