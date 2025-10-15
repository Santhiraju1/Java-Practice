package StringPractice;
public class Banana {
    public int solution(String s){
        int countB=0,countA=0,countN=0;

        for(char c:s.toCharArray()) {
            if (c == 'B') {
                countB++;
            }else if(c == 'A'){
                countA++;
            }else if(c == 'N'){
                countN++;
            }
        }
        int BananaCount=Math.min(countB,Math.min(countA/3,countN/2));
       return BananaCount<0 ? -1 : BananaCount;
    }
}
