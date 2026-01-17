package Arrays;

public class ArraysDemo {

    public static void main(String[] args) {

        int[] myArr = new int[5];
        myArr[0] = 98;
        myArr[1] = 125;
        myArr[2] = 9;
        myArr[3] = 1;
        myArr[4] = 58;
        int index = 2;

        System.out.println(myArr[0]);
        System.out.println(myArr[1]);
        System.out.println(myArr[index]);
        System.out.println(myArr[3]);
        System.out.println(myArr[4]);

        int[] myInitializedArr = {98, 125, 9, 1, 58};

        System.out.println("___________________________________________________");

        int i = 0;

        while (i < myArr.length) {
            System.out.println(myArr[i]);
            i++;
        }

        System.out.println("____________________________________________________");

        // 2D Array:

        int[][] arr2d = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};

        int[][] arr2d2 = new int[2][3];

        int x = 0;

        while (x < arr2d.length) {
            int y = 0;
            while (y < arr2d[x].length) {
                System.out.print(arr2d[x][y] + " ");
                y++;
            }
            System.out.println("");
            x++;
        }

    }
}