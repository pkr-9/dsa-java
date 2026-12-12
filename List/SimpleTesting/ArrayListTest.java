public class ArrayListTest {

    public static void main(String[] args) {

        ArrayList1 list = new ArrayList1(0);

        TestHelper.assertTrue(list.isEmpty());

        list.add(10);
        list.add(20);
        list.add(30);

        TestHelper.assertEquals(3, list.size());
        TestHelper.assertEquals(20, list.get(1));

        list.add(1, 99);

        TestHelper.assertEquals(99, list.get(1));
        TestHelper.assertEquals(4, list.size());

        int removed = list.remove(1);

        TestHelper.assertEquals(99, removed);
        TestHelper.assertEquals(20, list.get(1));

        list.reverse();

        TestHelper.assertEquals(30, list.get(0));
        TestHelper.assertEquals(10, list.get(2));

        list.clear();

        TestHelper.assertTrue(list.isEmpty());

        list.reduce();
        list.add(50);

        TestHelper.assertEquals(50, list.get(0));

        // Validate invalid index handling
        boolean exceptionThrown = false;

        try {
            list.get(-1);
        } catch (IndexOutOfBoundsException e) {
            exceptionThrown = true;
        }

        TestHelper.assertTrue(exceptionThrown);

        System.out.println("All ArrayList tests passed.");
    }
}