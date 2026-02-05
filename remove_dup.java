import java.util.HashMap;

public class remove_dup {
    public static void main(String[] args){
        String s= "hello eveery on e my name is dinesh";
        String v="";
        for (int i =0;i<s.length();i++){
            if (v.indexOf(s.charAt(i))==-1)
                v+=s.charAt(i);
        }
        System.out.println(v);

    }
}
