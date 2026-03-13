```java
package mindustry.annotations.impl;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AssetsProcessTest {

    @Test
    public void testCapitalize() {
        assertEquals("HelloWorld", AssetsProcess.capitalize("hello_world"));
        assertEquals("HelloWorld", AssetsProcess.capitalize("hello-world"));
        assertEquals("Hello", AssetsProcess.capitalize("hello"));
        assertEquals("HelloWorldTest", AssetsProcess.capitalize("hello_world_test"));
    }

    @Test
    public void testCapitalizeEmpty() {
        assertEquals("", AssetsProcess.capitalize(""));
    }

    @Test
    public void testCapitalizeSingleChar() {
        assertEquals("A", AssetsProcess.capitalize("a"));
    }

    @Test
    public void testCapitalizeAlreadyCapitalized() {
        assertEquals("HelloWorld", AssetsProcess.capitalize("HelloWorld"));
    }
}
```