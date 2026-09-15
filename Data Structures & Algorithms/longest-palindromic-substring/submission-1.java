class Solution {
    public String longestPalindrome(String s) {
        int resId = 0, resLen = 0;

        for(int i = 0; i < s.length(); i++)
        {
            //odd
            int l = i; int r = i;

            while(l >=0 && r < s.length() && s.charAt(l) == s.charAt(r))
            {
                if((r - l + 1) > resLen)
                {
                    resId = l;
                    resLen = (r - l + 1);
                }
                l--;
                r++;
            }

            //even
            l = i; 
            r = i + 1;

            while(l >=0 && r < s.length() && s.charAt(l) == s.charAt(r))
            {
                if((r - l + 1) > resLen)
                {
                    resId = l;
                    resLen = (r - l + 1);
                }
                l--;
                r++;
            }
        }

        return s.substring(resId, resId + resLen);
    }
}
