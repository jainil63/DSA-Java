public class sum {
    public static void main (String[] args) {
        int[] sumval = { 2, 6, 9, 5 };
        int sumelem = 0;
        for (int i = 0; i < sumval.length; i++) {
            sumelem = sumval[i] + sumval[i];
        }
        System.out.println(sumelem);
    }
} 