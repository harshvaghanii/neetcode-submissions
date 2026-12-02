class Twitter {
    int interval;
    List<Tweet> tweets;
    Map<Integer, Set<Integer>> map;

    public Twitter() {
        this.tweets = new ArrayList<>();
        this.map = new HashMap<>();
    }

    public void postTweet(int userId, int tweetId) {
        this.tweets.add(new Tweet(userId, tweetId, this.interval));
        this.interval += 1;
    }

    public List<Integer> getNewsFeed(int userId) {
        PriorityQueue<Tweet> minHeap = new PriorityQueue<Tweet>((a, b) -> a.time - b.time);
        Set<Integer> relevant = new HashSet<>();
        relevant.add(userId);
        List<Integer> res = new ArrayList<>();
        for (int followeeId : this.map.keySet()) {
            Set<Integer> set = map.get(followeeId);
            if (set.contains(userId))
                relevant.add(followeeId);
        }

        for (Tweet tweet : this.tweets) {
            if (!relevant.contains(tweet.userID))
                continue;
            if (minHeap.size() < 10) {
                minHeap.offer(tweet);
            } else {
                if (tweet.time > minHeap.peek().time) {
                    minHeap.poll();
                    minHeap.offer(tweet);
                }
            }
        }
        while (!minHeap.isEmpty()) {
            res.add(minHeap.poll().tweetID);
        }
        Collections.reverse(res);
        return res;
    }

    public void follow(int followerId, int followeeId) {
        if (!map.containsKey(followeeId)) {
            map.put(followeeId, new HashSet<>());
        }
        map.get(followeeId).add(followerId);
    }

    public void unfollow(int followerId, int followeeId) {
        if (!map.containsKey(followeeId) || !map.get(followeeId).contains(followerId))
            return;
        map.get(followeeId).remove(followerId);
    }
}

class Tweet {
    int userID;
    int tweetID;
    int time;

    public Tweet(int userID, int tweetID, int time) {
        this.userID = userID;
        this.tweetID = tweetID;
        this.time = time;
    }
}