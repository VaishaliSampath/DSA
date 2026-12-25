class Solution {
    public String getHint(String secret, String guess) {
        int a = 0, b = 0;
        int len = secret.length();

        Map<Integer, Character> mp1 = new HashMap<>();
        Map<Integer, Character> mp2 = new HashMap<>();

        boolean[] vis1 = new boolean[len];
        boolean[] vis2 = new boolean[len];

        for (int i = 0; i < len; i++) {
            mp1.put(i, secret.charAt(i));
            mp2.put(i, guess.charAt(i));
        }

        // Find Bulls
        for (int i = 0; i < len; i++) {
            if (mp1.get(i).equals(mp2.get(i))) {
                a++;
                vis1[i] = true;
                vis2[i] = true;
            }
        }

        // Find Cows
        for (int i = 0; i < len; i++) {

            if (vis2[i]) continue;

            for (int j = 0; j < len; j++) {

                if (!vis1[j] && i != j &&
                    mp2.get(i).equals(mp1.get(j))) {

                    b++;
                    vis1[j] = true;
                    vis2[i] = true;
                    break;
                }
            }
        }

        return a + "A" + b + "B";
    }
}