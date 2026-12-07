


class Tweet {
    int tweetId;
    int time;
    Tweet next;

    Tweet(int tweetId, int time, Tweet next) {
        this.tweetId = tweetId;
        this.time = time;
        this.next = next;
    }
}

class Twitter {

    // User -> Latest tweet
    Map<Integer, Tweet> tweets;

    // User -> Followed users
    Map<Integer, Set<Integer>> following;

    int time;

    // Constructor
    public Twitter() {
        tweets = new HashMap<>();
        following = new HashMap<>();
        time = 0;
    }

    // Post Tweet
    public void postTweet(int userId, int tweetId) {

        Tweet newTweet = new Tweet(
            tweetId,
            time++,
            tweets.get(userId)
        );

        tweets.put(userId, newTweet);
    }

    // Get News Feed
    public List<Integer> getNewsFeed(int userId) {

        PriorityQueue<Tweet> maxHeap =
            new PriorityQueue<>(
                (a, b) -> Integer.compare(b.time, a.time)
            );

        List<Integer> result = new ArrayList<>();

        // Add user's own latest tweet
        if (tweets.containsKey(userId)) {
            maxHeap.add(tweets.get(userId));
        }

        // Add latest tweet of every followed user
        Set<Integer> users = following.getOrDefault(
            userId, new HashSet<>()
        );

        for (int followee : users) {
            if (tweets.containsKey(followee)) {
                maxHeap.add(tweets.get(followee));
            }
        }

        // Get latest 10 tweets
        while (!maxHeap.isEmpty() && result.size() < 10) {

            Tweet t = maxHeap.poll();

            result.add(t.tweetId);

            if (t.next != null) {
                maxHeap.add(t.next);
            }
        }

        return result;
    }

    // Follow
    public void follow(int followerId, int followeeId) {

        following.putIfAbsent(
            followerId, new HashSet<>()
        );

        following.get(followerId).add(followeeId);
    }

    // Unfollow
    public void unfollow(int followerId, int followeeId) {

        if (following.containsKey(followerId)) {
            following.get(followerId).remove(followeeId);
        }
    }
}
