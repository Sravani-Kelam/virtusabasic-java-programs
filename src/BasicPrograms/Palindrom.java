package BasicPrograms;

public class Palindrom {
    public static void main(String args[]) {
//        String[] a={"AA11AA","ZX90XZ","CIVIC","LOL","TRUST"};
//        System.out.println("print palindrom");
//        for(String b:a){
//            String c=new StringBuilder(b).reverse().toString();
//            if(b.equals(c)){
//                System.out.println(b);
//            }
//        }

        String[] a = {"AVI", "AJJU", "SRIRS", "MIHIM", "LAAL"};
        System.out.println("palindrom");
        for (String b : a) {
            String c = new StringBuilder(b).reverse().toString();
            if (b.equals(c)) {
                System.out.println(b);
            }
        }
    }
}
