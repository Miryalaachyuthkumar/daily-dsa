class Solution {
    public String replaceDigits(String s) {
        String a = "";
        for(int i = 0;i<s.length();i++)
        {
            if(i%2 == 0)
            {
                a+=s.charAt(i);
            }
            else
            {
                char x = (char)(s.charAt(i-1)+s.charAt(i)-'0');
                a+=x;
            }
        }
        return a;
    }
}