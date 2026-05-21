import com.example.springproject.service.PrimeNumbers;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;


public class PrimeNumbersTest {

    private PrimeNumbers primeNumbers;

    @BeforeEach
    void setup(){
        primeNumbers = new PrimeNumbers();
    }

    @Test
    void returnTrueForPrimeNumbers(){
         assertTrue(primeNumbers.checkPrime(2));
         assertTrue(primeNumbers.checkPrime(3));
    }

    @Test
    void returnFalseForNonPrimeNumbers(){
        assertFalse(primeNumbers.checkPrime(4));
        assertFalse(primeNumbers.checkPrime(8));
    }
}
