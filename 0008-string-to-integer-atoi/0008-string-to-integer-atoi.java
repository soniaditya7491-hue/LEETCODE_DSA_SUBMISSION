class Solution {
    private boolean isDigit(char x)
    {
        if(x>='0' && x<='9')
        {
            return true;
        }
        return false;
    }
    public int myAtoi(String s)
    {
        s = s.trim();
        if(s.isEmpty())
        {
            return 0;
        }
        long total=0;
        int numType=1;
        int i=0;
        if(s.charAt(0)=='+'||s.charAt(0)=='-')
        {
            if(s.charAt(0)=='-'){numType=-1;}
            i++;
        }
        for(;i<s.length();i++)
        {
          
            if(isDigit(s.charAt(i)))
            {
                int num=s.charAt(i)-'0';
                total=total*10+num;

                if (numType == 1 && total > Integer.MAX_VALUE) {
                    return Integer.MAX_VALUE;
                }
                if (numType == -1 && (-1*total) < Integer.MIN_VALUE) {
                    return Integer.MIN_VALUE;
                }

            }
            else{

                break;
            }

        }
        
        return (int)total * numType;     
    }
}