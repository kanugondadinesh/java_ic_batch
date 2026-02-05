public class non_rep {
    public static void main(String[] args){
        String s= "hello eveery on e my name is dinesh";
        for (int i =0;i<s.length();i++){
            char ch =s.charAt(i);
            if (s.indexOf(ch) == s.lastIndexOf(ch)) {

                System.out.println("first non repeated : "+ch);
                break;
             // String s1="12365489798546313"  ;
              //for (char ch:s1.toCharArray())
              //System.out.println(s1.indexOf(ch)+"   " +s1.lastIndexOf(ch));
            //}
            }


        }
    }
}
