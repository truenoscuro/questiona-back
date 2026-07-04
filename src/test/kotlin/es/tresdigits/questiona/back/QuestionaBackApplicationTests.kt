package es.tresdigits.questiona.back

import org.hibernate.validator.internal.util.Contracts.assertTrue
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.security.crypto.password.PasswordEncoder

@SpringBootTest
class QuestionaBackApplicationTests {

    @Test
    fun contextLoads() = Unit

    @Test
    fun `encoded password`(
        @Autowired passwordEncoder: PasswordEncoder
    ){
        val encoded = passwordEncoder.encode("admin123")
        println(encoded)
        val isCorrect = passwordEncoder.matches("admin123", encoded)
        assertTrue(isCorrect)
    }
}
