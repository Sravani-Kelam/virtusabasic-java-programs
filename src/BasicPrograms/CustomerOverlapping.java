package BasicPrograms;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

public class CustomerOverlapping {
    public static void main(String args[]) {
        int arr1[] = {1023, 1045, 1088, 1120, 1201};
        int arr2[] = {1070, 1088, 1155, 1023, 1199};

//        ArrayList<Integer> arrayList = new ArrayList<>();
//        for (int[] b = arr1; b < arr1.length; b++) ;
//        for (int[] b = arr2; b < arr2.length; b++) {
//            if (arr1 == arr2) {
//                System.out.println("common elements:" + b);
//            }
//        }
//    }
//}

        Set<Integer> b = new HashSet<>();
        for (int a : arr1) {
            b.add(a);
        }
        Set<Integer> c = new HashSet<>();
        for (int a : arr2) {
            if (b.contains(a)) {
                c.add(a);
            }
            System.out.println("common elements are:"  +c);
        }
    }
}
