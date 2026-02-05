import java.sql.SQLOutput;

public class replace_all_vowels {
    public static void main(String[] args) {
        String s="Beautiful";
        String sr=s.replaceAll("[aeiouAEIOU]","*");
        System.out.println(sr);
    }
}
