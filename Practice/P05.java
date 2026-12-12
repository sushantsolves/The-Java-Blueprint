// Count vowels and consonants from a string
import java.util.Scanner;

class P05 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();

        int vowel =0;
        int consonant =0;

        for(int i=0; i<str.length(); i++){
            char ch = Character.toLowerCase(str.charAt(i));

            if(ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u'){
                vowel++;
            }
            else if(ch>='a' && ch<='z'){
                consonant++;
            }
        }

        System.out.println("Vowels: "+vowel);
        System.out.println("consonants: "+consonant);
        
        sc.close();
    }
}
