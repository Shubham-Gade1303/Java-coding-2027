package January2027.DSA;
public class SecondLargestDigitInString{
    public int secondLargeDigit(String s){
        int max=-1;
        int second=-1;
        for(char ch : s.toCharArray()){
            if(Character.isDigit(ch)){
                int digit = ch -'0';

                if(digit>max){
                    second=max;
                    max= digit;
                }
                else if(digit < max && digit >second){
                    second = digit;
                }
            }
        }
        return second;
    }


    public static void main(String[] args) {
        String s =  "dfa12321afd";

        SecondLargestDigitInString obj = new SecondLargestDigitInString();
        int result = obj.secondLargeDigit(s);
        System.out.println("Output: "+ result);
    }
}