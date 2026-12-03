package ConvertBase;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class BaseConverterTest {

    @Test
    public void convertNumberBeyondBase10ThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> BaseConverter.convert(5, 11, 4));
    }

    @Test
    void convertNumberInBase10ToBaseThatIsBeyond10ThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> BaseConverter.convert(5, 10, 11));
    }

    @Test
    void convertNumberInBaseLessThan2ThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> BaseConverter.convert(5, 1, 4));
    }
}