//package Collection;
//
//public class MyListAmal {
//
//    private int size;
//    private int[] elements;
//
//    public MyListAmal() {
//        size = 0;
//        elements = new int[2];
//    }
//
//    void addElement(int element) {
//        if (size == elements.length) {
//            int[] newElements = new int[elements.length * 2];
//
//            for (int i = 0; i < elements.length; i++) {
//                newElements[i] = elements[i];
//            }
//
//            elements = newElements;
//        }
//
//        elements[size] = element;
//        size++;
//    }
//
//    int get(int index) {
//        if (index < 0 || index >= size) {
//            System.out.println("Index out of bounds");
//            return -1;
//        }
//        return elements[index];
//    }
//
//    void printList() {
//        for (int i = 0; i < size; i++) {
//            System.out.print(elements[i] + " ");
//        }
//        System.out.println();
//    }
//}
