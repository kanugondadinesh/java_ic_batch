import java.util.Scanner;

public class Reversing_listEle {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        String s=sc.nextLine();
        String []word= s.split(",");
        StringBuilder res= new StringBuilder();
        for (int i = 0; i <word.length; i++){
            String r= new StringBuilder(word[i]).reverse().toString();
            res.append(r);
            if (i<word.length-1) {
                res.append(",");
            }
        }
        System.out.println("output:");
        System.out.println(res.toString());
    }
}
