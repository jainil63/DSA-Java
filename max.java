public class max {
    public static void main(String[] args) {
        int[] maxnum = { 1, 5, 10, 2, 15, 9 };
        int maxvalue = maxnum[0];
        for (int i = 0; i < maxnum.length; i++) {
            if (maxvalue < maxnum[i]) {
                maxvalue = maxnum[i];
            }
        }
        System.out.println(maxvalue);
            
    }
}