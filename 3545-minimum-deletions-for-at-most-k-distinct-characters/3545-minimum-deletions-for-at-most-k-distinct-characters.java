class Solution {
    public int minDeletion(String s, int k) {
        int len = s.length();
        Map<Character, Integer> map = new HashMap<>();

        for (char c: s.toCharArray()) {
            map.put(c, map.getOrDefault(c, 0) + 1);
        }

        if (map.size() <= k) {
            return 0;
        }

        int removals = map.size() - k;
        PriorityQueue<Pair> pq = new PriorityQueue<>((a, b) -> Integer.compare(a.freq, b.freq));

        for (char key: map.keySet()) {
            pq.add(new Pair(key, map.get(key)));
        }

        int res = 0;

        for (int i = 0; i < removals; i++) {
            res += pq.poll().freq;
        }

        return res;
    }
}

class Pair {
    char c;
    int freq;

    public Pair (char _c, int _freq) {
        this.c = _c;
        this.freq = _freq;
    }
}