class Pair {
    int freq;
    char ch;

    Pair(int freq, char ch) {
        this.freq = freq;
        this.ch = ch;
    }
}

class Solution {

    public String reorganizeString(String s) {

        int[] freq = new int[26];

        for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i) - 'a']++;

            if (freq[s.charAt(i) - 'a'] > (s.length() + 1) / 2) {
                return "";
            }
        }

        PriorityQueue<Pair> pq = new PriorityQueue<>((a, b) -> b.freq - a.freq);
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < 26; i++) {
            if (freq[i] > 0) {
                pq.add(new Pair(freq[i], (char) (i + 'a')));
            }
        }

        while (pq.size() >= 2) {
            Pair p1 = pq.poll();
            sb.append(p1.ch);
            p1.freq--;

            Pair p2 = pq.poll();
            sb.append(p2.ch);
            p2.freq--;

            if (p1.freq > 0) {
                pq.add(new Pair(p1.freq, p1.ch));
            }

            if (p2.freq > 0) {
                pq.add(new Pair(p2.freq, p2.ch));
            }

        }
        if (pq.size() == 1) {
            Pair p = pq.poll();
            sb.append(p.ch);
        }
        return sb.toString();
    }
}