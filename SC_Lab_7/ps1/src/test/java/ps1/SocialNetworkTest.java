package ps1;

import static org.junit.Assert.*;
import java.util.*;
import org.junit.Test;

public class SocialNetworkTest {

    @Test
    public void emptyTweetsShouldGiveEmptyGraph() {
        List<Tweet> tweets = new ArrayList<>();
        Map<String, Set<String>> result = SocialNetwork.guessFollowsGraph(tweets);
        assertTrue(result.isEmpty());
    }

    @Test
    public void tweetsWithoutMentionsShouldGiveEmptyGraph() {
        Tweet t = new Tweet(1, "alice", "good morning everyone", new Date());
        List<Tweet> tweets = Arrays.asList(t);
        Map<String, Set<String>> result = SocialNetwork.guessFollowsGraph(tweets);
        assertTrue(result.isEmpty());
    }

    @Test
    public void singleMentionShouldBeCaptured() {
        Tweet t = new Tweet(1, "alice", "hello @bob!", new Date());
        List<Tweet> tweets = Arrays.asList(t);
        Map<String, Set<String>> result = SocialNetwork.guessFollowsGraph(tweets);
        assertTrue(result.get("alice").contains("bob"));
    }

    @Test
    public void multipleMentionsShouldAllBeCaptured() {
        Tweet t = new Tweet(1, "alice", "talking to @bob and @charlie today", new Date());
        List<Tweet> tweets = Arrays.asList(t);
        Map<String, Set<String>> result = SocialNetwork.guessFollowsGraph(tweets);
        assertEquals(new HashSet<>(Arrays.asList("bob", "charlie")), result.get("alice"));
    }

    @Test
    public void multipleTweetsSameUser() {
        Tweet t1 = new Tweet(1, "alice", "hi @bob", new Date());
        Tweet t2 = new Tweet(2, "alice", "hey again @dave", new Date());
        List<Tweet> tweets = Arrays.asList(t1, t2);
        Map<String, Set<String>> result = SocialNetwork.guessFollowsGraph(tweets);
        assertEquals(new HashSet<>(Arrays.asList("bob", "dave")), result.get("alice"));
    }

    @Test
    public void emptyGraphShouldGiveNoInfluencers() {
        Map<String, Set<String>> graph = new HashMap<>();
        assertTrue(SocialNetwork.influencers(graph).isEmpty());
    }

    @Test
    public void singleUserNoFollowersShouldBeEmpty() {
        Map<String, Set<String>> graph = new HashMap<>();
        graph.put("alice", new HashSet<>());
        assertTrue(SocialNetwork.influencers(graph).isEmpty());
    }

    @Test
    public void singleInfluencerShouldAppear() {
        Map<String, Set<String>> graph = new HashMap<>();
        graph.put("alice", new HashSet<>(Arrays.asList("bob")));
        assertEquals(Arrays.asList("bob"), SocialNetwork.influencers(graph));
    }

    @Test
    public void multipleInfluencersCheckOrder() {
        Map<String, Set<String>> graph = new HashMap<>();
        graph.put("alice", new HashSet<>(Arrays.asList("bob", "charlie")));
        graph.put("dave", new HashSet<>(Arrays.asList("bob")));
        List<String> inf = SocialNetwork.influencers(graph);
        assertEquals("bob", inf.get(0)); // bob has 2 followers
    }

    @Test
    public void tiedInfluencersShouldBothExist() {
        Map<String, Set<String>> graph = new HashMap<>();
        graph.put("alice", new HashSet<>(Arrays.asList("bob")));
        graph.put("charlie", new HashSet<>(Arrays.asList("dave")));
        List<String> inf = SocialNetwork.influencers(graph);
        assertTrue(inf.contains("bob"));
        assertTrue(inf.contains("dave"));
    }
}
