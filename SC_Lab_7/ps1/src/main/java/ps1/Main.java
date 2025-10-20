package ps1;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        List<Tweet> tweets = Arrays.asList(
            new Tweet(1, "alice", "Hello @bob and @charlie", new Date()),
            new Tweet(2, "bob", "Hi @alice", new Date()),
            new Tweet(3, "dave", "@bob you there?", new Date())
        );

        Map<String, Set<String>> graph = SocialNetwork.guessFollowsGraph(tweets);
        List<String> influencers = SocialNetwork.influencers(graph);

        System.out.println("Graph: " + graph);
        System.out.println("Top influencers: " + influencers);
    }
}
