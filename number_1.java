public class number_1 {
    public static void main(String[] args) {
        int[]num={10,20,62,30,21,57};
        int max=0;
        for (int i :num){
            if (i>max){
                max=i;
            }
        }
        System.out.println(max);
    }
}
