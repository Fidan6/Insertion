import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class Searching {
    public static void main(String[] args) {
        List<Integer> arrayList = new ArrayList<>();
        List<Integer> linkedList = new LinkedList<>();
        for (int i=0;i<1000000;i++){
            linkedList.add(i);
            arrayList.add(i);

        }

        long start= System.nanoTime();
        arrayList.get(500000);
        long end=System.nanoTime();
        System.out.println("Array list" + (end-start));

        long start1=System.nanoTime();
        linkedList.get(500000);
        long end1=System.nanoTime();
        System.out.println("Link list" + (end1-start1));
    }
}
