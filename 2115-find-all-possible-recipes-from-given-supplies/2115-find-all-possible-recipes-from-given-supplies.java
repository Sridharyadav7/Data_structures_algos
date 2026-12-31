class Solution {
    public List<String> findAllRecipes(String[] recipes, List<List<String>> ingredients, String[] supplies) {
        Map<String, Set<String>> map = new HashMap<>();
        Queue<String> que = new ArrayDeque<>();
        Set<String> processed = new HashSet<>();

        for (int i = 0; i < recipes.length; i++) {
            map.put(recipes[i], new HashSet<>());

            for (String ing: ingredients.get(i)) {
                map.get(recipes[i]).add(ing);
            }
        }

        List<String> res = new ArrayList<>();

        for (String s: supplies) {
            que.add(s);
        }

        while (!que.isEmpty()) {
            String ing = que.poll();

            for (String key: map.keySet()) {
                if (map.get(key).contains(ing)) {
                    Set<String> currSet = map.get(key);

                    currSet.remove(ing);

                    if (currSet.size() == 0) {
                        res.add(key);

                        if (!processed.contains(key)) {
                            processed.add(key);
                            que.add(key);
                        }
                    }
                }
            }
        }

        return res;
    }
}