package Assignment;

public class ToRemoveConsecutiveChracterInAString {
    public static void main(String[] args) {
        
        String str="aabccbbaaccc";
        String b="";
        for(int i=0;i<str.length()-1;i++){
            if(str.charAt(i)!=str.charAt(i+1)){
                b=b+str.charAt(i);
            }
           
        }
        System.out.print(b);
        System.out.print(str.charAt(str.length()-1));

}

}
