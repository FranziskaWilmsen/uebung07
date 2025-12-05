package h2;

public class H2_main {

    public static void main(String[] args) {
        
        int[] a = {2, 7, 1, 9};
        int[] b = {2, 7, 1, 9};
        int start = 3;
        int end = 2;

        
        int[] result = change(a, b, start, end);

        
        print(result);
    }


    public static int[] change(int[] a, int[] b, int start, int end) {

        
        if (end <= start) {
            return new int[0];
        }


        boolean gleich = sameContent(a, b);

      
        if (!gleich) {
            return copyArray(a);
        }

        
        int[] sortiert = copyArray(a);
        sort(sortiert);

        int length = end - start;
        int[] result = new int[length];

        for (int i = 0; i < length; i++) {
            result[i] = sortiert[start + i];
        }

        return result;
    }



    private static int[] copyArray(int[] arr) {
        int[] kopie = new int[arr.length];
        for (int i = 0; i < arr.length; i++) {
            kopie[i] = arr[i];
        }
        return kopie;
    }

    private static boolean sameContent(int[] a, int[] b) {
        if (a.length != b.length) return false;
        for (int i = 0; i < a.length; i++) {
            if (a[i] != b[i]) return false;
        }
        return true;
    }

    
    private static void sort(int[] arr) {
        boolean getauscht = true;
        while (getauscht) {
            getauscht = false;
            for (int i = 0; i < arr.length - 1; i++) {
                if (arr[i] > arr[i + 1]) {
                    int zwischenwert = arr[i];
                    arr[i] = arr[i + 1];
                    arr[i + 1] = zwischenwert;
                    getauscht = true;
                }
            }
        }
    }

    private static void print(int[] arr) {
        System.out.print("[");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]);
            if (i < arr.length - 1) System.out.print(", ");
        }
        System.out.println("]");
    }
}
