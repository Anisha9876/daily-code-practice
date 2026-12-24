package Java_Revise_Concepts.Session1;

public class CountingFreq {
    public static void main(String[] args) {
        String str="perpendicular";
        int c=1;
        boolean[] visited=new boolean[str.length()];

        for(int m=0;m<str.length();m++){
            if(visited[m]){
                continue;
            }
          for(int k=m+1;k<str.length();k++){
              if(str.charAt(m)==str.charAt(k)){
                 c++;
                 visited[k]=true;
              }
          }

            System.out.println(str.charAt(m)+" "+ c);
          c=1;
        }
    }
}
