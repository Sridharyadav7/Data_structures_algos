class Solution {
    public int openLock(String[] deadends, String target) {

        if (target.equals("0000")) {
            return 0;
        }
        Set<String> set = new HashSet<>();

        for (String s: deadends) {
            set.add(s);
        }

        if (set.contains("0000")) {
            return -1;
        }

        Set<String> vis = new HashSet<>();
        Queue<String> que = new ArrayDeque<>();
        que.add("0000");
        vis.add("0000");
        int level = 0;

        while (!que.isEmpty()) {
            level += 1;
            int size = que.size();

            for (int itr = 0; itr < size; itr++) {
                String curr = que.poll();
                char arr[] = curr.toCharArray();

                for (int i = 0; i < 4; i++) {
                    char org = arr[i];

                    if (arr[i] == '0') {
                        arr[i] = '9';
                    }
                    else {
                        arr[i] = (char) (arr[i] - 1);
                    }

                    String next = String.valueOf(arr);
                    if (target.equals(next)) {
                        return level;
                    }

                    if (!set.contains(next) && !vis.contains(next)) {
                        vis.add(next);
                        que.add(next);
                    }

                    arr[i] = org;
                    if (arr[i] == '9') {
                        arr[i] = '0';
                    }
                    else {
                        arr[i] = (char) (arr[i] + 1);
                    }
                    next = String.valueOf(arr);
                    if (target.equals(next)) {
                        return level;
                    }

                    if (!set.contains(next) && !vis.contains(next)) {
                        vis.add(next);
                        que.add(next);
                    }
                    
                    arr[i] = org;
                }
            }
        }

        return -1;
    }
}