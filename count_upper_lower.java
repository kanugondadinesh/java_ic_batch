public class count_upper_lower {
    public static void main(String[] args) {
        String str = "Java Programing Is Verry Hard to leren ";
        int upper =0,lower=0;
        for (char ch :str.toCharArray()){
            if (Character.isUpperCase(ch))upper++;
            else if (Character.isLowerCase(ch))lower++ ;

            }
        System.out.println(upper+"  "+lower);

    }
}
