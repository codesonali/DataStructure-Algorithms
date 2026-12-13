class Solution
{
    public String replaceDigits(String s) 
    {
        StringBuilder str=new StringBuilder();
        for(int i=1;i<s.length();i+=2)
        {
            char c=s.charAt(i-1);
            str.append(c);

            int shift = s.charAt(i)-'0';

            char b = (char)(c + shift);
            str.append(b);
        }
        if(s.length() % 2 != 0)
            str.append(s.charAt(s.length()-1));
        return str.toString();
    }
}