class Str {
    public static void main(String args[]) {
        String Str1 = "abcd";
        String Str2 = "ba";   // corrected

        int i = 0, j = 0;

        while(i < Str1.length() && j < Str2.length()) {
            if(Str1.charAt(i) == Str2.charAt(j)) {
                j++;
            }
            i++;
        }

        if(j == Str2.length())
            System.out.println(Str2 + " is a subsequence");
        else
            System.out.println(Str2 + " is not a subsequence");
    }
}