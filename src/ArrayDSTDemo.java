public class ArrayDSTDemo {
    public static void main(String[] args) {

        ArrayDST array = new ArrayDST();
        array.display();

        System.out.println("array.isEmpty(): " + array.isEmpty());
        System.out.println("array.isFull(): " + array.isFull());

        System.out.println("......................");

        testAddMethod(array, 10);
        testAddMethod(array, 20);
        testAddMethod(array, 30);
        testAddMethod(array, 40);
        testAddMethod(array, 50);

        testDeleteMethod(array, 10);

    }
        private static void testAddMethod(ArrayDST array, int element) {
            System.out.println("array.add(" + element + ") = " + array.add(element));
            array.display();
            System.out.println("array.isEmpty(): " + array.isEmpty());
            System.out.println("array.isFull(): " + array.isFull());
            System.out.println("......................");

        }

        private static void testDeleteMethod(ArrayDST array, int element) {
            System.out.println("array.remove() = " + array.delete(element));
            array.display();
            System.out.println("array.isEmpty(): " + array.isEmpty());
            System.out.println("array.isFull(): " + array.isFull());
            System.out.println("......................");
        }






    }
