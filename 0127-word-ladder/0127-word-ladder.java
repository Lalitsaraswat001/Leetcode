class Solution {
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {

        int n = beginWord.length();

        HashSet<String> set = new HashSet<>(wordList);

        if (!set.contains(endWord)) {
            return 0;
        }

        Queue<Pair> q = new LinkedList<>();

        q.offer(new Pair(beginWord, 1));
        set.remove(beginWord);

        while (!q.isEmpty()) {
            Pair p = q.poll();

            String s = p.word;
            int val = p.steps;

            if (s.equals(endWord)) {
                return val;
            }

            for (int i = 0; i < n; i++) {
                char c = s.charAt(i);

                for (char j = 'a'; j <= 'z'; j++) {
                    if (c == j) {
                        continue;
                    }

                    char[] arr = s.toCharArray();
                    arr[i] = j;

                    String newWord = new String(arr);

                    if (set.contains(newWord)) {
                        q.offer(new Pair(newWord, val + 1));
                        set.remove(newWord);
                    }
                }
            }
        }
        return 0;
    }

    class Pair {
        String word;
        int steps;

        Pair(String word, int steps) {
            this.word = word;
            this.steps = steps;
        }
    }
}