
class Solution {
    public String[] findWords(String[] words) {
        String row1 = "qwertyuiop";
        String row2 = "asdfghjkl";
        String row3 = "zxcvbnm";

        ArrayList<String> list = new ArrayList<>();

        for (String word : words) {
            String s = word.toLowerCase();

            boolean r1 = true, r2 = true, r3 = true;

            for (int i = 0; i < s.length(); i++) {
                char ch = s.charAt(i);

                if (row1.indexOf(ch) == -1)
                    r1 = false;

                if (row2.indexOf(ch) == -1)
                    r2 = false;

                if (row3.indexOf(ch) == -1)
                    r3 = false;
            }

            if (r1 || r2 || r3) {
                list.add(word);
            }
        }

        return list.toArray(new String[0]);
    }
}
