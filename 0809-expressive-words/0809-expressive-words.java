class Solution {
    public int expressiveWords(String s, String[] words) {
        int len = words.length;
        Map<Character, Integer> map = new LinkedHashMap<>();

        for (char c: s.toCharArray()) {
            map.put(c, map.getOrDefault(c, 0) + 1);
        }

        int res = 0;
        int cnt = 0;

        for (int i = 0; i < len; i++) {
            String curr = words[i];
            int currCnt = 0;
            int ind1 = 0;
            int ind2 = 0;
            boolean isStretchy = true;
            
            while (ind1 < s.length() && ind2 < curr.length()) {
                if (s.charAt(ind1) == curr.charAt(ind2)) {
                    char currChar = s.charAt(ind1);
                    cnt = 0;
                    currCnt = 0;

                    while (ind1 < s.length() && s.charAt(ind1) == currChar) {
                        cnt++;
                        ind1++;
                    }

                    while (ind2 < curr.length() && curr.charAt(ind2) == currChar) {
                        currCnt++;
                        ind2++;
                    }

                    if (cnt < currCnt) {
                        isStretchy = false;
                        break;
                    }

                    if (currCnt < cnt) {
                        if (cnt < 3) {
                            isStretchy = false;
                            break;
                        }
                    }

                }
                else {
                    isStretchy = false;
                    break;
                }
            }
            if (ind1 < s.length() || ind2 < curr.length()) {
                isStretchy = false;
            }

            if (isStretchy) {
                res += 1;
            }
        }

        return res;
    }
}