package unit3;

import java.util.*;

public class ArrayList2 {
    public static void main(String[] args) {
        ArrayList<String> products = new ArrayList<>();
        System.out.print("Enter the number of products : ");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for(int i=0;i<n;i++){
            products.add(sc.next());
        }
//        for (String i : products){
//            System.out.println(i);
//        }
        Collections.sort(products);
        Iterator it = products.iterator();
        while(it.hasNext()){
            System.out.println(it.next());
        }
        products.add(1,"papaya");
        System.out.println(products.get(1));
    }
}
