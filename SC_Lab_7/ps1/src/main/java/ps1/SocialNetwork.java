package ps1;

import java.util.*;
import java.util.regex.*;

public class SocialNetwork {

    // guessFollowsGraph: makes a map of users -> people they mention (like they follow)
    public static Map<String, Set<String>> guessFollowsGraph(List<Tweet> tweets) {
        Map<String, Set<String>> followsGraph = new HashMap<>();
        Pattern mentionPattern = Pattern.compile("@([A-Za-z0-9_]+)");

        for (Tweet t : tweets) {
            String author = t.getAuthor().toLowerCase();
            Matcher m = mentionPattern.matcher(t.getText());

            while (m.find()) {
                String mentioned = m.group(1).toLowerCase();
                if (!mentioned.equals(author)) { // avoid self mention
                    if (!followsGraph.containsKey(author)) {
                        followsGraph.put(author, new HashSet<>());
                    }
                    followsGraph.get(author).add(mentioned);
                }
            }
        }
        return followsGraph;
    }

    // influencers: returns users sorted by how many followers they have
    public static List<String> influencers(Map<String, Set<String>> followsGraph) {
        Map<String, Integer> followerCount = new HashMap<>();

        for (Set<String> follows : followsGraph.values()) {
            for (String u : follows) {
                followerCount.put(u, followerCount.getOrDefault(u, 0) + 1);
            }
        }

        List<String> influencers = new ArrayList<>(followerCount.keySet());
        influencers.sort((a, b) -> followerCount.get(b) - followerCount.get(a));
        return influencers;
    }
}
