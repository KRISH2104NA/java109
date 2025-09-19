package unit3;

import java.util.ArrayList;

public class ArratList1 {
    public static void main(String[] args) {
        ArrayList<Integer> al = new ArrayList<>();
        al.add(1);
        al.add(2);
        al.add(3);
        al.add(4);
        for( int a: al){
            System.out.println(a);
        }
    }
}
