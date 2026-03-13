```java
package mindustry.annotations.impl;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class StructProcessTest {

    @Test
    public void testVarSizeBoolean() {
        // Assuming Svar is a class with a mirror method that returns a TypeKind
        // and an annotation method that returns a StructField annotation
        Svar var = new Svar(TypeKind.BOOLEAN, null);
        assertEquals(1, StructProcess.varSize(var));
    }

    @Test
    public void testVarSizeByte() {
        Svar var = new Svar(TypeKind.BYTE, null);
        assertEquals(8, StructProcess.varSize(var));
    }

    @Test
    public void testVarSizeShort() {
        Svar var = new Svar(TypeKind.SHORT, null);
        assertEquals(16, StructProcess.varSize(var));
    }

    @Test
    public void testVarSizeFloat() {
        Svar var = new Svar(TypeKind.FLOAT, null);
        assertEquals(32, StructProcess.varSize(var));
    }

    @Test
    public void testVarSizeInt() {
        Svar var = new Svar(TypeKind.INT, null);
        assertEquals(32, StructProcess.varSize(var));
    }

    @Test
    public void testVarSizeChar() {
        Svar var = new Svar(TypeKind.CHAR, null);
        assertEquals(32, StructProcess.varSize(var));
    }

    @Test
    public void testTypeForSizeByte() {
        assertEquals(byte.class, StructProcess.typeForSize(8));
    }

    @Test
    public void testTypeForSizeShort() {
        assertEquals(short.class, StructProcess.typeForSize(16));
    }

    @Test
    public void testTypeForSizeInt() {
        assertEquals(int.class, StructProcess.typeForSize(32));
    }

    @Test
    public void testTypeForSizeLong() {
        assertEquals(long.class, StructProcess.typeForSize(64));
    }

    @Test
    public void testBitString() {
        assertEquals("0b1111000000000000L", StructProcess.bitString(8, 16));
    }

    @Test
    public void testBitStringOffset() {
        assertEquals("0b0000111100000000L", StructProcess.bitString(8, 8, 16));
    }

    private static class Svar {
        private final TypeKind kind;
        private final StructField annotation;

        public Svar(TypeKind kind, StructField annotation) {
            this.kind = kind;
            this.annotation = annotation;
        }

        public TypeKind mirror() {
            return kind;
        }

        public StructField annotation(Class<StructField> clazz) {
            return annotation;
        }
    }

    private static class StructField {
        private final int value;

        public StructField(int value) {
            this.value = value;
        }

        public int value() {
            return value;
        }
    }
}
```