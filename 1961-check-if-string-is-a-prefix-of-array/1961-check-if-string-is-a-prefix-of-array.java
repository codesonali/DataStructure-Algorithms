class Solution {
    public boolean isPrefixString(String s, String[] words) {
        String full = "";

        for (String word : words) {
            full = full + word;

            if (full.equals(s)) {
                return true;
            }

            if (full.length() > s.length()) {
                return false;
            }
        }

        return false;
    }
}
// class Solution {
//     public boolean isPrefixString(String s, String[] words) 
//     {
//         StringBuilder str1=new StringBuilder(s);
//         StringBuilder str2=new StringBuilder();
        
//         for(int i=0;i<words.length;i++)
//         {
//             str2.append(words[i]);
//             if(str1.compareTo(str2)==0)
//                 return true;
//         }
//         return false;
//     }
// }