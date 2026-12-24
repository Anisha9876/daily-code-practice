package Java_Revise_Concepts.Session1;

public class RemoveDuplicates {
    public static void main(String[] args) {
        String str="anniishaaa";
        String res="";
        res=res+str.charAt(0);
        boolean p=false;
        for(int i=0;i<str.length();i++){
            for(int j=0;j<res.length();j++) {
                if (str.charAt(i) == res.charAt(j)) {
                    p = true;
                    break;
                }
            }
             if(!p){
                res=res+str.charAt(i);
            }
             p=false;
        }
        System.out.println(res);
    }
}
