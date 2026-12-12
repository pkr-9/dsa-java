public class TestHelper {

    public static void assertEquals(int expected, int actual) {

        if (expected != actual) {
            throw new AssertionError(
                "Expected: " + expected +
                ", Actual: " + actual
            );
        }
    }

    public static void assertTrue(boolean condition) {

        if (!condition) {
            throw new AssertionError("Condition is false");
        }
    }
}