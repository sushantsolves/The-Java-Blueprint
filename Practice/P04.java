import java.util.Scanner;

class P04{
    static boolean isPalindrome(String s, int start, int end){
        if(start>=end){
            return true;
        }
        if(s.charAt(start) != s.charAt(end)){
            return false;
        }

        return isPalindrome(s, start+1, end-1); 
    }


    static void Reverse(String s, int index){
        if(index<0){
            return;
        }

        System.out.print(s.charAt(index));
        Reverse(s,index-1);
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();

        if(isPalindrome(str, 0, str.length()-1)){
            System.out.println("String is Palindrome");
        }
        else{
            System.out.println("String is not Palindrome");
        }

        Reverse(str, str.length()-1);

        sc.close();
    }
}