import java.util.Scanner;

public class freqvowandconsleetcode {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        int n = s.length();
        int ans = freque(s, n);
        System.out.println(ans);
    }
    public static int freque(String s, int n){
        int freq[] = new int[26];
        for(int i =0; i<n; i++){
            char ch = s.charAt(i);
            freq[ch - 'a']++;
        }
        int vow = 0;
        int cons = 0;

        for(int i =0; i<26;i++){
            if(freq[i]>0){
                char ch = (char)(i+'a');

                if(ch =='a' || ch == 'e' || ch =='i' || ch =='o' || ch=='u'){
                    if(freq[i]>vow){
                        vow=freq[i];
                    }
                }
                else{
                    if(freq[i]>cons){
                        cons=freq[i];
                    }
                }
            }
        }
        return vow+cons;
    }
}
