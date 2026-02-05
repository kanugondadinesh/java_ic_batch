public class number_2 {
    public static void main(String[] args) {
        int[]num={10,20,62,30,21,57,1};
        int min=num[0];
        for (int i :num){
            if (i<min){
                min=i;
            }
        }
        System.out.println(min);
    }
}
