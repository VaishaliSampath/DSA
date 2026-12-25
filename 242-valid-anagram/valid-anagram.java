class Solution {
    public boolean isAnagram(String s, String t) {

        int l1 = s.length();
        int l2 = t.length();
        
        if(l1>l2) return false;

        char[] a = s.toCharArray();
        char[] b = t.toCharArray();

        Arrays.sort(a);
        Arrays.sort(b);

        return Arrays.equals(a,b);

    }
}