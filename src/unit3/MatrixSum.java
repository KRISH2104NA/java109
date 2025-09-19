package unit3;

import java.util.*;

public class MatrixSum {
    public static void main(String[] args) {
        int a[][] = new int [2][4];
        int b[][] = new int [2][4];
        int c[][] = new int [2][4];

        Scanner sc = new Scanner(System.in);
        for(int i = 0 ; i < a.length; i++){
            for ( int j = 0 ; j< a[i].length; j++){
                a[i][j] = sc.nextInt();
            }
        }
        System.out.println("ahhahahhah");
        for(int i = 0 ; i < b.length; i++){
            for ( int j = 0 ; j< b[i].length; j++){
                b[i][j] = sc.nextInt();
            }
        }
        for(int i = 0 ; i < b.length; i++){
            for ( int j = 0 ; j< b[i].length; j++){
                c[i][j] = a[i][j] + b[i][j];
                System.out.print(c[i][j]+" " );
            }
            System.out.println(" ");
        }
    }


}
