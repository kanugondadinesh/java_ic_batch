import java.util.Scanner;

public class add {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        String a=sc.nextLine();

        String []c=a.split(",");
        int n1= Integer.parseInt(c[0].strip());
        int n2=Integer.parseInt(c[1].strip());
        System.out.println(n1+"+"+n2+"="+(n1+n2));

    }
}
