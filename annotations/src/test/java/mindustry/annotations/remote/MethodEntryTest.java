```java
package mindustry.annotations.remote;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MethodEntryTest {

    @Test
    public void testHashCode() {
        MethodEntry entry1 = new MethodEntry("class1", "method1", "packet1", Loc.client, Variant.one, Loc.client, false, false, 1, null, null);
        MethodEntry entry2 = new MethodEntry("class1", "method1", "packet1", Loc.client, Variant.one, Loc.client, false, false, 1, null, null);
        assertEquals(entry1.hashCode(), entry2.hashCode());
    }

    @Test
    public void testHashCodeDifferentMethods() {
        MethodEntry entry1 = new MethodEntry("class1", "method1", "packet1", Loc.client, Variant.one, Loc.client, false, false, 1, null, null);
        MethodEntry entry2 = new MethodEntry("class1", "method2", "packet1", Loc.client, Variant.one, Loc.client, false, false, 1, null, null);
        assertNotEquals(entry1.hashCode(), entry2.hashCode());
    }

    @Test
    public void testEquals() {
        MethodEntry entry1 = new MethodEntry("class1", "method1", "packet1", Loc.client, Variant.one, Loc.client, false, false, 1, null, null);
        MethodEntry entry2 = new MethodEntry("class1", "method1", "packet1", Loc.client, Variant.one, Loc.client, false, false, 1, null, null);
        assertNotEquals(entry1, entry2); // Note: equals is not overridden in MethodEntry
    }

    @Test
    public void testToString() {
        MethodEntry entry = new MethodEntry("class1", "method1", "packet1", Loc.client, Variant.one, Loc.client, false, false, 1, null, null);
        assertNotNull(entry.toString());
    }
}
```